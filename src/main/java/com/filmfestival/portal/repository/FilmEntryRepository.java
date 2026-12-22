
package com.filmfestival.portal.repository;

import com.filmfestival.portal.model.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;

import java.util.List;
import java.util.Optional;

public interface FilmEntryRepository
        extends JpaRepository<FilmEntry, Long> {

    List<FilmEntry> findByFilmmaker(User filmmaker);

    List<FilmEntry> findByFestival(Festival festival);

    List<FilmEntry> findByStatus(EntryStatus status);

    List<FilmEntry> findByFestivalAndCategoryIgnoreCase(
        Festival festival, String category
    );

    List<FilmEntry> findByFestivalAndStatus(
        Festival festival, EntryStatus status
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT e FROM FilmEntry e WHERE e.id = :id")
    Optional<FilmEntry> findByIdForUpdate(@Param("id") Long id);
}
