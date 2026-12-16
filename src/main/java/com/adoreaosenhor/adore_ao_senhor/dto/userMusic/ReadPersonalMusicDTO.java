package com.adoreaosenhor.adore_ao_senhor.dto.userMusic;

import com.adoreaosenhor.adore_ao_senhor.domain.music.Music;
import com.adoreaosenhor.adore_ao_senhor.domain.music.Tonality;
import com.adoreaosenhor.adore_ao_senhor.domain.userMusic.UserMusic;

public record ReadPersonalMusicDTO(Long userMusicId,
                                   Long musicId,
                                   String name,
                                   String composer,
                                   Tonality institutionTonality,
                                   Tonality personalTonality,
                                   String linkYoutube,
                                   String linkCifraClub) {

    public ReadPersonalMusicDTO(UserMusic userMusic) {
        this (
                userMusic.getId(),
                userMusic.getMusic().getId(),
                userMusic.getMusic().getName(),
                userMusic.getMusic().getComposer(),
                userMusic.getMusic().getTone(),
                userMusic.getTone_of_user(),
                userMusic.getMusic().getLinkYoutube(),
                userMusic.getMusic().getLinkCifraClub()
        );

    }

}
