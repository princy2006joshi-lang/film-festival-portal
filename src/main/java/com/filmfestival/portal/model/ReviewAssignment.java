
package com.filmfestival.portal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "review_assignments",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_entry_reviewer",
            columnNames = {"entry_id", "reviewer_id"}
        )
    }
)
public class ReviewAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entry_id", nullable = false)
    private FilmEntry entry;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewer_id", nullable = false)
    private User reviewer;

    @Min(1)
    @Max(10)
    private Integer score;

    @Column(length = 3000)
    private String notes;

    private LocalDateTime reviewedAt;

    @Column(nullable = false)
    private LocalDateTime assignedAt;

    @PrePersist
    public void onCreate() {
        assignedAt = LocalDateTime.now();
    }

    public ReviewAssignment() {
    }

    public Long getId() {
        return id;
    }

    public FilmEntry getEntry() {
        return entry;
    }

    public void setEntry(FilmEntry entry) {
        this.entry = entry;
    }

    public User getReviewer() {
        return reviewer;
    }

    public void setReviewer(User reviewer) {
        this.reviewer = reviewer;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(LocalDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }
}
