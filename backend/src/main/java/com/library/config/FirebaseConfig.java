package com.library.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.io.InputStream;

@Configuration
public class FirebaseConfig {

    private static final Logger logger = LoggerFactory.getLogger(FirebaseConfig.class);

    @PostConstruct
    public void initialize() {
        try {
            // Mencari File Rahasia JSON di Root folder resources (Compiled via Maven)
            InputStream serviceAccount = getClass().getClassLoader().getResourceAsStream("firebase-service-account.json");

            if (serviceAccount == null) {
                logger.warn("⚠️ Peringatan Kritis: 'firebase-service-account.json' tidak diketemukan. Integrasi Firebase SDK dimatikan.");
                return;
            }

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            // Memastikan agar instansiasi tak tercampur di reload server
            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
                logger.info("🔥 Status Koneksi Admin: Berhasil Menancapkan Urat Nadi SDK Firebase (Connected!)");
            }
        } catch (Exception e) {
            logger.error("❌ Terjadi Malfungsi Fatal saat menghidupkan Firebase Admin SDK: ", e);
            // Sering terjadi hanya karena file JSON formatnya asal/tidak asli. Mengarahkan developer untuk memperbarui file.
            logger.info("Solusi: Pastikan 'firebase-service-account.json' telah Anda timpa secara sempurna dengan kredensial utuh dari Google Cloud Shell!");
        }
    }
}
