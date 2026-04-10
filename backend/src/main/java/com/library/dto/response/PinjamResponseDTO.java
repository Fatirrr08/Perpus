package com.library.dto.response;

import java.util.Date;

public class PinjamResponseDTO {
    private Long idPinjam;
    private String idAnggota;
    private String namaAnggota;
    private String idBuku;
    private String judulBuku;
    private Date tanggalPinjam;
    private Date tanggalKembali;
    private boolean status;

    // Getters and Setters
    public Long getIdPinjam() { return idPinjam; }
    public void setIdPinjam(Long idPinjam) { this.idPinjam = idPinjam; }

    public String getIdAnggota() { return idAnggota; }
    public void setIdAnggota(String idAnggota) { this.idAnggota = idAnggota; }

    public String getNamaAnggota() { return namaAnggota; }
    public void setNamaAnggota(String namaAnggota) { this.namaAnggota = namaAnggota; }

    public String getIdBuku() { return idBuku; }
    public void setIdBuku(String idBuku) { this.idBuku = idBuku; }

    public String getJudulBuku() { return judulBuku; }
    public void setJudulBuku(String judulBuku) { this.judulBuku = judulBuku; }

    public Date getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(Date tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }

    public Date getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(Date tanggalKembali) { this.tanggalKembali = tanggalKembali; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
}
