package com.library.service;

import com.library.dto.request.UserSyncDTO;
import com.library.model.Admin;
import com.library.model.Anggota;
import com.library.repository.AdminRepository;
import com.library.repository.AnggotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private AnggotaRepository anggotaRepository;

    @Autowired
    private AdminRepository adminRepository;

    // Secret Key yang hanya diketahui Owner. Jika string payload cocok dengan kunci ini,
    // maka akun yang mendaftarkan SSO akan diangkat menjadi dewa (Super Admin).
    private static final String DEV_SECRET_KEY = "SANG_PENCIPTA_SYS_LIBRARY";

    @Transactional
    public Map<String, String> sinkronisasiAkunFirebase(UserSyncDTO dto) {
        
        Map<String, String> response = new HashMap<>();

        // Langkah 1: Jika sudah ada di Tabel Admin, langsung biarkan masuk
        Optional<Admin> adaAdmin = adminRepository.findById(dto.getUidFirebase());
        if (adaAdmin.isPresent()) {
            response.put("role", "ADMIN");
            response.put("message", "Otorisasi Super Admin Diberikan. Selamat datang kembali.");
            return response;
        }

        // Langkah 2: Jika sudah ada di Tabel Anggota, langsung biarkan masuk
        Optional<Anggota> adaAnggota = anggotaRepository.findById(dto.getUidFirebase());
        if (adaAnggota.isPresent()) {
            response.put("role", "ANGGOTA");
            response.put("message", "Verifikasi Otorisasi Klien berhasil.");
            return response;
        }

        // Langkah 3: AKUN BARU? Cek apakah dia menyisipkan kode cheat Secret
        if (DEV_SECRET_KEY.equals(dto.getKodeRahasiaMendaftarAdmin())) {
            Admin adminBaru = new Admin(dto.getUidFirebase(), dto.getNama(), dto.getEmail());
            adminRepository.save(adminBaru);
            
            response.put("role", "ADMIN");
            response.put("message", "Akun Admin Baru Telah Diciptakan Melalui Secret Key!");
            return response;
        }

        // Langkah 4: Registrasi Anggota secara Normal (Skenario Utama)
        Anggota anggotaBaru = new Anggota(dto.getUidFirebase(), dto.getNama(), dto.getEmail(), "REG-" + System.currentTimeMillis());
        anggotaRepository.save(anggotaBaru);

        response.put("role", "ANGGOTA");
        response.put("message", "Registrasi Otomatis (SSO Sinkronisasi Anggota) Berhasil Penuh.");
        
        return response;
    }
}
