package com.library.controller;

import com.library.dto.request.BukuRequestDTO;
import com.library.model.Buku;
import com.library.service.BukuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/buku")
public class BukuController {

    @Autowired
    private BukuService bukuService;

    @GetMapping
    public ResponseEntity<List<Buku>> dapatkanSemuaKatalog() {
        return ResponseEntity.ok(bukuService.dapatkanSemuaBuku());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Buku> dapatkanSatuBuku(@PathVariable Long id) {
        return ResponseEntity.ok(bukuService.dapatkanBukuBerdasarkanId(id));
    }

    @PostMapping
    public ResponseEntity<Buku> ciptakanBuku(@Valid @RequestBody BukuRequestDTO dto) {
        return new ResponseEntity<>(bukuService.buatBukuBaru(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Buku> perbaruiBukuAda(@PathVariable Long id, @Valid @RequestBody BukuRequestDTO dto) {
        return ResponseEntity.ok(bukuService.perbaruiBuku(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> musnahkanBuku(@PathVariable Long id) {
        bukuService.hapusBuku(id);
        return ResponseEntity.noContent().build();
    }
}
