package kh.edu.istad.stockms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(
        @NotBlank
        @Size(max = 50)
        String name,
        boolean isActive
) {
}
