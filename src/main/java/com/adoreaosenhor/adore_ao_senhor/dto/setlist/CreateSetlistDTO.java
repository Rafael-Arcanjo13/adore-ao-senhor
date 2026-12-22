package com.adoreaosenhor.adore_ao_senhor.dto.setlist;

import jakarta.validation.constraints.NotBlank;

public record CreateSetlistDTO(@NotBlank String name, String description) {
}
