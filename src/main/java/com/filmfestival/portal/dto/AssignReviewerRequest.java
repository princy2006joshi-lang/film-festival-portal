
package com.filmfestival.portal.dto;

import jakarta.validation.constraints.NotNull;

public record AssignReviewerRequest(

    @NotNull
    Long entryId,

    @NotNull
    Long reviewerId

) {}
