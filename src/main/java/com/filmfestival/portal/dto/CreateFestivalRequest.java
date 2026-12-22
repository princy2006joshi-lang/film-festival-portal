
package com.filmfestival.portal.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record CreateFestivalRequest(

    @NotBlank
    @Size(max = 150)
    String name,

    @Size(max = 2000)
    String description,

    @NotBlank
    String location,

    @NotNull
    LocalDate submissionDeadline,

    @NotNull
    LocalDate startDate,

    @NotNull
    LocalDate endDate

) {}
