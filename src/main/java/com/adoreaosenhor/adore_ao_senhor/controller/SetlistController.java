package com.adoreaosenhor.adore_ao_senhor.controller;

import com.adoreaosenhor.adore_ao_senhor.domain.usuario.User;
import com.adoreaosenhor.adore_ao_senhor.dto.setlist.CreateSetlistDTO;
import com.adoreaosenhor.adore_ao_senhor.dto.setlist.ReadSetlistDTO;
import com.adoreaosenhor.adore_ao_senhor.services.SetlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/setlists")
public class SetlistController {

    @Autowired
    private SetlistService setlistService;

    @PostMapping
    public ResponseEntity<ReadSetlistDTO> create(@RequestBody CreateSetlistDTO data, @AuthenticationPrincipal User authenticatedUser) {
        ReadSetlistDTO setlist = setlistService.create(data, authenticatedUser);

        return ResponseEntity.status(HttpStatus.CREATED).body(setlist);
    }

}
