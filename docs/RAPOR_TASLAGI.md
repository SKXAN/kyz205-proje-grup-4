# KYZ205 Proje Raporu: Öğrenci Not Takip Sistemi

**Grup:** 4
**Üyeler:** Kamer Kaan Şahin, Hasan Enes Yıldırım, Ayşe Eroğlu
**Repo:** https://github.com/SKXAN/kyz205-proje-grup-4
**Tarih:** 22.12.2026

---

## 1. Proje Tanımı ve Amaç

Öğrenci Not Takip Sistemi, öğrencilerin ders notlarını kaydeden, ortalama ve harf notu hesaplayan, sınıf ortalaması ile başarı sıralamasını raporlayan konsol tabanlı bir Java uygulamasıdır. Notların elle takip edilmesi hataya açıktır: ortalama yanlış hesaplanabilir, harf notu sınırları karıştırılabilir, geçersiz bir not fark edilmeden kaydedilebilir. Bu proje, bu işlemleri kuralları kodun içinde tanımlı olan tek bir programda toplar. Programı bir öğretim elemanı ya da öğrenci işleri görevlisi kullanır; menüden öğrenci ve ders tanımlar, öğrenciye vize ve final notu girer. Program ortalamayı (vize %40, final %60), harf notunu ve genel ağırlıklı not ortalamasını (GANO) hesaplar, verileri dosyaya kaydeder ve yeniden açıldığında otomatik olarak yükler.

## 2. Gereksinimler

Proje şartnamesinde Öğrenci Not Takip Sistemi için beş minimum özellik tanımlanmıştır. Aşağıdaki tabloda her özelliğin programda hangi menü seçeneğiyle karşılandığı gösterilmiştir. Şartnamede her projede zorunlu tutulan teknik öğeler de karşılanmıştır: en az üç sınıf (11 sınıf, 1 arayüz ve 1 enum vardır), kalıtım ve arayüz ilişkisi, kapsülleme, koleksiyon kullanımı, dosya okuma/yazma, istisna yönetimi ve en az üç birim testi (64 test vardır).

| Gereksinim | Menü seçeneği |
|------------|---------------|
| Öğrenci kaydı (ad, no) | 1 |
| Ders tanımlama (ad, kredi, öğretim üyesi) | 2 |
| Öğrenciye ders ve not atama (vize, final) | 3 |
| Ortalama ve harf notu hesaplama | 4 |
| Sınıf ortalaması ve başarı sıralaması | 5, 6, 7 |

Şartnamenin ötesinde eklenen özellikler:

| Ek özellik | Menü seçeneği |
|------------|---------------|
| Dosyaya kaydetme, dosyadan yükleme, otomatik kaydet/yükle | 9, 10, açılış ve çıkış |
| Öğrenci ve ders silme | 12, 13 |
| Ders istatistikleri (en yüksek/en düşük not, başarı oranı) | 14 |
| Harf notu dağılımı (çubuk grafik) | 15 |
| CSV olarak dışa aktarma | 16 |
| Öğrenci arama (ad, soyad veya numara) | 17 |
| Öğrencinin tek bir dersteki kaydını silme | 18 |
| Dersin öğretim üyesini değiştirme | 19 |

## 3. Tasarım

### 3.1 UML Sınıf Diyagramı

![UML sınıf diyagramı](uml.png)

Diyagram `docs/uml.puml` dosyasındaki tanımlara göre çizilmiştir; README'de Mermaid sürümü de bulunur.

### 3.2 Sınıfların Sorumlulukları

Kod iki pakete ayrılmıştır: `model` veri sınıflarını, `service` iş mantığını ve dosya
işlemlerini içerir. `Main` yalnızca kullanıcıyla konuşur, hesap yapmaz.

| Sınıf | Paket | Sorumluluk |
|-------|-------|------------|
| `Raporlanabilir` (arayüz) | model | Tek satırlık özet üretebilen nesnelerin ortak sözleşmesi |
| `Kisi` (soyut) | model | Ad, soyad; `Ogrenci` ve `Ogretmen` için ortak taban |
| `Ogrenci` | model | Öğrenci numarası ve aldığı dersler |
| `Ogretmen` | model | Branş bilgisi |
| `Ders` | model | Kod, ad, kredi, öğretim üyesi |
| `Not` | model | Vize, final, ağırlıklı ortalama, harf notu |
| `HarfNotu` (enum) | model | Harf aralıkları ve 4'lük katsayılar |
| `DersIstatistigi` | model | Bir dersin sınıf istatistiklerini taşıyan değiştirilemez nesne |
| `NotDefteri` | service | Koleksiyonlarla öğrenci-ders-not ilişkisi, tüm hesaplar ve raporlar |
| `DosyaYoneticisi` | service | Metin dosyasına kaydetme ve geri yükleme |
| `CsvDisaAktarici` | service | Sıralama ve ders notlarını CSV dosyasına yazma |
| `KayitBulunamadiException` | service | Olmayan öğrenci, ders veya not arandığında fırlatılan istisna |
| `Main` | (kök) | Konsol menüsü; seçenekler `MenuSecenegi` kayıtlarından oluşan bir tablodan üretilir |

### 3.3 Uygulanan OOP İlkeleri

- **Kapsülleme:** Bütün alanlar `private` tanımlıdır. `Not` sınıfı vize ve finali yalnızca
  0–100 aralığında kabul eder; `Ogrenci.getDersler()` listenin değiştirilemez görünümünü
  döndürür, böylece ders listesi yalnızca `dersEkle` ve `dersCikar` ile değişebilir.
- **Kalıtım:** `Ogrenci` ve `Ogretmen`, `Kisi` soyut sınıfından türer; ad, soyad ve
  `tamAd()` tek yerde yazılmıştır.
- **Çok biçimlilik:** `Kisi.rol()` soyut metodu alt sınıflarda farklı değer döndürür.
  `Raporlanabilir.rapor()` metodu `Ogrenci`, `Ogretmen` ve `Ders` için farklı çalışır;
  menüdeki listeleme aynı çağrıyla hepsini yazdırır.
- **Soyutlama (soyut sınıf / arayüz):** `Kisi` doğrudan örneklenemez. `Raporlanabilir`
  arayüzü, birbirinden bağımsız sınıflara (`Kisi` ailesi ve `Ders`) ortak bir davranış kazandırır.
- **Koleksiyonlar:** `NotDefteri` öğrencileri ve dersleri ekleme sırasını koruyan
  `LinkedHashMap` içinde, notları iç içe `HashMap` içinde tutar. Sıralama için `ArrayList`
  ve `Comparator`, harf dağılımı için `EnumMap` kullanılır.
- **Dosya G/Ç:** `DosyaYoneticisi` verileri UTF-8 metin dosyasına yazar ve okur;
  `try-with-resources` ile dosya her durumda kapatılır. Alan içinde ayırıcı karakter
  geçmesi durumunda kaçış uygulanır. `CsvDisaAktarici` raporları Excel uyumlu CSV olarak üretir.
- **İstisna yönetimi:** Geçersiz girişler `IllegalArgumentException`, bulunamayan kayıtlar
  özel `KayitBulunamadiException` ile bildirilir; `Main` bunları yakalayıp kullanıcıya
  anlaşılır bir mesaj gösterir ve program kapanmaz.

## 4. Uygulama

### 4.1 Kullanılan Teknolojiler

| Araç | Kullanım amacı |
|------|----------------|
| Java 17 | Uygulama dili |
| Maven Wrapper (Maven 3.9.9) | Derleme ve test; ayrıca Maven kurulumu gerektirmez |
| JUnit 5 | Birim testleri |
| Git ve GitHub | Sürüm kontrolü, üye başına branch, Pull Request ile birleştirme |
| PlantUML ve Mermaid | UML sınıf diyagramı |

### 4.2 Önemli Kod Parçaları

**Ağırlıklı ortalama ve harf notu.** Ortalama vizenin %40'ı ile finalin %60'ının toplamıdır.
Harf notu, enum sabitlerinin büyükten küçüğe sıralı olmasından yararlanır: ortalamanın
sağladığı ilk alt sınır aranan harftir.

```java
public double ortalama() {
    return vize * VIZE_AGIRLIGI + finalNotu * FINAL_AGIRLIGI;
}

public static HarfNotu hesapla(double ortalama) {
    for (HarfNotu harf : values()) {
        if (ortalama >= harf.altSinir) {
            return harf;
        }
    }
    return FF;
}
```

**Başarı sıralaması.** Öğrenciler kredi ağırlıklı ortalamaya göre büyükten küçüğe,
eşitlik durumunda numaraya göre sıralanır.

```java
liste.sort(Comparator
        .comparingDouble((Ogrenci o) -> ogrenciOrtalamasi(o.getOgrenciNo())).reversed()
        .thenComparing(Ogrenci::getOgrenciNo));
```

**Harf dağılımı.** `EnumMap` önce bütün harfler için 0 ile doldurulur, sonra her not
için ilgili harfin sayacı bir artırılır; böylece hiç öğrencisi olmayan harfler de raporda görünür.

```java
dagilim.merge(not.harfNotu(), 1, Integer::sum);
```

**Menü tablosu.** Her menü seçeneği tuşu, başlığı ve çalıştıracağı işlemle birlikte tek
satırda tanımlanır. Menünün ekrana yazılması ve seçimin işlenmesi aynı tablodan yapılır;
yeni bir seçenek eklemek için tek satır yeterlidir.

```java
secenekEkle("14", "Ders istatistikleri", this::dersIstatistikleri);
secenekEkle("15", "Harf notu dağılımı", this::harfDagilimi);
```

### 4.3 Program Çıktıları

Aşağıdaki çıktılar programın kendisinden alınmıştır: örnek veriler yüklendikten (menü 11)
sonra ilgili menü seçenekleri çalıştırılmıştır. Programın çalışırken alınmış ekran görüntüleri
[`ekran-goruntuleri/`](ekran-goruntuleri/) klasöründedir.

![Ana menü](ekran-goruntuleri/01-ana-menu.png)

![Öğrenci raporu](ekran-goruntuleri/06-ogrenci-raporu.png)

![Harf notu dağılımı](ekran-goruntuleri/09-harf-dagilimi.png)

**Ana menü**

```text
=== Öğrenci Not Takip Sistemi ===

1) Öğrenci ekle
2) Öğretim üyesi ile ders ekle
3) Not ata (vize/final)
4) Öğrenci raporu
5) Ders sınıf ortalaması
6) Genel başarı sıralaması
7) Ders bazlı başarı sıralaması
8) Öğrenci ve ders listesi
9) Dosyaya kaydet
10) Dosyadan yükle
11) Örnek verileri yükle
12) Öğrenci sil
13) Ders sil
14) Ders istatistikleri
15) Harf notu dağılımı
16) CSV olarak dışa aktar
17) Öğrenci ara
18) Öğrencinin ders kaydını sil
19) Dersin öğretim üyesini değiştir
0) Çıkış (veriler otomatik kaydedilir)
```

**Öğrenci raporu** (menü 4, öğrenci no `2024002`)

```text
=== 2024002 - Zeynep Çelik (3 ders) ===
KYZ205   Nesne Tabanlı Programlama      Vize:  95.0  Final:  92.0  Ortalama:  93.20  Harf: AA
MAT101   Matematik I                    Vize:  88.0  Final:  91.0  Ortalama:  89.80  Harf: BA
KYZ101   Programlamaya Giriş            Vize:  80.0  Final:  85.0  Ortalama:  83.00  Harf: BB
Genel Ortalama: 89.12   GANO: 3.55
```

**Genel başarı sıralaması** (menü 6)

```text
Sıra  No         Ad Soyad                 Ortalama  GANO
1     2024002    Zeynep Çelik                89.12  3.55
2     2024001    Ali Demir                   79.00  2.64
3     2024003    Can Aydın                   54.34  0.50
```

**Ders istatistikleri** (menü 14, ders kodu `KYZ205`)

```text
=== KYZ205 Nesne Tabanlı Programlama (4 kredi) - Ayşe Yılmaz ===
Öğrenci sayısı : 3
Sınıf ortalaması: 77.40
En yüksek       : 93.20 (Zeynep Çelik)
En düşük        : 51.00 (Can Aydın)
Geçen / Kalan   : 2 / 1
Başarı oranı    : %66.7
```

**Harf notu dağılımı** (menü 15, ders kodu `KYZ205`)

```text
=== Harf Dağılımı: KYZ205 Nesne Tabanlı Programlama ===
AA    1   33.3%  *
BA    1   33.3%  *
BB    0    0.0%  
CB    0    0.0%  
CC    0    0.0%  
DC    0    0.0%  
DD    0    0.0%  
FD    1   33.3%  *
FF    0    0.0%  
Toplam not sayısı: 3
```

## 5. Test

Projede JUnit 5 ile yazılmış 64 birim testi vardır; tamamı Türkçe ve İngilizce yerel ayarda geçmektedir.

| Test sınıfı | Test sayısı | Ne test ediyor |
|-------------|-------------|----------------|
| `NotTest` | 5 | Ağırlıklı ortalama, harf notu, geçme durumu, 0–100 doğrulaması |
| `HarfNotuTest` | 3 | Harf sınırları, sınırın hemen altı, katsayılar |
| `OgrenciTest` | 5 | Boş alan doğrulaması, ders ekleme ve çıkarma, eşitlik |
| `DersTest` | 4 | Kredi doğrulaması, ders kodunun büyük harfe çevrilmesi, rapor metni |
| `NotDefteriTest` | 23 | Not atama, silme, arama, ders kaydı silme, öğretim üyesi değiştirme, sınıf ortalaması, istatistikler, harf dağılımı, sıralama |
| `DosyaYoneticisiTest` | 6 | Kaydet/yükle döngüsü, ayırıcı karakter kaçışı, eksik alan, bozuk dosya |
| `CsvDisaAktariciTest` | 5 | CSV başlık ve satırları, özel karakter kaçışı, boş defter |
| `MainTest` | 9 | Menünün uçtan uca denenmesi: hazır girdi verilir, ekran çıktısı kontrol edilir |
| `YerelAyarTest` | 4 | Türkçe yerel ayarda ders kodu dönüşümü, ondalık ayırıcı, eşitlik ve hashCode tutarlılığı |

Birim testlerine ek olarak program elle de denenmiştir; koşum kayıtları
`docs/test-sonuclari.md`, elle yapılan denemelerin çıktıları `docs/manuel-test.md` dosyasındadır.

Testler `mvnw.cmd test` komutuyla koşulur. 21.12.2026 tarihli koşumun özeti:

```text
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0 -- in com.kyz205.nottakip.MainTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0 -- in com.kyz205.nottakip.model.DersTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0 -- in com.kyz205.nottakip.model.HarfNotuTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0 -- in com.kyz205.nottakip.model.NotTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0 -- in com.kyz205.nottakip.model.OgrenciTest
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0 -- in com.kyz205.nottakip.service.CsvDisaAktariciTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0 -- in com.kyz205.nottakip.service.DosyaYoneticisiTest
[INFO] Tests run: 23, Failures: 0, Errors: 0, Skipped: 0 -- in com.kyz205.nottakip.service.NotDefteriTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0 -- in com.kyz205.nottakip.YerelAyarTest
[INFO] Tests run: 64, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

## 6. GitHub Süreci

- Branch yapısı: `main`, `kaan-gelistirme`, `hasan-test`, `ayse-dokumantasyon`
- `main` branch'ine doğrudan commit atılmaz; her değişiklik üyenin kendi branch'inden
  Pull Request ile birleştirilir.
- Çalışma haftalık commit'lerle yürütülmüştür. Hafta hafta yapılan işler ve ilgili PR'lar
  `docs/HAFTALIK_ILERLEME.md` dosyasında listelenir.
- 22.12.2026 itibarıyla `main` dalında 51 commit vardır; 17 Pull Request açılmış, 16'sı birleştirilmiştir.
- Commit'lerin haftalara ve üyelere dağılımı: https://github.com/SKXAN/kyz205-proje-grup-4/graphs/contributors

## 7. Görev Dağılımı

| Üye | Roller | Yaptığı işler |
|-----|--------|---------------|
| Kamer Kaan Şahin | GitHub, Tasarım | Repo ve branch düzeni, PR birleştirme, UML, sınıf tasarımı, uygulama kodu ve birim testleri, proje raporu ve sunum slaytları |
| Hasan Enes Yıldırım | Test/Kalite | Birim testlerinin koşulması ve kaydı, programın elle test edilmesi |
| Ayşe Eroğlu | Dokümantasyon | README'ye programın ekran görüntülerinin eklenmesi |

## 8. Karşılaşılan Zorluklar ve Çözümler

Proje boyunca karşılaşılan başlıca zorluklar ve bulunan çözümler aşağıdadır.

- **Windows konsolunda Türkçe karakterler bozuk görünüyordu.** `calistir.cmd` içinde kod
  sayfası UTF-8 yapıldı (`chcp 65001`) ve Java'ya çıktı kodlaması parametreyle verildi.
- **Ad veya ders adında `;` geçince veri dosyası bozuluyordu.** Ayırıcı karakter için
  kaçış mekanizması eklendi ve alan sayısı doğrulaması yapıldı.
- **Program Türkçe ayarlı bilgisayarda farklı davranıyordu.** Test koşumunda bir testin yalnızca
  Türkçe yerel ayarda kaldığı görüldü: ondalık ayırıcı virgül çıkıyor, `fiz101` ders kodu da
  noktalı İ ile `FİZ101` oluyordu. Biçimlendirme ve büyük/küçük harf dönüşümleri
  `Locale.ROOT` ile sabitlendi, Türkçe yerel ayarı açıkça deneyen testler eklendi.
- **CSV dosyası Excel'de tek sütunda ve bozuk harflerle açılıyordu.** Ayırıcı `;`, ondalık
  ayırıcı `,` yapıldı ve dosyanın başına UTF-8 BOM eklendi.

## 9. Sonuç ve Gelecek Çalışmalar

Şartnamedeki bütün gereksinimler karşılanmış, üzerine silme, istatistik, harf dağılımı,
otomatik kaydetme ve CSV dışa aktarma eklenmiştir. İleride eklenebilecekler:

- Grafik arayüz (JavaFX veya Swing)
- Verilerin veritabanında tutulması
- Bütünleme sınavı ve devamsızlık takibi
- Dönem bazlı not dökümü (transkript)
