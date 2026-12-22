
package com.filmfestival.portal.dto;

import jakarta.validation.constraints.*;

public record CreateUserRequest(

    @NotBlank
    @Size(min = 2, max = 100)
    String fullName,

    @NotBlank
    @Email
    String email,

    @NotBlank
    @Size(min = 8, max = 100)
    String password

) {}
