package cn.huyang;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("cn.huyang.web.mapper")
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
