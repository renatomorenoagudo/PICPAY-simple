package com.javanauta.transacao_simplificada;

import jdk.jfr.Enabled;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClient;

@SpringBootApplication
@EnabledFeignClients


public class TransacaoSimplificadaApplication {

	public static void main(String[] args) {
		SpringApplication.run(TransacaoSimplificadaApplication.class, args);
	}

}
