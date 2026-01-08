package br.com.app.consultafipe.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;
import feign.RequestInterceptor;


@Configuration
public class FipeFeignConfig {

  @Bean
  RequestInterceptor fipeTokenInterceptor(@Value("${fipe.token:}") String token) {
    return template -> {
      if (token != null && !token.isBlank()) {
        template.header("X-Subscription-Token", token);
      }
    };
  }
}
