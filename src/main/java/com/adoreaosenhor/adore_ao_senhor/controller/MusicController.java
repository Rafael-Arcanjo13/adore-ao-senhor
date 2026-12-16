package com.adoreaosenhor.adore_ao_senhor.controller;

import com.adoreaosenhor.adore_ao_senhor.domain.instituicao.Institution;
import com.adoreaosenhor.adore_ao_senhor.domain.music.Music;
import com.adoreaosenhor.adore_ao_senhor.domain.usuario.User;
import com.adoreaosenhor.adore_ao_senhor.dto.music.CreateMusicDTO;
import com.adoreaosenhor.adore_ao_senhor.dto.music.ReadMusicDTO;
import com.adoreaosenhor.adore_ao_senhor.dto.music.UpdateMusicDTO;
import com.adoreaosenhor.adore_ao_senhor.dto.userMusic.ReadPersonalMusicDTO;
import com.adoreaosenhor.adore_ao_senhor.dto.userMusic.UpdatePersonalMusicDTO;
import com.adoreaosenhor.adore_ao_senhor.services.MusicService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;
import java.util.List;

@RestController
@RequestMapping("/music")
public class MusicController {

    @Autowired
    private MusicService musicService;

    @PostMapping("/create")
    public ResponseEntity<ReadMusicDTO> create(@RequestBody @Valid CreateMusicDTO data, @AuthenticationPrincipal User authenticatedUser) {
        ReadMusicDTO music = musicService.create(data, authenticatedUser);

        return ResponseEntity.status(HttpStatus.CREATED).body(music);

    }

    @PostMapping("/{musicId}/members")
    public ResponseEntity<Void> addMusicPersonalCatalog(@PathVariable Long musicId, @AuthenticationPrincipal User authenticatedUser) {
        musicService.addMusicPersonalCatalog(musicId, authenticatedUser);

        return ResponseEntity.noContent().build();

    }


    @GetMapping
    public ResponseEntity<Page<ReadMusicDTO>> read(@AuthenticationPrincipal User authenticatedUser, Pageable pageable) {
        Institution institution = authenticatedUser.getInstituicao();
        Page<ReadMusicDTO> musics = musicService.read(institution, pageable);

        return ResponseEntity.ok(musics);
    }

    @GetMapping("/{musicId}")
    public ResponseEntity<ReadMusicDTO> readMusicById(@AuthenticationPrincipal User authenticatedUser, @PathVariable Long musicId) {
        Institution institution = authenticatedUser.getInstituicao();
        ReadMusicDTO music = musicService.readMusicById(institution, musicId);

        return ResponseEntity.ok(music);
    }

    @GetMapping("/users/me/musics")
    public ResponseEntity<Page<ReadPersonalMusicDTO>> findMyMusics(@AuthenticationPrincipal User authenticatedUser, Pageable pageable) {
        Page<ReadPersonalMusicDTO> musics = musicService.findMyMusics(authenticatedUser, pageable);

        return ResponseEntity.ok(musics);
    }

    @GetMapping("/{userId}/musics")
    public ResponseEntity<Page<ReadMusicDTO>> findMusicsByUser(@PathVariable Long userId, @AuthenticationPrincipal User authenticatedUser, Pageable pageable) {
        Page<ReadMusicDTO> musics = musicService.findMusicsByUser(userId, authenticatedUser, pageable);

        return ResponseEntity.ok(musics);
    }

    @DeleteMapping("/{musicId}/members/me")
    public ResponseEntity<Void> deleteMusic(@PathVariable Long musicId, @AuthenticationPrincipal User authenticatedUser) {
        musicService.deleteMusic(musicId, authenticatedUser);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{musicId}")
    public ResponseEntity<Void> deleteMusicInstitutionById(@AuthenticationPrincipal User authenticatedUser, @PathVariable Long musicId) {
        Institution institution = authenticatedUser.getInstituicao();
        musicService.deleteMusicInstitutionById(musicId, institution);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{musicId}")
    public ResponseEntity<ReadMusicDTO> updateMusic(@PathVariable Long musicId, @RequestBody @Valid UpdateMusicDTO data, @AuthenticationPrincipal User authenticatedUser) {
        Institution institution = authenticatedUser.getInstituicao();
        ReadMusicDTO music = musicService.updateMusic(musicId, data, institution);

        return ResponseEntity.ok(music);
    }

    @PatchMapping("/{musicId}/members/me")
    public ResponseEntity<ReadPersonalMusicDTO> updatePersonalTonality(@PathVariable Long musicId, @RequestBody @Valid UpdatePersonalMusicDTO data, @AuthenticationPrincipal User authenticatedUser) {

        ReadPersonalMusicDTO userMusic = musicService.updateMusicPersonalTonality(
                musicId, data, authenticatedUser
        );

        return ResponseEntity.ok(userMusic);

    }

}
