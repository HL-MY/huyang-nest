package cn.huyang;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
@EnableDiscoveryClient // (核心修改) 开启Nacos服务发现
@EnableFeignClients // (核心修改) 开启Feign远程调用
public class HyAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(HyAuthApplication.class, args);
	}

}
