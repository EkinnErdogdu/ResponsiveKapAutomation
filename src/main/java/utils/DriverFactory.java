package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class DriverFactory {
    private static WebDriver driver;
    private static String aktifCihazTuru;


    public static void setAktifCihazTuru(String cihazTuru) {
        aktifCihazTuru = cihazTuru;
    }


    public static String getAktifCihazTuru() {
        return aktifCihazTuru;
    }

    public static WebDriver getExistingDriver() {
        return driver;
    }


    public static WebDriver getDriver(String cihazTuru) {
        aktifCihazTuru = cihazTuru;

        if (driver != null) {
            driver.quit();
        }

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        if (isMobileDevice(cihazTuru)) {
            Map<String, Object> deviceMetrics = new HashMap<>();
            String userAgent = "";

            switch (cihazTuru.toLowerCase()) {
                case "pixel 2":
                    deviceMetrics.put("width", 411);
                    deviceMetrics.put("height", 731);
                    deviceMetrics.put("pixelRatio", 2.6);
                    userAgent = "Mozilla/5.0 (Linux; Android 8.0.0; Pixel 2)";
                    break;

                case "nexus 5":
                    deviceMetrics.put("width", 360);
                    deviceMetrics.put("height", 640);
                    deviceMetrics.put("pixelRatio", 3.0);
                    userAgent = "Mozilla/5.0 (Linux; Android 4.4.2; Nexus 5)";
                    break;

                case "iphone x":
                    deviceMetrics.put("width", 375);
                    deviceMetrics.put("height", 812);
                    deviceMetrics.put("pixelRatio", 3.0);
                    userAgent = "Mozilla/5.0 (iPhone; CPU iPhone OS 11_0 like Mac OS X)";
                    break;


                default:
                    System.out.println("Bilinmeyen cihaz türü, masaüstü modda başlatılıyor.");
                    return startDesktopDriver();
            }

            Map<String, Object> mobileEmulation = new HashMap<>();
            mobileEmulation.put("deviceMetrics", deviceMetrics);
            mobileEmulation.put("userAgent", userAgent);

            options.setExperimentalOption("mobileEmulation", mobileEmulation);
            System.out.println("Mobil modda başlatıldı: " + cihazTuru);

            driver = new ChromeDriver(options);

        } else {
            driver = startDesktopDriver();
        }

        return driver;
    }


    private static WebDriver startDesktopDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        System.out.println("Web modda başlatıldı");
        return new ChromeDriver(options);
    }


    private static boolean isMobileDevice(String cihazTuru) {
        return cihazTuru != null && (
                cihazTuru.equalsIgnoreCase("pixel 2") ||
                        cihazTuru.equalsIgnoreCase("nexus 5") ||
                        cihazTuru.equalsIgnoreCase("iphone x")
        );
    }
    public static boolean isMobile() {
        return isMobileDevice(aktifCihazTuru);
    }

}
