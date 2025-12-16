package com.example.iops.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.iops.model.ConfluencePage;
import com.example.iops.repo.ConfluenceRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import reactor.core.publisher.Mono;

@Service
public class ConfluenceService {

    @Autowired
    private WebClient confluenceWebClient;

    @Autowired
    private ConfluenceRepository confluenceRepository;

    public Mono<Object> getPage(String pageId) {
        return confluenceWebClient.get()
                .uri("/content/{id}?expand=body.storage,version", pageId)
                .retrieve()
                .bodyToMono(String.class)
                .flatMap(response -> {
                    try {
                        ObjectMapper mapper = new ObjectMapper();
                        JsonNode root = mapper.readTree(response);

                        String title = root.path("title").asText();
                        String content = root.path("body").path("storage").path("value").asText();

                        // Save to DB
                        ConfluencePage page = new ConfluencePage();                        
                        
                        page.setPageId(pageId);
                        
                        page.setTitle(title);
                        page.setContent(content);
                        confluenceRepository.save(page);

                        return Mono.just("Page saved successfully: " + title);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return Mono.error(new RuntimeException("Failed to parse JSON", e));
                    }
                });
    }
}
