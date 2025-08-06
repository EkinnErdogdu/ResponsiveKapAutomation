package steps;

import com.thoughtworks.gauge.AfterScenario;
import com.thoughtworks.gauge.AfterSuite;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Hooks {

    @AfterScenario
    public void cleanUpOutputFile() {
        String path = "src/test/resources/sorted_output.txt";
        try {
            File file = new File(path);
            if (file.exists()) {
                Files.delete(Paths.get(path));
                System.out.println("Test sonrası sorted_output.txt dosyası silindi.");
            } else {
                System.out.println("sorted_output.txt bulunamadı, silinecek bir şey yok.");
            }
        } catch (Exception e) {
            System.out.println("Dosya silinirken hata oluştu: " + e.getMessage());
        }
    }

    @AfterSuite
    public void afterSuite() {
        WebDriver driver = DriverFactory.getExistingDriver();
        if (driver != null) {
            driver.quit();
            System.out.println("Tüm tarayıcı pencereleri kapatıldı");
        }
    }
}





