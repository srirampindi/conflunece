package com.example.iops.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "confluence_pages")
public class ConfluencePage {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String pageId;
	    private String title;


	    @Column(columnDefinition = "TEXT")
	    private String content;

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getPageId() { return pageId; }
	    public void setPageId(String pageId) { this.pageId = pageId; }

	    public String getTitle() { return title; }
	    public void setTitle(String title) { this.title = title; }

	    public String getContent() { return content; }
	    public void setContent(String content) { this.content = content; }

  
}