
package com.filmfestival.portal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "film_entries")
public class FilmEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 3000)
    private String synopsis;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(nullable = false, length = 500)
    private String screeningUrl;

    @Column(length = 500)
    private String posterUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filmmaker_id", nullable = false)
    private User filmmaker;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "festival_id", nullable = false)
    private Festival festival;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntryStatus status = EntryStatus.DRAFT;

    @Enumerated(EnumType.STRING)
    private FinalDecision finalDecision;

    @Column(nullable = false)
    private boolean decisionPublished = false;

    private LocalDateTime submittedAt;

    private LocalDateTime decisionPublishedAt;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public FilmEntry() {
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getScreeningUrl() {
        return screeningUrl;
    }

    public void setScreeningUrl(String screeningUrl) {
        this.screeningUrl = screeningUrl;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public User getFilmmaker() {
        return filmmaker;
    }

    public void setFilmmaker(User filmmaker) {
        this.filmmaker = filmmaker;
    }

    public Festival getFestival() {
        return festival;
    }

    public void setFestival(Festival festival) {
        this.festival = festival;
    }

    public EntryStatus getStatus() {
        return status;
    }

    public void setStatus(EntryStatus status) {
        this.status = status;
    }

    public FinalDecision getFinalDecision() {
        return finalDecision;
    }

    public void setFinalDecision(FinalDecision finalDecision) {
        this.finalDecision = finalDecision;
    }

    public boolean isDecisionPublished() {
        return decisionPublished;
    }

    public void setDecisionPublished(boolean decisionPublished) {
        this.decisionPublished = decisionPublished;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public LocalDateTime getDecisionPublishedAt() {
        return decisionPublishedAt;
    }

    public void setDecisionPublishedAt(LocalDateTime decisionPublishedAt) {
        this.decisionPublishedAt = decisionPublishedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
