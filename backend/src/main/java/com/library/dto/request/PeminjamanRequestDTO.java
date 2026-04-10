package com.library.dto.request;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class PeminjamanRequestDTO {

    @NotBlank(message = "UID Firebase milik Anggota Peminjam wajib disertakan di permohonan API")
    private String uidAnggota;
    
    @NotNull(message = "ID Buku dilarang Null")
    private Long idBuku;

    public String getUidAnggota() { return uidAnggota; }
    public void setUidAnggota(String uidAnggota) { this.uidAnggota = uidAnggota; }

    public Long getIdBuku() { return idBuku; }
    public void setIdBuku(Long idBuku) { this.idBuku = idBuku; }
}
