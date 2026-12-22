
package com.filmfestival.portal.dto;

import jakarta.validation.constraints.Size;

public record UpdateEntryRequest(

    @Size(max = 200)
    String title,

    @Size(max = 3000)
    String synopsis,

    @Size(max = 100)
    String category,

    @Size(max = 500)
    String screeningUrl,

    @Size(max = 500)
    String posterUrl

) {}
