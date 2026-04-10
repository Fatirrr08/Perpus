package com.library.controller;

import com.library.dto.request.PeminjamanRequestDTO;
import com.library.model.Peminjaman;
import com.library.service.TransaksiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/transaksi")
public class TransaksiController {

    @Autowired
    private TransaksiService transaksiService;

    // Untuk dipanggil dari halaman Anggota
    @PostMapping("/pinjam")
    public ResponseEntity<Peminjaman> peminjamanBuku(@Valid @RequestBody PeminjamanRequestDTO payload) {
        Peminjaman resi = transaksiService.pinjamBuku(payload);
        return new ResponseEntity<>(resi, HttpStatus.CREATED);
    }

    // Untuk dipanggil dari halaman Tabel Admin Petugas
    @PutMapping("/kembalikan/{idKwitansi}")
    public ResponseEntity<Peminjaman> selesaikanPeminjaman(@PathVariable Long idKwitansi) {
        Peminjaman strukFinal = transaksiService.kembalikanBuku(idKwitansi);
        return ResponseEntity.ok(strukFinal);
    }

    // Histori spesifik satu pengguna
    @GetMapping("/histori/{uidFirebase}")
    public ResponseEntity<List<Peminjaman>> lihatLogPeminjam(@PathVariable String uidFirebase) {
        return ResponseEntity.ok(transaksiService.historiAkunTertentu(uidFirebase));
    }

    // Seluruh aliran log untuk dashboard markas Admin
    @GetMapping("/semua")
    public ResponseEntity<List<Peminjaman>> rekapSeluruhDunia() {
        return ResponseEntity.ok(transaksiService.dapatkanSeluruhAntrean());
    }
}
