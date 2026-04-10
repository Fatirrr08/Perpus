package com.library.service;

import com.library.dto.request.BukuRequestDTO;
import com.library.exception.ResourceNotFoundException;
import com.library.model.Buku;
import com.library.repository.BukuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BukuService {

    @Autowired
    private BukuRepository bukuRepository;

    public List<Buku> dapatkanSemuaBuku() {
        return bukuRepository.findAll();
    }

    public Buku dapatkanBukuBerdasarkanId(Long id) {
        return bukuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Buku dengan ID " + id + " tidak diketemukan di dalam memori!"));
    }

    @Transactional
    public Buku buatBukuBaru(BukuRequestDTO dto) {
        Buku buku = new Buku(dto.getJudul(), dto.getPenulis(), dto.getStok());
        return bukuRepository.save(buku);
    }

    @Transactional
    public Buku perbaruiBuku(Long id, BukuRequestDTO dto) {
        Buku bukuLama = dapatkanBukuBerdasarkanId(id);
        
        bukuLama.setJudul(dto.getJudul());
        bukuLama.setPenulis(dto.getPenulis());
        bukuLama.setStok(dto.getStok());
        
        return bukuRepository.save(bukuLama);
    }

    @Transactional
    public void hapusBuku(Long id) {
        Buku letakBuku = dapatkanBukuBerdasarkanId(id);
        bukuRepository.delete(letakBuku);
    }
}
