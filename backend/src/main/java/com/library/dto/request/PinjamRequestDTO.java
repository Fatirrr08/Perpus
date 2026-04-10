package com.library.dto.request;

public class PinjamRequestDTO {
    private String idAnggota;
    private String idBuku;
    private int durasiHari; // Contoh: 7 hari

    // Getters and Setters
    public String getIdAnggota() { return idAnggota; }
    public void setIdAnggota(String idAnggota) { this.idAnggota = idAnggota; }

    public String getIdBuku() { return idBuku; }
    public void setIdBuku(String idBuku) { this.idBuku = idBuku; }

    public int getDurasiHari() { return durasiHari; }
    public void setDurasiHari(int durasiHari) { this.durasiHari = durasiHari; }
}
