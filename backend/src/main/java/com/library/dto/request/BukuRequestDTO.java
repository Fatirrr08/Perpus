package com.library.dto.request;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class BukuRequestDTO {
    
    @NotBlank(message = "Judul buku mutlak harus diisi")
    private String judul;

    @NotBlank(message = "Penulis buku dilarang kosong")
    private String penulis;

    @NotNull(message = "Alokasi stok tak boleh null")
    @Min(value = 0, message = "Stok awal buku tidak boleh di bawah 0")
    private Integer stok;

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getPenulis() { return penulis; }
    public void setPenulis(String penulis) { this.penulis = penulis; }

    public Integer getStok() { return stok; }
    public void setStok(Integer stok) { this.stok = stok; }
}
