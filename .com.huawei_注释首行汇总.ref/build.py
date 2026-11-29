# -*- coding: utf-8 -*-
"""从 com.huawei 目录下 Java 文件的注释首行，生成一份可筛选的汇总清单。"""
import json
import os
import re

try:
    import openpyxl
except ImportError:
    import subprocess
    import sys
    subprocess.check_call([sys.executable, "-m", "pip", "install", "--quiet", "openpyxl>=3.1.0"])
    import openpyxl

from openpyxl import Workbook
from openpyxl.styles import Alignment, Border, Font, PatternFill, Side
from openpyxl.formatting.rule import FormulaRule
from openpyxl.utils import get_column_letter
from openpyxl.worksheet.datavalidation import DataValidation

BASE = r"C:/Users/99314/IdeaProjects/ysy"
SRC = os.path.join(BASE, ".com.huawei_注释首行汇总.ref", "hw_comments.json")
OUT = os.path.join(BASE, "com.huawei_注释首行汇总.xlsx")
TITLE = "com.huawei 注释首行汇总"


def xl_color(css_hex: str) -> str:
    value = css_hex.removeprefix("#").upper()
    if len(value) != 6:
        raise ValueError(f"Expected #RRGGBB, got: {css_hex}")
    return "FF" + value


XL_PRIMARY = xl_color("#4472C4")
XL_WHITE = xl_color("#FFFFFF")
XL_TEXT = xl_color("#1A1A1A")
XL_BORDER = xl_color("#BFBFBF")
XL_STRIPE = xl_color("#F7F9FC")
XL_WARN_BG = xl_color("#FFF2CC")
XL_WARN_TX = xl_color("#9C6500")
XL_OK_BG = xl_color("#E2EFDA")

thin = Side(style="thin", color=XL_BORDER)
bottom_border = Border(bottom=thin)

ALGO_KEYS = [
    "模拟计算", "字符串", "排序", "数组", "map", "Map", "BFS", "DFS", "DP",
    "动态规划", "贪心", "滑动窗口", "双指针", "位运算", "数学", "栈", "队列",
    "二叉树", "回溯", "递归", "分治", "前缀和", "二分", "状态压缩", "邻接表",
    "枚举", "暴力", "哈希", "BigInteger", "螺旋", "单调栈", "层序", "去重",
    "剪枝", "背包", "一维", "二维", "树的",
]
EXCLUDE_KEYS = [
    "想不到", "注意", "太久", "二刷", "三刷", "看答案", "AI", "需要", "不熟悉",
    "记得", "抄答案", "不会", "❌", "test", "不看", "瞄了", "帮助修复", "有偏差",
    "自己AC", "再写", "开写", "用时", "调试",
]
TIME_RE = re.compile(r"\d+\s*(?:min|h)(?![A-Za-z])", re.I)
DATE_CODE_RE = re.compile(r"【(\d{2}\.\d{1,2}\.\d{1,2}-\d+)】")
C_CODE_RE = re.compile(r"^【(\d+)\.([^】]+)】")
BLOCK_RE = re.compile(r"【([^】]*)】")


def natural_key(name: str):
    parts = re.split(r"(\d+)", name)
    return tuple((1, int(p)) if p.isdigit() else (0, p) for p in parts)


def comment_status(text: str) -> str:
    if not text:
        return "无注释"
    stripped = re.sub(r"^\d+\.(?=【)", "", text.strip())
    if (stripped.startswith("【") or DATE_CODE_RE.search(text)
            or stripped.startswith("题目名称") or "】" in stripped[:30]):
        return "题头注释"
    return "非题头注释"


def parse(text: str):
    """宽松拆分：编号 / 题目名 / 算法标签 / 用时 / 备注。原文列始终保留完整内容。"""
    raw = text.strip()
    if not raw:
        return {"code": "", "topic": "", "algo": "", "time": "", "note": ""}

    body = re.sub(r"^\d+\.(?=【)", "", raw)  # 去掉用户手工加的 "25." 之类前缀

    code = ""
    topic = ""
    consumed_blocks = []
    rest_start = 0

    dm = DATE_CODE_RE.search(body)
    cm = C_CODE_RE.match(body)
    if dm and dm.start() <= 1:
        code = dm.group(1)
        consumed_blocks.append(dm.group(0))
        tail = body[dm.end():]
        # 编号后紧跟的【】：多数是题目名（【26.10.28-2】【社交网络消息转发】），
        # 少数是算法标签（【26.8.9-3】【一维状态压缩DP】云南菌子加工）
        tb = re.match(r"^【([^】]+)】", tail)
        if tb:
            b = tb.group(1).strip()
            is_algo = any(k in b for k in ALGO_KEYS) and not any(x in b for x in EXCLUDE_KEYS)
            if is_algo:
                after = tail[tb.end():]
                topic = re.split(r"--|-【|(?=【)|-test", after, maxsplit=1)[0].strip(" -")
            else:
                topic = b
                consumed_blocks.append(tb.group(0))
        else:
            # 题目名：编号块之后到下一个分隔符（-- / -【 / 【 / 行尾）
            topic = re.split(r"--|-【|(?=【)", tail, maxsplit=1)[0].strip(" -")
    elif cm:
        code = cm.group(1)
        topic = cm.group(2).strip()
        consumed_blocks.append(cm.group(0))
    else:
        fm = re.match(r"^【([^】]+)】", body)
        if fm:
            topic = fm.group(1).strip()
            consumed_blocks.append(fm.group(0))
        else:
            fm2 = re.match(r"^题目名称[：:]\s*([^-\n]+)", body)
            if fm2:
                topic = fm2.group(1).strip()

    # 算法/知识点：取其余【】块中含算法关键词、且不是备注口吻的
    algos = []
    for block in BLOCK_RE.finditer(body):
        b = block.group(1).strip()
        if not b or block.group(0) in consumed_blocks or b == topic:
            continue
        if b == code or re.fullmatch(r"\d{2}\.\d{1,2}\.\d{1,2}-\d+", b):
            continue
        if any(k in b for k in ALGO_KEYS) and not any(x in b for x in EXCLUDE_KEYS):
            algos.append("【" + b + "】")

    # 用时：全文出现的所有时长片段
    times = []
    for m in TIME_RE.finditer(body):
        v = m.group(0).strip()
        if v not in times:
            times.append(v)

    # 备注：从原文中剔除已识别片段，剩下的清理后保留
    note = body
    for b in consumed_blocks:
        note = note.replace(b, "", 1)
    if topic:
        note = note.replace(topic, "", 1)
    for a in algos:
        note = note.replace(a, "", 1)
    for t in times:
        note = note.replace(t, "", 1)
    note = re.sub(r"-{1,}\s*", " ", note)
    # 剩下的【】块（备注性质的）去掉外层括号；被时间片段切断的孤立括号一并清掉
    note = re.sub(r"【([^】]*)】", r"\1", note)
    note = note.replace("【", "").replace("】", "")
    note = re.sub(r"^题目名称[：:]\s*", "", note)
    note = re.sub(r"\s+", " ", note).strip(" -")
    if re.fullmatch(r"[写调\+\s]+", note):
        note = ""

    return {
        "code": code,
        "topic": topic,
        "algo": " ".join(algos),
        "time": " + ".join(times),
        "note": note,
    }


with open(SRC, encoding="utf-8") as f:
    records = json.load(f)
records.sort(key=lambda r: natural_key(r["file"]))

wb = Workbook()
wb.properties.title = TITLE
wb.properties.subject = "src/com/huawei 下全部 Java 文件的注释首行与文件名对照"
ws = wb.active
ws.title = "注释首行清单"
ws.sheet_properties.tabColor = XL_PRIMARY

headers = [
    "序号", "文件名", "注释第一行（原文）", "编号", "题目名称", "算法/知识点",
    "用时", "备注", "注释状态", "注释行号",
]
widths = [6, 34, 62, 15, 30, 34, 18, 40, 14, 11]

# 表头（第 1 行），数据从第 2 行开始
HEADER_ROW = 1
FIRST_DATA_ROW = 2
LAST_DATA_ROW = FIRST_DATA_ROW + len(records) - 1

for c, (h, w) in enumerate(zip(headers, widths), start=1):
    cell = ws.cell(row=HEADER_ROW, column=c, value=h)
    cell.font = Font(name="微软雅黑", size=10, bold=True, color=XL_WHITE)
    cell.fill = PatternFill("solid", fgColor=XL_PRIMARY)
    cell.alignment = Alignment(horizontal="center", vertical="center", wrap_text=True)
    cell.border = bottom_border
    ws.column_dimensions[get_column_letter(c)].width = w
ws.row_dimensions[HEADER_ROW].height = 26

long_cols = {3, 6, 8}
center_cols = {1, 4, 9, 10}

for i, rec in enumerate(records):
    r = FIRST_DATA_ROW + i
    p = parse(rec["text"])
    fname = rec["file"][:-5] if rec["file"].endswith(".java") else rec["file"]
    status = comment_status(rec["text"])
    values = [
        i + 1, fname, rec["text"] or "（文件中未找到注释）", p["code"], p["topic"], p["algo"],
        p["time"], p["note"], status, rec["line"] or "",
    ]
    for c, v in enumerate(values, start=1):
        cell = ws.cell(row=r, column=c, value=v)
        cell.font = Font(name="微软雅黑", size=10, color=XL_TEXT)
        cell.alignment = Alignment(
            horizontal="center" if c in center_cols else "left",
            vertical="top", wrap_text=(c in long_cols),
        )
        cell.border = bottom_border
        if i % 2 == 1:
            cell.fill = PatternFill("solid", fgColor=XL_STRIPE)
    ws.cell(row=r, column=1).number_format = "0"
    ws.cell(row=r, column=10).number_format = "0"

# 筛选 + 冻结（首行 + 序号/文件名两列）
ws.auto_filter.ref = f"A{HEADER_ROW}:J{LAST_DATA_ROW}"
ws.freeze_panes = "C2"

# 状态列条件格式：非题头注释/无注释 标黄，题头注释 标浅绿
rng = f"I{FIRST_DATA_ROW}:I{LAST_DATA_ROW}"
ws.conditional_formatting.add(
    rng,
    FormulaRule(
        formula=[f'$I{FIRST_DATA_ROW}="题头注释"'],
        fill=PatternFill("solid", fgColor=XL_OK_BG),
    ),
)
ws.conditional_formatting.add(
    rng,
    FormulaRule(
        formula=[f'OR($I{FIRST_DATA_ROW}="非题头注释",$I{FIRST_DATA_ROW}="无注释")'],
        fill=PatternFill("solid", fgColor=XL_WARN_BG),
        font=Font(name="微软雅黑", size=10, color=XL_WARN_TX),
    ),
)

dv = DataValidation(type="list", formula1='"题头注释,非题头注释,无注释"', allow_blank=False)
ws.add_data_validation(dv)
dv.add(rng)

ws.sheet_view.showGridLines = False
ws.print_options.horizontalCentered = False
ws.page_setup.orientation = "landscape"
ws.page_setup.fitToWidth = 1
ws.sheet_properties.pageSetUpPr.fitToPage = True
ws.print_title_rows = "1:1"

wb.save(OUT)

# 控制台摘要，便于核对
from collections import Counter
cnt = Counter(comment_status(x["text"]) for x in records)
print("输出:", OUT)
print("总行数:", len(records), dict(cnt))
print("有编号:", sum(1 for x in records if parse(x["text"])["code"]))
print("有用时:", sum(1 for x in records if parse(x["text"])["time"]))
print("示例:", [f'{x["file"]} -> {parse(x["text"])}' for x in records if x["file"] == "v260812_2_ysy.java"])
