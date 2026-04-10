package com.library.model;

import javax.persistence.*;

@Entity
@Table(name = "buku")
public class Buku {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String judul;
    
    @Column(nullable = false)
    private String penulis;
    
    @Column(nullable = false)
    private Integer stok;

    public Buku() {}

    public Buku(String judul, String penulis, Integer stok) {
        this.judul = judul;
        this.penulis = penulis;
        this.stok = stok;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }
    
    public String getPenulis() { return penulis; }
    public void setPenulis(String penulis) { this.penulis = penulis; }
    
    public Integer getStok() { return stok; }
    public void setStok(Integer stok) { this.stok = stok; }
}
