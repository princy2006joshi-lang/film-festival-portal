
package com.filmfestival.portal.service;

import com.filmfestival.portal.dto.CreateFestivalRequest;
import com.filmfestival.portal.model.Festival;
import com.filmfestival.portal.model.User;
import com.filmfestival.portal.repository.FestivalRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class FestivalService {

    private final FestivalRepository repository;

    public FestivalService(FestivalRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Festival create(
            CreateFestivalRequest request,
            User organizer) {

        if (request.submissionDeadline().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                "Submission deadline cannot be in the past"
            );
        }

        if (request.startDate().isBefore(request.submissionDeadline())) {
            throw new IllegalArgumentException(
                "Festival must start after submission deadline"
            );
        }

        if (request.endDate().isBefore(request.startDate())) {
            throw new IllegalArgumentException(
                "End date must be after start date"
            );
        }

        Festival festival = new Festival();

        festival.setName(request.name());
        festival.setDescription(request.description());
        festival.setLocation(request.location());
        festival.setSubmissionDeadline(request.submissionDeadline());
        festival.setStartDate(request.startDate());
        festival.setEndDate(request.endDate());
        festival.setOrganizer(organizer);

        return repository.save(festival);
    }

    public List<Festival> getAll() {
        return repository.findAll();
    }

    public Festival getById(Long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Festival not found")
            );
    }

    public List<Festival> getMine(User organizer) {
        return repository.findByOrganizer(organizer);
    }

    public void verifyOwnership(Festival festival, User organizer) {
        if (!festival.getOrganizer().getId().equals(organizer.getId())) {
            throw new org.springframework.security.access.AccessDeniedException(
                "You do not manage this festival"
            );
        }
    }
}
