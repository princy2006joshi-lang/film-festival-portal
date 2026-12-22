
package com.filmfestival.portal.dto;

import jakarta.validation.constraints.*;

public record ReviewRequest(

    @NotNull
    @Min(1)
    @Max(10)
    Integer score,

    @Size(max = 3000)
    String notes

) {}
