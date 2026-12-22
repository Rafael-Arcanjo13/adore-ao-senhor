package com.adoreaosenhor.adore_ao_senhor.dto.setlist;

import com.adoreaosenhor.adore_ao_senhor.domain.setlist.Setlist;
import com.adoreaosenhor.adore_ao_senhor.domain.setlistMusic.SetlistMusic;

public record ReadSetlistDTO(Long id, String name, String description) {

    public ReadSetlistDTO(Setlist setlist) {
        this (
                setlist.getId(),
                setlist.getName(),
                setlist.getDescription()
        );

    }

}
