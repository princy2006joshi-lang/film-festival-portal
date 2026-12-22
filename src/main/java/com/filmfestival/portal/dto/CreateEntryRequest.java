
package com.filmfestival.portal.dto;

import jakarta.validation.constraints.*;

public record CreateEntryRequest(

    @NotBlank
    @Size(max = 200)
    String title,

    @Size(max = 3000)
    String synopsis,

    @NotBlank
    String category,

    @NotBlank
    @Size(max = 500)
    String screeningUrl,

    @Size(max = 500)
    String posterUrl,

    @NotNull
    Long festivalId

) {}
