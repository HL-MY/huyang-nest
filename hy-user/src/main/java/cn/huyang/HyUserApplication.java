package cn.huyang;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("cn.huyang.web.mapper")
@ComponentScan(basePackages = {"cn.huyang", "cn.huyang.common"})
public class HyUserApplication {
    public static void main(String[] args) {
        SpringApplication.run(HyUserApplication.class, args);
        System.out.println("""
        ##     ## ##    ## ##     ##  ######  ######## ########
        ##     ##  ##  ##  ##     ## ##    ## ##       ##     ##
        ##     ##   ####   ##     ## ##       ##       ##     ##
        #########    ##    ##     ##  ######  ######   ########
        ##     ##    ##    ##     ##       ## ##       ##   ##
        ##     ##    ##    ##     ## ##    ## ##       ##    ##
        ##     ##    ##     #######   ######  ######## ##     ##
        """);
    }
}
