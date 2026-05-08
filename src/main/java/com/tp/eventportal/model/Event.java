package com.tp.eventportal.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "events")
public class Event implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // French content
    @Column(nullable = false, length = 150)
    private String titleFr;

    @Column(length = 1000)
    private String descriptionFr;

    // English content
    @Column(nullable = false, length = 150)
    private String titleEn;

    @Column(length = 1000)
    private String descriptionEn;

    // Arabic content
    @Column(nullable = false, length = 150)
    private String titleAr;

    @Column(length = 1000)
    private String descriptionAr;

    @Column(length = 80)
    private String category;

    private LocalDate eventDate;

    @Column(length = 150)
    private String location;

    public Event() {
    }

    public Event(String titleFr, String descriptionFr,
                 String titleEn, String descriptionEn,
                 String titleAr, String descriptionAr,
                 String category, LocalDate eventDate, String location) {
        this.titleFr = titleFr;
        this.descriptionFr = descriptionFr;
        this.titleEn = titleEn;
        this.descriptionEn = descriptionEn;
        this.titleAr = titleAr;
        this.descriptionAr = descriptionAr;
        this.category = category;
        this.eventDate = eventDate;
        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public String getTitleFr() {
        return titleFr;
    }

    public void setTitleFr(String titleFr) {
        this.titleFr = titleFr;
    }

    public String getDescriptionFr() {
        return descriptionFr;
    }

    public void setDescriptionFr(String descriptionFr) {
        this.descriptionFr = descriptionFr;
    }

    public String getTitleEn() {
        return titleEn;
    }

    public void setTitleEn(String titleEn) {
        this.titleEn = titleEn;
    }

    public String getDescriptionEn() {
        return descriptionEn;
    }

    public void setDescriptionEn(String descriptionEn) {
        this.descriptionEn = descriptionEn;
    }

    public String getTitleAr() {
        return titleAr;
    }

    public void setTitleAr(String titleAr) {
        this.titleAr = titleAr;
    }

    public String getDescriptionAr() {
        return descriptionAr;
    }

    public void setDescriptionAr(String descriptionAr) {
        this.descriptionAr = descriptionAr;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}