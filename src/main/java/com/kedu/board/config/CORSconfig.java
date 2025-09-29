package com.kedu.board.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

	@Configuration 
	public class CORSconfig implements WebMvcConfigurer{

		@Override
		public void addCorsMappings(CorsRegistry registry) {

			registry.addMapping("/**") // 이 서버에 어떤 url 로 요청을 하든
			.allowedOrigins("*")	   // 모든 출처
			.allowedMethods("*")	   // 모든 요청방식
			.allowedHeaders("*");
			
		}
		
	}	




