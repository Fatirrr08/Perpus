package com.library.model;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Column;

@Entity
@Table(name = "anggota")
public class Anggota extends User {
    
    @Column(name = "nomor_keanggotaan", unique = true)
    private String nomorKeanggotaan;

    public Anggota() { super(); }

    public Anggota(String uidFirebase, String nama, String email, String nomorKeanggotaan) {
        super(uidFirebase, nama, email);
        this.nomorKeanggotaan = nomorKeanggotaan;
    }

    public String getNomorKeanggotaan() { return nomorKeanggotaan; }
    public void setNomorKeanggotaan(String nomorKeanggotaan) { this.nomorKeanggotaan = nomorKeanggotaan; }
}
