package com.example.iops.config;

import java.net.http.HttpHeaders;
import java.util.Base64;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ConfluenceConfig {

	@Bean
    public WebClient confluenceWebClient() {
        String email = "sriramp.work@gmail.com";
        String apiToken = "ATATT3xFfGF0dLQcCepJsNQDUj_MYTkf4wtdQ2XHRiDT1DguBluWS5DSyS7CmejBT1unrsoptlccWZ23iTV-LbRXTheefU2bc6dhtJnnmJdlgcsbsTB4lQUvl3XYPQUggFzdkSM9tSZOxU-aoJ39I8OQBEbc_kyN-JxicGQWh8-G0fK7O2_sZJ8=D436A796";
        String auth = email + ":" + apiToken;
        String basicAuthHeader = "Basic " + Base64.getEncoder().encodeToString(auth.getBytes());

        return WebClient.builder()
            .baseUrl("https://srirampwork.atlassian.net/wiki/rest/api")
            .defaultHeader("Authorization", basicAuthHeader)

            .build();
    }
}

