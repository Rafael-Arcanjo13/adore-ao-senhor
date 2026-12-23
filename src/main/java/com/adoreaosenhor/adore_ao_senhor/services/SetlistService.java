package com.adoreaosenhor.adore_ao_senhor.services;

import com.adoreaosenhor.adore_ao_senhor.domain.instituicao.Institution;
import com.adoreaosenhor.adore_ao_senhor.domain.setlist.Setlist;
import com.adoreaosenhor.adore_ao_senhor.domain.setlist.SetlistRepository;
import com.adoreaosenhor.adore_ao_senhor.domain.usuario.User;
import com.adoreaosenhor.adore_ao_senhor.dto.setlist.CreateSetlistDTO;
import com.adoreaosenhor.adore_ao_senhor.dto.setlist.ReadSetlistDTO;
import com.adoreaosenhor.adore_ao_senhor.infra.exceptions.DuplicateSetlistException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class SetlistService {

    @Autowired
    private SetlistRepository setlistRepository;

    @Transactional
    public ReadSetlistDTO create(CreateSetlistDTO data, User authenticatedUser) {

        Institution institution = authenticatedUser.getInstituicao();

        Boolean alreadyExist =
                setlistRepository.existsByInstitutionIdAndNameIgnoreCase(
                        institution.getId(),
                        data.name()
                );

        if (alreadyExist) {
            throw new DuplicateSetlistException();
        }

        Setlist setlist = new Setlist(data, institution);

        setlistRepository.save(setlist);

        return new ReadSetlistDTO(setlist);

    }

}
