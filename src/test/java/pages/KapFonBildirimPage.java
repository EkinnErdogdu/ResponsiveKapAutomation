package pages;


import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverFactory;

import java.time.Duration;
import java.util.ArrayList;


public class KapFonBildirimPage {
    WebDriver driver;

    public KapFonBildirimPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//div[@class='border-none']//button[contains(.,'Bildirim Sorguları')])[1]")
    public WebElement bildirimSorgulariMenu;
    @FindBy(xpath = "//a[contains(text(),'Detaylı Sorgu')]")
    public WebElement detayliSorguMenu;
    @FindBy(xpath = "//li[@class='me-2']//button[.='Fon Bildirimi']")
    public WebElement fonBildirimTab;
    @FindBy(xpath = "//button[contains(@class, 'mobile-menu-button')]")
    public WebElement mobilMenuButton;
    @FindBy(xpath = "(//button[contains(@class,  'MuiButtonBase-root MuiIconButton-root MuiIconButton-edgeEnd MuiIconButton-sizeMedium css-1x0k9l4')])[3]")
    public WebElement calenderIcon;
    @FindBy(xpath = "(//label[contains(text(), 'Başlangıç Tarihi')]/following::input[1])[2]")
    public WebElement calendarAreaMobil;
    @FindBy(xpath = "//button[contains(@class, 'MuiPickersCalendarHeader-switchViewButton')]")
    public WebElement arrowIcon;
    @FindBy(xpath = "//button[@aria-label='Mayıs']")
    public WebElement chooseMonth;
    @FindBy(xpath = "(//button[@role='gridcell'][contains(.,'1')])[1]")
    public WebElement chooseDay;
    @FindBy(xpath = "(//button[contains(text(),'Ara')])[2]")
    public WebElement searchButtonWeb;
    @FindBy(xpath = "//a[contains(@href, '/tr/api/BildirimPdf') and contains(@class, 'bg-transparent')]")
    public WebElement pdfDownloadButton;


    public void clickBildirimSorgulariMenu() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        if (DriverFactory.isMobile()) {
            try {

                WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(mobilMenuButton));
                js.executeScript("arguments[0].scrollIntoView(true);", menuButton);
                Thread.sleep(300);
                js.executeScript("arguments[0].click();", menuButton);
                System.out.println("Mobil menü açıldı (hamburger icon)");


                WebElement mobilMenu = wait.until(ExpectedConditions.elementToBeClickable(bildirimSorgulariMenu));
                js.executeScript("arguments[0].click();", mobilMenu);
                System.out.println("Mobil: Bildirim Sorguları butonuna tıklandı");

            } catch (Exception e) {
                System.out.println("Mobilde menüye veya Bildirim Sorguları butonuna tıklanamadı: " + e.getMessage());
            }

        } else {

            WebElement webMenu = wait.until(ExpectedConditions.elementToBeClickable(bildirimSorgulariMenu));
            js.executeScript("arguments[0].click();", webMenu);
            System.out.println("Web: Bildirim Sorguları butonuna tıklandı");
        }
    }


    public void clickDetayliSorguMenu() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        if (DriverFactory.isMobile()) {

            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(detayliSorguMenu));
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            js.executeScript("arguments[0].click();", element);
            System.out.println("Mobilde Detaylı Sorgu menüsüne tıklandı");

        } else {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(detayliSorguMenu));
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            js.executeScript("arguments[0].click();", element);
            System.out.println("Web'de Detaylı Sorgu menüsüne tıklandı");
        }
    }


    public void clickFonBildirimTab() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;


        if (DriverFactory.isMobile()) {

            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(fonBildirimTab));
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            js.executeScript("arguments[0].click();", element);
            System.out.println("Mobilde Detaylı Sorgu menüsüne tıklandı");

        } else {

            WebElement element = wait.until(ExpectedConditions.visibilityOf(fonBildirimTab));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            System.out.println("Fon Bildirim tabına tıklandı");
        }


    }

    public void clickDatePicker() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;


        try {
            if (DriverFactory.isMobile()) {
                js.executeScript("window.scrollBy(0, 750);");
                Thread.sleep(500);

                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(calendarAreaMobil));
                js.executeScript("arguments[0].scrollIntoView(true);", element);
                Thread.sleep(300);
                js.executeScript("arguments[0].click();", element);
                System.out.println("Mobilde tarih alanına tıklandı");


            } else {
                WebElement element = wait.until(ExpectedConditions.visibilityOf(calenderIcon));
                js.executeScript("arguments[0].scrollIntoView(true);", element);
                js.executeScript("arguments[0].click();", element);
                System.out.println("Webde takvim ikonuna tıklandı");
            }
        } catch (InterruptedException e) {
            System.out.println("Sleep sırasında kesilme oldu: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("Takvim ikonuna tıklanırken genel hata: " + e.getMessage());
        }
    }

    public void chooseMonth() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;


        try {
            if (DriverFactory.isMobile()) {

                js.executeScript("window.scrollBy(0, 750);");
                Thread.sleep(500);

                WebElement element = wait.until(ExpectedConditions.visibilityOf(arrowIcon));
                js.executeScript("arguments[0].scrollIntoView(true);", element);
                js.executeScript("arguments[0].click();", element);
                System.out.println("Mobilde takvim ikonuna tıklandı");
                js.executeScript("arguments[0].click();", element);

                js.executeScript("window.scrollBy(0, -200);");
                WebElement element2 = wait.until(ExpectedConditions.visibilityOf(chooseMonth));
                js.executeScript("arguments[0].scrollIntoView(true);", element2);
                js.executeScript("arguments[0].click();", element2);
                System.out.println("Mobilde ay seçildi");
                js.executeScript("window.scrollBy(0, -200);");

                WebElement element3 = wait.until(ExpectedConditions.visibilityOf(chooseDay));
                js.executeScript("arguments[0].scrollIntoView(true);", element3);
                js.executeScript("arguments[0].click();", element3);
                System.out.println("Mobilde gün seçildi");


                Actions actions = new Actions(driver);
                actions.sendKeys(Keys.ESCAPE).perform();
                System.out.println("Tarih popup ESC tuşu ile kapatıldı.");

            } else {
                WebElement element = wait.until(ExpectedConditions.visibilityOf(arrowIcon));
                js.executeScript("arguments[0].scrollIntoView(true);", element);
                js.executeScript("arguments[0].click();", element);
                System.out.println("Webde takvim ikonuna tıklandı");
                js.executeScript("arguments[0].click();", element);

                js.executeScript("window.scrollBy(0, -200);");
                WebElement element2 = wait.until(ExpectedConditions.visibilityOf(chooseMonth));
                js.executeScript("arguments[0].scrollIntoView(true);", element2);
                js.executeScript("arguments[0].click();", element2);
                System.out.println("Webde ay seçildi");
                js.executeScript("window.scrollBy(0, -200);");

                WebElement element3 = wait.until(ExpectedConditions.visibilityOf(chooseDay));
                js.executeScript("arguments[0].scrollIntoView(true);", element3);
                js.executeScript("arguments[0].click();", element3);
                System.out.println("Webde gün seçildi");


            }
        } catch (InterruptedException e) {
            System.out.println("Sleep sırasında kesilme oldu: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("Takvim ikonuna tıklanırken genel hata: " + e.getMessage());
        }
    }

    public void clickSearch() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            if (DriverFactory.isMobile()) {
                js.executeScript("window.scrollBy(0, 750);");
                Thread.sleep(500);

                WebElement element = wait.until(ExpectedConditions.visibilityOf(searchButtonWeb));
                js.executeScript("arguments[0].scrollIntoView(true);", element);
                js.executeScript("arguments[0].click();", element);
                System.out.println("Mobilde ara butonuna tıklandı");


            } else {

                WebElement element = wait.until(ExpectedConditions.visibilityOf(searchButtonWeb));
                js.executeScript("arguments[0].scrollIntoView(true);", element);
                js.executeScript("arguments[0].click();", element);
                System.out.println("🖥️ Webde ara butonuna tıklandı");
                js.executeScript("arguments[0].click();", element);

            }
        } catch (InterruptedException e) {
            System.out.println("Sleep sırasında kesilme oldu: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("Takvim ikonuna tıklanırken genel hata: " + e.getMessage());
        }
    }

    public void clickRowByKeyword(String keyword, WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String xpathTrWeb = String.format(
                "//table//tr[td[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZÇĞİÖŞÜ', 'abcdefghijklmnopqrstuvwxyzçğiöşü'), '%s')]][1]",
                keyword.toLowerCase()
        );

        WebElement xpathTrMobil = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//td[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZÇĞİÖŞÜ', 'abcdefghijklmnopqrstuvwxyzçğiöşü'), 'temettü')])[1]")
        ));


        try {
            if (DriverFactory.isMobile()) {
                js.executeScript("window.scrollBy(0, 750);");
                Thread.sleep(500);

                js.executeScript("arguments[0].scrollIntoView(true);", xpathTrMobil);
                Thread.sleep(500);
                js.executeScript("arguments[0].click();", xpathTrMobil);
                System.out.println("Mobilde 'temettü' içeren ilk satıra tıklandı.");

            } else {

                js.executeScript("window.scrollBy(0, -250);");

                WebElement trElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpathTrWeb)));

                WebElement clickableTd = trElement.findElement(By.xpath(".//td[@name='notification-navigation']"));


                js.executeScript("arguments[0].scrollIntoView({block:'center'});", clickableTd);
                wait.until(ExpectedConditions.elementToBeClickable(clickableTd));
                Thread.sleep(300);


                js.executeScript("arguments[0].click();", clickableTd);
                System.out.println("Beklenen '" + keyword + "' içeren satırdaki hücreye tıklandı.");
            }

        } catch (Exception e) {
            System.out.println("Beklenen '" + keyword + "' satırı bulunamadı veya tıklanamadı: " + e.getMessage());
        }
    }

    public void downloadPdf() {
        System.out.println("DownloadPdf() çağrıldı");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            System.out.println("Sekme sayısı (downloadPdf içinde): " + tabs.size());

            driver.switchTo().window(tabs.get(1));
            WebElement element = wait.until(ExpectedConditions.visibilityOf(pdfDownloadButton));
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            js.executeScript("arguments[0].click();", element);
            System.out.println("PDF indirildi.");
        } catch (Exception e) {
            System.out.println("PDF indirilemedi: " + e.getMessage());
        }
    }


    public void navigateToKap() {
        driver.get("https://www.kap.org.tr");
    }
}


