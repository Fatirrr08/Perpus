package com.library.model;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "admin")
public class Admin extends User {
    
    // Anda bisa menambah field spesifik admin seperti "divisi" atau "jabatan"
    public Admin() { super(); }

    public Admin(String uidFirebase, String nama, String email) {
        super(uidFirebase, nama, email);
    }
}
