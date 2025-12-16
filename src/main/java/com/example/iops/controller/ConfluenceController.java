package com.example.iops.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.iops.service.ConfluenceService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/confluence")
public class ConfluenceController {

    @Autowired
    private ConfluenceService confluenceService;

    @GetMapping("/page/{id}")
    public Mono<Object> getPage(@PathVariable("id") String id) {
        return confluenceService.getPage(id);
    }
}
