package com.example.iops.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.iops.model.ConfluencePage;

public interface ConfluenceRepository extends JpaRepository<ConfluencePage, Long> {
//    ConfluencePage findByPageId(String pageId);
}