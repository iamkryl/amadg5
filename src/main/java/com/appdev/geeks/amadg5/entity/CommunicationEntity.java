package com.appdev.geeks.amadg5.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CommunicationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int communication_id;
    private String type;
    private String title;
    private String content;
    private String event_date;
    private String target_section;
    private String posted_at;

    public CommunicationEntity(){
        super();
    }

    public CommunicationEntity(int communication_id, String type, String title, String content, String event_date, String target_section, String posted_at) {
        this.communication_id = communication_id;
        this.type = type;
        this.title = title;
        this.content = content;
        this.event_date = event_date;
        this.target_section = target_section;
        this.posted_at = posted_at;
    }

    public void setId(int communication_id) {
        this.communication_id = communication_id;
    }

    public int getId() {
        return communication_id;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setEventDate(String event_date) {
        this.event_date = event_date;
    }

    public String getEventDate() {
        return event_date;
    }

    public void setTargetSection(String target_section) {
        this.target_section = target_section;
    }

    public String getTargetSection() {
        return target_section;
    }

    public void setPostedAt(String posted_at) {
        this.posted_at = posted_at;
    }
    
    public String getPostedAt() {
        return posted_at;
    }

}


