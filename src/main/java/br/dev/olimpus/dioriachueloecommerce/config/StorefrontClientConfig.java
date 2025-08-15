package br.dev.olimpus.dioriachueloecommerce.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class StorefrontClientConfig {

    @Bean
    RestClient storefrontClient(@Value("${warehouse.base-path}") final String basePath){
        return RestClient.create(basePath);
    }

}
