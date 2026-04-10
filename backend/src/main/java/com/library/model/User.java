package com.library.model;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class User {
    
    @Id
    @Column(name = "uid_firebase", length = 128, nullable = false)
    private String uidFirebase;

    @Column(nullable = false)
    private String nama;

    @Column(nullable = false, unique = true)
    private String email;

    // Default Constructor for JPA
    public User() {}

    public User(String uidFirebase, String nama, String email) {
        this.uidFirebase = uidFirebase;
        this.nama = nama;
        this.email = email;
    }

    // Getters and Setters
    public String getUidFirebase() { return uidFirebase; }
    public void setUidFirebase(String uidFirebase) { this.uidFirebase = uidFirebase; }
    
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
