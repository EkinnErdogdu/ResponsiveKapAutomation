# 📊 Responsive KAP Test Otomasyon Projesi

Bu proje, kap.org.tr'de yer alan "Fon Bildirimi" sorgularının hem web hem de mobil responsive görünümlerde otomatik olarak test edilmesini sağlamaktadır.
Testler, kullanıcıların belirli tarih aralıklarında ve anahtar kelime filtreleriyle fon bildirimlerini doğru şekilde görüntüleyip, PDF ve JSON çıktılarının sistemle uyumunu kontrol etmeyi hedefler.
---

## 🎯 Proje Amacı

Kullanıcıların KAP sitesindeki fon bildirimlerini;

- Belirli bir **tarih aralığı** seçerek,
- **Anahtar kelime** filtresiyle arama yaparak,
- İlgili bildirimlerin **PDF ve JSON içeriklerinin** doğruluğunu kontrol ederek,

sorunsuzca sorgulayabildiğini otomatik olarak test etmek hedeflenmiştir.

---

## 🔍 Test Edilen Senaryo Akışı
Aşağıdaki adımlar hem Web hem de Mobil cihazlardaki responsive tasarımlar için çalışmaktadır:
1. **kap.org.tr** ana sayfası açılır.
2. `Bildirim Sorguları > Detaylı Sorgu` sekmesine gidilir.
3. “Fon Bildirimi” tabı seçilir.
4. Takvim bileşeni kullanılarak **01.05.2025** tarihi seçilir.
5. Arama sonucu listesinde `"temettü"` içeren ilk satıra tıklanır.
6. Açılan bildirimin PDF dosyası indirilir.
7. Açılan sayfadan **PDF dosyası indirilir** ve içerik doğrulaması yapılır.
8. Servisten dönen JSON yanıtı:
    - Alfabetik olarak şirket adına göre
    - Tarihe göre (kronolojik)
    - Endeks numarasına göre artan şekilde sıralanarak `sorted_output.txt` dosyasına kaydedilir.
9. Test sonunda `sorted_output.txt` dosyası silinir (temizlik işlemi yapılır).

---


## 🧪 Kullanılan Teknolojiler

- ✅ **Java 11**
- ✅ **Gauge Framework**
- ✅ **Selenium WebDriver**
- ✅ **Maven**
- ✅ **Apache PDFBox** – PDF içerik doğrulama
- ✅ **RestAssured** – JSON doğrulama ve API testleri
- ✅ **JUnit 4**
- ✅ **Responsive Testler için Mobil Emülasyon (pixel 2, nexus 5, iphone x)**

---

## ⚙️ Kurulum

1. Projeyi klonlayın:
   ```bash
   git clone https://github.com/kullanici-adi/ResponsiveKapAutomation.git

📁 Proje Yapısı

├── specs/
│   └── KapFonBildirim.spec         → Test senaryoları (Gauge)
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── org.example/        → Ortak sınıflar ve utils
│   │   │   └── utils/
│   │   │       ├── CompanySorter.java
│   │   │       ├── DriverFactory.java
│   │   │       └── PdfUtils.java
│   │   └── resources/
│   │       └── kap_data.json       → JSON test verisi
│
│   ├── test/
│   │   ├── java/
│   │   │   └── org.example/
│   │   │       ├── pages/
│   │   │       │   └── KapFonBildirimPage.java
│   │   │       ├── steps/
│   │   │       │   ├── Hooks.java
│   │   │       │   ├── KapFonBildirimSteps.java
│   │   │       │   └── StepImplementation.java
│   │   └── resources/
                └── sorted_output.txt (test anında oluşur, sonra silinir)
│
├── reports/                        → Test raporları (HTML vs.)
├── target/                         → Derleme çıktıları
├── pom.xml                         → Maven proje yapılandırma dosyası
└── README.md

ℹ️ Arama sonuçlarının doğruluğunu kontrol etmek amacıyla `sorted_output.txt` adında geçici bir dosya `src/test/resources` altında oluşturulmaktadır. Bu dosya, test sonunda otomatik olarak silinir.

## 🛠️ Teknik Zorluklar ve Çözümler

- Material UI Date Picker bileşeni, geleneksel <input> yapısına sahip olmadığından sendKeys() gibi doğrudan metin giriş yöntemleriyle tarih atanamaz.
Bu bileşen, tarih seçiminde kullanıcıdan yıl, ay ve gün için her birini ayrı ayrı birer button elementi üzerinden seçmesini bekler. Bu da otomasyon sırasında buton bazlı etkileşim gerektirir.
Bu nedenle, testlerde clickYear(), chooseMonth(), chooseDay() gibi metodlarla yıl/ay/gün seçimleri doğrudan tıklama ile yapılmıştır.
- Mobil cihaz görünümünde (örneğin Pixel 2), bu bileşen farklı bir DOM yapısı render ettiği için:
Gerekli butonların görünür hale gelmesi için scroll işlemleri (scrollIntoView) uygulanmıştır,
Tıklamaların doğru şekilde çalışması için JavaScript Executor ile etkileşim sağlanmıştır.
- Ayrıca explicit wait mekanizması (WebDriverWait) ile bileşenin hazır olup olmadığı kontrol edilmiştir.
Bu sayede, takvim alanı hem web hem de mobil responsive yapıda doğru şekilde kontrol edilebilir hale getirilmiştir.
- Mobil görünümde PDF İndir butonu DOM'da yer almadığı için, bu step cihaz türüne göre koşullu olarak Gauge içinde atlanacak şekilde yapılandırıldı.
- Test ortamı, Gauge Framework ile tanımlı cihaz türüne göre (`web` ya da `pixel 2`) dinamik şekilde çalışacak şekilde yapılandırılmıştır.
- JSON sıralama işlemi sonunda dosya çıktısı alınmakta ve son adımda sistemden silinmektedir.



