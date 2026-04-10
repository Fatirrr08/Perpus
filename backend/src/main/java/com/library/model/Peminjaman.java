package com.library.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "peminjaman")
public class Peminjaman {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relasi yang merujuk pada tabel anggota sesuai MappedSuperclass
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anggota_uid", nullable = false)
    private Anggota anggota;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buku_id", nullable = false)
    private Buku buku;

    @Column(name = "tanggal_pinjam", nullable = false)
    private LocalDate tanggalPinjam;

    @Column(name = "tanggal_kembali")
    private LocalDate tanggalKembali;

    @Column(nullable = false)
    private String status; // "DIPINJAM", "DIKEMBALIKAN"

    @Column(nullable = false)
    private Double denda;

    public Peminjaman() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Anggota getAnggota() { return anggota; }
    public void setAnggota(Anggota anggota) { this.anggota = anggota; }

    public Buku getBuku() { return buku; }
    public void setBuku(Buku buku) { this.buku = buku; }

    public LocalDate getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(LocalDate tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }

    public LocalDate getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(LocalDate tanggalKembali) { this.tanggalKembali = tanggalKembali; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getDenda() { return denda; }
    public void setDenda(Double denda) { this.denda = denda; }
}
