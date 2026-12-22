
package com.filmfestival.portal.repository;

import com.filmfestival.portal.model.*;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FilmEntryRepository extends JpaRepository<FilmEntry, Long> {

    List<FilmEntry> findByFilmmaker(User filmmaker);

    List<FilmEntry> findByFestival(Festival festival);

    List<FilmEntry> findByStatus(EntryStatus status);

    List<FilmEntry> findByFestivalAndCategoryIgnoreCase(
        Festival festival,
        String category
    );

    List<FilmEntry> findByFestivalAndStatus(
        Festival festival,
        EntryStatus status
    );
}
