
package com.filmfestival.portal.repository;

import com.filmfestival.portal.model.*;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewAssignmentRepository
        extends JpaRepository<ReviewAssignment, Long> {

    Optional<ReviewAssignment> findByEntryAndReviewer(
        FilmEntry entry,
        User reviewer
    );

    boolean existsByEntryAndReviewer(
        FilmEntry entry,
        User reviewer
    );

    List<ReviewAssignment> findByReviewer(User reviewer);

    List<ReviewAssignment> findByEntry(FilmEntry entry);
}
