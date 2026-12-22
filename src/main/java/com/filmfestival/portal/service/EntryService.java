
package com.filmfestival.portal.service;

import com.filmfestival.portal.dto.*;
import com.filmfestival.portal.model.*;
import com.filmfestival.portal.repository.*;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EntryService {

    private final FilmEntryRepository entryRepository;
    private final FestivalRepository festivalRepository;
    private final ReviewAssignmentRepository assignmentRepository;
    private final FestivalService festivalService;

    public EntryService(
            FilmEntryRepository entryRepository,
            FestivalRepository festivalRepository,
            ReviewAssignmentRepository assignmentRepository,
            FestivalService festivalService) {

        this.entryRepository = entryRepository;
        this.festivalRepository = festivalRepository;
        this.assignmentRepository = assignmentRepository;
        this.festivalService = festivalService;
    }

    @Transactional
    public FilmEntry create(CreateEntryRequest request, User filmmaker) {

        Festival festival = festivalRepository.findById(request.festivalId())
            .orElseThrow(() ->
                new IllegalArgumentException("Festival not found")
            );

        if (festival.getSubmissionDeadline().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                "Festival submission deadline has passed"
            );
        }

        FilmEntry entry = new FilmEntry();

        entry.setTitle(request.title());
        entry.setSynopsis(request.synopsis());
        entry.setCategory(request.category());
        entry.setScreeningUrl(request.screeningUrl());
        entry.setPosterUrl(request.posterUrl());
        entry.setFilmmaker(filmmaker);
        entry.setFestival(festival);
        entry.setStatus(EntryStatus.DRAFT);

        return entryRepository.save(entry);
    }

    @Transactional
    public FilmEntry update(
            Long id,
            UpdateEntryRequest request,
            User filmmaker) {

        FilmEntry entry = getEntry(id);

        verifyOwnership(entry, filmmaker);
        verifyEditable(entry);

        if (request.title() != null) {
            entry.setTitle(request.title());
        }

        if (request.synopsis() != null) {
            entry.setSynopsis(request.synopsis());
        }

        if (request.category() != null) {
            entry.setCategory(request.category());
        }

        if (request.screeningUrl() != null) {
            entry.setScreeningUrl(request.screeningUrl());
        }

        if (request.posterUrl() != null) {
            entry.setPosterUrl(request.posterUrl());
        }

        return entryRepository.save(entry);
    }

    @Transactional
    public FilmEntry submit(Long id, User filmmaker) {

        FilmEntry entry = getEntry(id);

        verifyOwnership(entry, filmmaker);
        verifyEditable(entry);

        if (entry.getFestival().getSubmissionDeadline()
                .isBefore(LocalDate.now())) {

            throw new IllegalArgumentException(
                "Submission deadline has passed"
            );
        }

        if (entry.getScreeningUrl() == null ||
                entry.getScreeningUrl().isBlank()) {

            throw new IllegalArgumentException(
                "Screening URL is required"
            );
        }

        entry.setStatus(EntryStatus.SUBMITTED);
        entry.setSubmittedAt(LocalDateTime.now());

        return entryRepository.save(entry);
    }

    public List<FilmEntry> getMyEntries(User filmmaker) {
        return entryRepository.findByFilmmaker(filmmaker);
    }

    public FilmEntry getEntry(Long id) {
        return entryRepository.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Film entry not found")
            );
    }

    public List<FilmEntry> getFestivalEntries(
            Long festivalId,
            String category,
            EntryStatus status,
            User organizer) {

        Festival festival = festivalService.getById(festivalId);

        festivalService.verifyOwnership(festival, organizer);

        if (category != null && status != null) {
            return entryRepository.findByFestivalAndCategoryIgnoreCase(
                festival, category
            ).stream()
                .filter(entry -> entry.getStatus() == status)
                .toList();
        }

        if (category != null) {
            return entryRepository.findByFestivalAndCategoryIgnoreCase(
                festival, category
            );
        }

        if (status != null) {
            return entryRepository.findByFestivalAndStatus(
                festival, status
            );
        }

        return entryRepository.findByFestival(festival);
    }

    public void verifyOwnership(FilmEntry entry, User filmmaker) {

        if (!entry.getFilmmaker().getId().equals(filmmaker.getId())) {
            throw new AccessDeniedException(
                "You cannot access another filmmaker's entry"
            );
        }
    }

    private void verifyEditable(FilmEntry entry) {

        if (entry.getStatus() != EntryStatus.DRAFT) {
            throw new IllegalArgumentException(
                "Only draft entries can be edited or submitted"
            );
        }

        if (entry.isDecisionPublished()) {
            throw new IllegalArgumentException(
                "Published entries cannot be edited"
            );
        }
    }

    public void verifyOrganizerAccess(FilmEntry entry, User organizer) {
        festivalService.verifyOwnership(entry.getFestival(), organizer);
    }
}
