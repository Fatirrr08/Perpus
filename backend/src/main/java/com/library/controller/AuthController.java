package com.library.controller;

import com.library.dto.request.UserSyncDTO;
import com.library.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Walau sudah diatur WebConfig, ini pengaman ekstra untuk Controller ini
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/sync")
    public ResponseEntity<Map<String, String>> sinkronisasiSso(@Valid @RequestBody UserSyncDTO request) {
        Map<String, String> responseAsli = authService.sinkronisasiAkunFirebase(request);
        return ResponseEntity.ok(responseAsli);
    }
}
