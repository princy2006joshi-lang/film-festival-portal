
package com.filmfestival.portal.repository;

import com.filmfestival.portal.model.Festival;
import com.filmfestival.portal.model.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FestivalRepository extends JpaRepository<Festival, Long> {

    List<Festival> findByOrganizer(User organizer);
}
