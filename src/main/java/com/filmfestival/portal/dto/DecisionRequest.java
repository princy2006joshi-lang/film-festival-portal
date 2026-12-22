
package com.filmfestival.portal.dto;

import com.filmfestival.portal.model.FinalDecision;
import jakarta.validation.constraints.NotNull;

public record DecisionRequest(

    @NotNull
    FinalDecision decision

) {}
