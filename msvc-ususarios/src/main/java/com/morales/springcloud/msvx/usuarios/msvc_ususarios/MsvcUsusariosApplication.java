package com.morales.springcloud.msvx.usuarios.msvc_ususarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsvcUsusariosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvcUsusariosApplication.class, args);
	}

}
