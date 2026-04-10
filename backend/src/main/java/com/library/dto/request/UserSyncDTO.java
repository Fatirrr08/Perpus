package com.library.dto.request;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

public class UserSyncDTO {

    @NotBlank
    private String uidFirebase;

    @NotBlank
    private String nama;

    @NotBlank
    @Email
    private String email;

    // Rahasia khusus untuk mendaftarkan ADMIN saat SSO berlangsung (hanya Developer yang menyisipkan ini di Payload POST)
    private String kodeRahasiaMendaftarAdmin; 

    public String getUidFirebase() { return uidFirebase; }
    public void setUidFirebase(String uidFirebase) { this.uidFirebase = uidFirebase; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getKodeRahasiaMendaftarAdmin() { return kodeRahasiaMendaftarAdmin; }
    public void setKodeRahasiaMendaftarAdmin(String kodeRahasiaMendaftarAdmin) { this.kodeRahasiaMendaftarAdmin = kodeRahasiaMendaftarAdmin; }
}
