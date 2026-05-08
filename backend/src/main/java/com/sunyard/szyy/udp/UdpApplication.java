package com.sunyard.szyy.udp;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 非结构化数据应用平台启动类
 * @author sunyard
 */
@SpringBootApplication
@MapperScan("com.sunyard.szyy.udp.**.dao")
public class UdpApplication {

    public static void main(String[] args) {
        SpringApplication.run(UdpApplication.class, args);
        System.out.println("====================================");
        System.out.println("  非结构化数据应用平台启动成功!");
        System.out.println("  端口: 8080");
        System.out.println("====================================");
    }
}
