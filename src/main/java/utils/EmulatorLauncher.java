package utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.TimeUnit;

public class EmulatorLauncher {

    public static void launchEmulator() {
        try {
            System.out.println("📱 Emulator başlatılıyor: Pixel_7_Pro");
            Process process = Runtime.getRuntime().exec("emulator -avd Pixel_7_Pro");

            // Emulator'un tamamen başlamasını bekle
            waitForEmulatorReady();

        } catch (IOException e) {
            System.err.println("❌ Emulator başlatılırken hata oluştu: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void waitForEmulatorReady() {
        try {
            System.out.println("⏳ Emulator hazır olana kadar bekleniyor...");
            int maxAttempts = 60; // Maksimum 60 saniye bekle
            int attempt = 0;

            while (attempt < maxAttempts) {
                Process process = Runtime.getRuntime().exec("adb devices");
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;
                boolean deviceFound = false;

                while ((line = reader.readLine()) != null) {
                    if (line.contains("emulator") && line.contains("device")) {
                        deviceFound = true;
                        break;
                    }
                }

                if (deviceFound) {
                    System.out.println("✅ Emulator hazır!");
                    // Emulator tamamen boot olana kadar ekstra bekle
                    TimeUnit.SECONDS.sleep(5);
                    return;
                }

                TimeUnit.SECONDS.sleep(1);
                attempt++;
            }

            System.out.println("⚠️ Emulator bekleme süresi doldu, ancak devam ediliyor...");

        } catch (Exception e) {
            System.err.println("Emulator kontrolü sırasında hata: " + e.getMessage());
        }
    }
}