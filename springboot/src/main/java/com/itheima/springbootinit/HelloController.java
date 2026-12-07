package com.itheima.springbootinit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    /**
     * 读取配置
     */
    // 1.value读取配置
    @Value("${name}")
    private String name;
    
    
    @Value("${address2[0]}")
    private String address20;
    
    // 2.environment读取配置
    @Autowired
    private Environment env;
    
    // 3.@ConfigurationProperties读取配置
    @Autowired
    private Person person;
    
    @RequestMapping("/hello2")
    public String hello2() {
        System.out.println(name);
        System.out.println(address20);
        
        System.out.println("---------");
        System.out.println(env.getProperty("person.age"));
        System.out.println(env.getProperty("address2[0]"));
        
        System.out.println("---------");
        System.out.println(person);
        return "测试读取配置";
    }
    
    /*快速上手springboot*/
    @RequestMapping("/hello")
    public String hello() {
        return "Hello SpringBoot";
    }
}

/*
这两个注解把这个类注册成一个 Web 接口：访问 `/hello` 时，Spring 会调用 `hello()`，并把返回的字符串直接写进响应。
@RestController 标在类上。它等于 `@Controller` 加上 `@ResponseBody`。
类里的方法返回值不再当作页面名称去找模板，而是直接作为 HTTP 响应体。这里返回 `"Hello SpringBoot"`，浏览器或接口调用方看到的就是这段文字。
    
@RequestMapping("/hello")标在方法上。它把路径 `/hello` 交给 `hello()` 处理。
默认不限制请求方法，`GET`、`POST` 等访问这个路径都会进来。应用的端口如果是 8080，地址就是 `http://localhost:8080/hello`。
*/
