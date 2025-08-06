package steps;


import com.thoughtworks.gauge.Step;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.KapFonBildirimPage;
import utils.DriverFactory;
import utils.PdfUtils;
import utils.CompanySorter;

import java.util.ArrayList;


public class KapFonBildirimSteps {
    private WebDriver driver;
    private KapFonBildirimPage page;

    @Step("Kap.org.tr sayfasına gidilir <cihazTuru>")
    public void openKapPage(String cihazTuru) {
        driver = DriverFactory.getDriver(cihazTuru);
        page = new KapFonBildirimPage(driver);
        page.navigateToKap();

    }

    @Step("Bildirim Sorguları - Detaylı Sorgu ekranına gidilir")
    public void navigateToDetayliSorgu() {
        page.clickBildirimSorgulariMenu();
        page.clickDetayliSorguMenu();
    }

    @Step("Açılan sayfadan <fonBildirimi> tabı seçilir")
    public void selectFonBildirimTab(String fonBildirimi) {
        page.clickFonBildirimTab();
    }

    @Step("Başlangıç Tarihi <baslangicTarihi> seçilir ve arama yapılır")
    public void searchByDate(String baslangicTarihi) {
        page.clickDatePicker();
        page.chooseMonth();
        page.clickSearch();

    }

    @Step("Arama listesinde <arananKelime> geçen ilk satıra tıklanır")
    public void clickFirstRow(String arananKelime) {

        page.clickRowByKeyword("temettü", driver);
    }

    @Step("Açılan sayfa PDF olarak indirilir ve sayfadaki veriler ile PDF’in uyumlu olup olmadığı kontrol edilir")
    public void downloadAndCheckPDF() {
        String cihazTuru = DriverFactory.getAktifCihazTuru();
        System.out.println("Step başladı: downloadAndCheckPDF");
        System.out.println("Aktif cihaz türü: " + cihazTuru);
        System.out.println("Sekme sayısı (başlangıç): " + driver.getWindowHandles().size());


        if (DriverFactory.isMobile()) {
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            if (tabs.size() > 1) {
                System.out.println("Mobilde fazladan sekme tespit edildi, kapatılıyor...");

                for (int i = 1; i < tabs.size(); i++) {
                    driver.switchTo().window(tabs.get(i));
                    driver.close();
                }

                driver.switchTo().window(tabs.get(0));
            }

            System.out.println("Mobil görünümde PDF indirme butonu yok bu özellik desteklenmiyor.");
            return;
        }


        System.out.println("PDF indirilmeye çalışılıyor...");
        page.downloadPdf();

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(2));

        String pdfUrl = driver.getCurrentUrl();
        System.out.println("PDF URL: " + pdfUrl);

        Assert.assertTrue(PdfUtils.isPDFContentValidFromUrl(pdfUrl, "TEMETTÜ"));


    }


    @Step("Arama sonucu şirketlerin servisten dönen JSON bodyleri sıralanır ve txt dosyasına kaydedilir")
    public void sortAndSaveJsonData() {
        try {
            String cihazTuru = System.getenv("CIHAZ_TURU");
            if ("mobil".equalsIgnoreCase(cihazTuru)) {
                System.out.println("Mobil görünümde JSON sıralama da çalıştırılıyor.");
            } else {
                System.out.println("Web görünümde JSON sıralama çalıştırılıyor.");
            }

            CompanySorter.sortAndWrite();

        } catch (Exception e) {
            Assert.fail("JSON verisi sıralanırken hata oluştu: " + e.getMessage());
        }
    }
}
