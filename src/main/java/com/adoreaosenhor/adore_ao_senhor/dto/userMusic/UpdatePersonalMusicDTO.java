package com.adoreaosenhor.adore_ao_senhor.dto.userMusic;

import com.adoreaosenhor.adore_ao_senhor.domain.music.Tonality;
import jakarta.validation.constraints.NotNull;

public record UpdatePersonalMusicDTO(@NotNull Tonality tone_of_user) {
}
