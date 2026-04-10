package com.library.service;

import com.library.dto.request.PeminjamanRequestDTO;
import com.library.exception.ResourceNotFoundException;
import com.library.model.Anggota;
import com.library.model.Buku;
import com.library.model.Peminjaman;
import com.library.repository.AnggotaRepository;
import com.library.repository.BukuRepository;
import com.library.repository.PeminjamanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class TransaksiService {

    @Autowired
    private PeminjamanRepository peminjamanRepository;
    
    @Autowired
    private BukuRepository bukuRepository;
    
    @Autowired
    private AnggotaRepository anggotaRepository;

    private static final int HARI_DIIZINKAN_MEMINJAM = 7;
    private static final double DENDA_PER_HARI = 2000.0;

    @Transactional
    public Peminjaman pinjamBuku(PeminjamanRequestDTO dto) {
        
        // 1. Seret Data Pemesan (Anggota)
        Anggota anggota = anggotaRepository.findById(dto.getUidAnggota())
                .orElseThrow(() -> new ResourceNotFoundException("Fraud: Anggota dengan Firebase ID tersebut belum terdaftar SSO."));

        // 2. Seret Data Target (Buku)
        Buku buku = bukuRepository.findById(dto.getIdBuku())
                .orElseThrow(() -> new ResourceNotFoundException("Tindakan illegal: Kode Buku tidak dikenali mesin."));

        // 3. Validasi Mesin Stok
        if (buku.getStok() <= 0) {
            throw new RuntimeException("KAMI MOHON MAAF: Stok Buku '" + buku.getJudul() + "' sedang dirental dan kosong secara fisik.");
        }

        // 4. Modifikasi Atomik MySQL (ACID Properties dijamin oleh @Transactional)
        buku.setStok(buku.getStok() - 1);
        bukuRepository.save(buku);

        // 5. Pencatatan Transaksi
        Peminjaman kwitansi = new Peminjaman();
        kwitansi.setAnggota(anggota);
        kwitansi.setBuku(buku);
        kwitansi.setTanggalPinjam(LocalDate.now());
        // kwitansi.setTanggalKembali(null); // NULL di awal karena bukunya masih jalan-jalan
        kwitansi.setStatus("DIPINJAM");
        kwitansi.setDenda(0.0);

        return peminjamanRepository.save(kwitansi);
    }

    @Transactional
    public Peminjaman kembalikanBuku(Long idKwitansiPeminjaman) {
        
        Peminjaman transaksi = peminjamanRepository.findById(idKwitansiPeminjaman)
                .orElseThrow(() -> new ResourceNotFoundException("Nomor resi Peminjaman tidak valid."));

        if ("DIKEMBALIKAN".equals(transaksi.getStatus())) {
            throw new RuntimeException("Tindakan Berulang (Spam): Transaksi buku ini sudah diselesaikan sebelumnya.");
        }

        // Kalkulasi Waktu Beli Belah (Space-Time) Algo
        LocalDate hariIniDikembalikan = LocalDate.now();
        transaksi.setTanggalKembali(hariIniDikembalikan);

        // Hitung selisih umur hari pinjaman
        long selisihHari = ChronoUnit.DAYS.between(transaksi.getTanggalPinjam(), hariIniDikembalikan);
        
        double dendaHarusDibayar = 0;
        if (selisihHari > HARI_DIIZINKAN_MEMINJAM) {
            long hariKeterlambatan = selisihHari - HARI_DIIZINKAN_MEMINJAM;
            dendaHarusDibayar = hariKeterlambatan * DENDA_PER_HARI;
        }
        
        transaksi.setDenda(dendaHarusDibayar);
        transaksi.setStatus("DIKEMBALIKAN");

        // Pulihkan Kuantitas Persediaan (Stok kembali + 1)
        Buku bukuDikembalikan = transaksi.getBuku();
        bukuDikembalikan.setStok(bukuDikembalikan.getStok() + 1);
        bukuRepository.save(bukuDikembalikan);

        return peminjamanRepository.save(transaksi);
    }

    public List<Peminjaman> historiAkunTertentu(String uidFirebase) {
        return peminjamanRepository.findByAnggotaUidFirebase(uidFirebase);
    }

    public List<Peminjaman> dapatkanSeluruhAntrean() {
        return peminjamanRepository.findAll();
    }
}
