package com.library.dto.response;

public class SyncUserResponseDTO {
    private String uid;
    private String role; // "ADMIN" atau "ANGGOTA"
    private String message;

    public SyncUserResponseDTO(String uid, String role, String message) {
        this.uid = uid;
        this.role = role;
        this.message = message;
    }

    // Getters
    public String getUid() { return uid; }
    public String getRole() { return role; }
    public String getMessage() { return message; }
}
