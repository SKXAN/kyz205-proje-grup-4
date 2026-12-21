# Öğrenci Not Takip Sistemi

KYZ205 Nesne Tabanlı Programlama dersi grup projesi.
Öğrencilerin ders notlarını kaydeden, ağırlıklı ortalama ve harf notu hesaplayan,
sınıf ortalaması ile başarı sıralaması raporlayan ve verileri dosyaya kaydeden
konsol tabanlı bir Java uygulaması.

## Ekip

| Üye | Roller |
|-----|--------|
| Kamer Kaan Şahin | GitHub Sorumlusu, Tasarım Sorumlusu |
| Hasan Enes Yıldırım | Test/Kalite Sorumlusu |
| Ayşe Eroğlu | Dokümantasyon Sorumlusu |

## Özellikler

- Öğrenci kaydı (numara, ad, soyad)
- Ders tanımlama (kod, ad, kredi, öğretim üyesi)
- Öğrenciye ders ve not atama (vize %40, final %60)
- Ortalama, harf notu (AA–FF) ve geçme durumu hesaplama
- Kredi ağırlıklı genel ortalama ve GANO (4'lük sistem)
- Ders bazlı sınıf ortalaması
- Ders istatistikleri: öğrenci sayısı, en yüksek ve en düşük not, geçen/kalan sayısı, başarı oranı
- Harf notu dağılımı (ders bazlı veya tüm dersler), konsolda çubuk grafik olarak
- Genel ve ders bazlı başarı sıralaması
- Öğrenci ve ders silme (bağlı notlar da temizlenir, onay sorulur)
- Öğrencinin tek bir dersteki kaydını ve notunu silme
- Dersin öğretim üyesini değiştirme
- Verileri metin dosyasına kaydetme ve geri yükleme
- Genel sıralamayı ve ders not listesini Excel uyumlu CSV dosyasına aktarma
- Öğrenci arama: ad, soyad veya numaranın bir parçasıyla; büyük/küçük harf ve Türkçe harf duyarsız
- Açılışta `notdefteri.txt` varsa otomatik yükleme, çıkışta otomatik kaydetme
- Hatalı girişlerde (0–100 dışı not, mükerrer kayıt, olmayan öğrenci) anlamlı hata mesajları

## Kullanılan OOP İlkeleri

| İlke | Nerede |
|------|--------|
| **Soyut sınıf ve kalıtım** | `Kisi` (abstract) → `Ogrenci`, `Ogretmen` |
| **Arayüz** | `Raporlanabilir` → `Kisi`, `Ders` tarafından uygulanır; menü işlemleri `Islem` fonksiyonel arayüzü ile tanımlanır |
| **Çok biçimlilik** | `Kisi.rol()` ve `Raporlanabilir.rapor()` her alt sınıfta farklı davranır |
| **Kapsülleme** | Tüm alanlar `private`, erişim getter/setter ile; `Not` sınıfı 0–100 doğrulaması yapar |
| **Koleksiyonlar** | `NotDefteri` içinde `HashMap`, `LinkedHashMap`, `ArrayList` |
| **Enum** | `HarfNotu` harf notlarını ve katsayıları tutar |
| **Dosya G/Ç** | `DosyaYoneticisi` ile `java.nio.file` üzerinden kaydet/yükle, `CsvDisaAktarici` ile CSV raporu |
| **Özel istisna** | `KayitBulunamadiException` |

## UML Sınıf Diyagramı

```mermaid
classDiagram
    class Raporlanabilir {
        <<interface>>
        +rapor() String
    }

    class Kisi {
        <<abstract>>
        -ad: String
        -soyad: String
        +getAd() String
        +getSoyad() String
        +tamAd() String
        +rol()* String
    }

    class Ogrenci {
        -ogrenciNo: String
        -dersler: List~Ders~
        +getOgrenciNo() String
        +getDersler() List~Ders~
        +dersEkle(Ders) void
        +dersAliyorMu(Ders) boolean
        +rol() String
        +rapor() String
    }

    class Ogretmen {
        -brans: String
        +getBrans() String
        +rol() String
        +rapor() String
    }

    class Ders {
        -kod: String
        -ad: String
        -kredi: int
        -ogretimUyesi: Ogretmen
        +getKod() String
        +getKredi() int
        +setOgretimUyesi(Ogretmen) void
        +rapor() String
    }

    class Not {
        -vize: double
        -finalNotu: double
        +ortalama() double
        +harfNotu() HarfNotu
        +gectiMi() boolean
    }

    class HarfNotu {
        <<enumeration>>
        AA, BA, BB, CB, CC, DC, DD, FD, FF
        -altSinir: int
        -katsayi: double
        +hesapla(double)$ HarfNotu
        +geciyorMu() boolean
    }

    class DersIstatistigi {
        -ders: Ders
        -ogrenciSayisi: int
        -ortalama: double
        -enYuksekOgrenci: Ogrenci
        -enYuksekNot: Not
        -enDusukOgrenci: Ogrenci
        -enDusukNot: Not
        -gecenSayisi: int
        +getKalanSayisi() int
        +getBasariOrani() double
        +bosMu() boolean
    }

    class NotDefteri {
        -ogrenciler: Map~String,Ogrenci~
        -dersler: Map~String,Ders~
        -notlar: Map~String,Map~
        +ogrenciEkle(Ogrenci) void
        +ogrenciSil(String) Ogrenci
        +dersEkle(Ders) void
        +dersSil(String) Ders
        +ogrenciAra(String) List~Ogrenci~
        +dersKaydiSil(String,String) Not
        +ogretimUyesiAta(String,Ogretmen) Ogretmen
        +notAta(String,String,double,double) Not
        +notGetir(String,String) Not
        +ogrenciOrtalamasi(String) double
        +ogrenciGano(String) double
        +dersOrtalamasi(String) double
        +dersIstatistigi(String) DersIstatistigi
        +dersRaporu(String) String
        +harfDagilimi(String) Map~HarfNotu,Integer~
        +harfDagilimiRaporu(String) String
        +basariSiralamasi() List~Ogrenci~
        +basariSiralamasi(String) List~Ogrenci~
        +ogrenciRaporu(String) String
    }

    class DosyaYoneticisi {
        +kaydet(NotDefteri, Path) void
        +yukle(Path) NotDefteri
    }

    class CsvDisaAktarici {
        +siralamaAktar(NotDefteri, Path) void
        +dersNotlariAktar(NotDefteri, String, Path) void
    }

    class KayitBulunamadiException {
        +KayitBulunamadiException(String)
    }

    class Main {
        -menu: Map~String,MenuSecenegi~
        +main(String[])$ void
        ~calistir() void
    }

    class MenuSecenegi {
        <<record>>
        +tus: String
        +baslik: String
        +islem: Islem
    }

    class Islem {
        <<interface>>
        +calistir() void
    }

    Raporlanabilir <|.. Kisi
    Raporlanabilir <|.. Ders
    Kisi <|-- Ogrenci
    Kisi <|-- Ogretmen
    RuntimeException <|-- KayitBulunamadiException

    Ogrenci "1" o-- "*" Ders : alır
    Ders "*" --> "0..1" Ogretmen : verir
    Not --> HarfNotu : hesaplar
    NotDefteri "1" *-- "*" Ogrenci
    NotDefteri "1" *-- "*" Ders
    NotDefteri "1" *-- "*" Not
    NotDefteri ..> DersIstatistigi : üretir
    DersIstatistigi --> Ders
    NotDefteri ..> KayitBulunamadiException : fırlatır
    DosyaYoneticisi ..> NotDefteri : kaydeder / yükler
    CsvDisaAktarici ..> NotDefteri : okur
    Main --> NotDefteri
    Main --> DosyaYoneticisi
    Main --> CsvDisaAktarici
    Main "1" *-- "*" MenuSecenegi
    MenuSecenegi --> Islem
```

PlantUML kaynağı: [docs/uml.puml](docs/uml.puml) · Görsel: [docs/uml.png](docs/uml.png)

## Proje Yapısı

```
kyz205-proje-grup-4/
├── pom.xml                       Maven yapılandırması (JUnit 5)
├── mvnw, mvnw.cmd, .mvn/         Maven Wrapper (Maven kurulumu gerektirmez)
├── calistir.cmd                  Maven olmadan derle + çalıştır (Windows)
├── ornek-veri.txt                Örnek veri dosyası (menü 10 ile yüklenir)
├── README.md
├── docs/
│   ├── uml.puml                  UML sınıf diyagramı (PlantUML)
│   ├── uml.png                   UML sınıf diyagramı (görsel)
│   ├── GOREV_DAGILIMI.md         Roller ve haftalık plan
│   ├── GITHUB_ADIMLARI.md        Branch / commit / PR rehberi
│   ├── HAFTALIK_ILERLEME.md      Hafta hafta yapılan işler
│   ├── RAPOR_TASLAGI.md          Proje raporu
│   ├── ekran-goruntuleri/        Programın çalışırken alınmış ekran görüntüleri
│   ├── SUNUM_SENARYOSU.md        Sunum akışı, program gösterim adımları, olası sorular
│   ├── sunum.pptx                Dönem sonu sunumu slaytları
│   ├── test-sonuclari.md         Birim testi koşum kayıtları
│   └── manuel-test.md            Elle yapılan test çıktıları
└── src/
    ├── main/java/com/kyz205/nottakip/
    │   ├── Main.java                         Konsol menüsü
    │   ├── model/
    │   │   ├── Raporlanabilir.java           Arayüz
    │   │   ├── Kisi.java                     Soyut sınıf
    │   │   ├── Ogrenci.java
    │   │   ├── Ogretmen.java
    │   │   ├── Ders.java
    │   │   ├── Not.java
    │   │   ├── HarfNotu.java                 Enum
    │   │   └── DersIstatistigi.java          Ders istatistikleri değer nesnesi
    │   └── service/
    │       ├── NotDefteri.java               Koleksiyon yönetimi ve hesaplar
    │       ├── DosyaYoneticisi.java          Dosya G/Ç (kaydet / yükle)
    │       ├── CsvDisaAktarici.java          CSV raporu üretimi
    │       └── KayitBulunamadiException.java
    └── test/java/com/kyz205/nottakip/
        ├── MainTest.java                     Menünün uçtan uca testleri
        ├── YerelAyarTest.java                Türkçe yerel ayar testleri
        ├── model/NotTest.java
        ├── model/HarfNotuTest.java
        ├── model/OgrenciTest.java
        ├── model/DersTest.java
        ├── service/NotDefteriTest.java
        ├── service/DosyaYoneticisiTest.java
        └── service/CsvDisaAktariciTest.java
```

## Kurulum ve Çalıştırma

### Gereksinimler

- Java 17 veya üzeri (JDK). Maven kurmak **gerekmez**: projedeki Maven Wrapper
  (`mvnw.cmd` / `mvnw`) ilk çalıştırmada Maven 3.9.9'u otomatik indirir.

### Maven Wrapper ile

Windows'ta `mvnw.cmd`, Linux/macOS'ta `./mvnw` kullanın:

```bash
mvnw.cmd clean test     # testleri çalıştır
mvnw.cmd exec:java      # uygulamayı başlat
mvnw.cmd package        # çalıştırılabilir JAR üret -> target/ogrenci-not-takip-1.0.0.jar
java -jar target/ogrenci-not-takip-1.0.0.jar
```

### Maven olmadan (Windows)

```bash
calistir.cmd
```

Bu script `javac` ile derler ve `java` ile çalıştırır. Türkçe karakterlerin
doğru görünmesi için konsol kod sayfasını UTF-8 yapar.

### Örnek veri

`ornek-veri.txt` dosyası 3 ders, 3 öğrenci ve 7 not içerir. Menüden **10** seçip
dosya yolu olarak `ornek-veri.txt` yazarak yükleyebilirsiniz.

## Kullanım Kılavuzu

Program açıldığında numaralı bir menü görünür:

```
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
Seçiminiz:
```

Hızlı deneme için **11** ile örnek verileri yükleyin, sonra **6** ile sıralamayı görün.

Program açılırken çalışma klasöründe `notdefteri.txt` varsa onu otomatik yükler;
**0** ile çıkarken mevcut verileri aynı dosyaya otomatik kaydeder. Böylece
girilen kayıtlar bir sonraki açılışta hazır gelir.

### Ekran görüntüleri

Program açıldığında gelen ana menü:

![Ana menü](docs/ekran-goruntuleri/01-ana-menu.png)

Öğrenci raporu (menü 4):

![Öğrenci raporu](docs/ekran-goruntuleri/06-ogrenci-raporu.png)

Genel başarı sıralaması (menü 6):

![Genel başarı sıralaması](docs/ekran-goruntuleri/07-genel-siralama.png)

Harf notu dağılımı (menü 15):

![Harf notu dağılımı](docs/ekran-goruntuleri/09-harf-dagilimi.png)

### Örnek akış

1. `2` → Ders ekle: `KYZ205`, `Nesne Tabanlı Programlama`, kredi `4`, öğretim üyesi `Ayşe Yılmaz`, branş `Bilgisayar`
2. `1` → Öğrenci ekle: `2024001`, `Ali`, `Demir`
3. `3` → Not ata: öğrenci `2024001`, ders `KYZ205`, vize `85`, final `90`
4. `4` → Öğrenci raporu: `2024001`

```
=== 2024001 - Ali Demir (1 ders) ===
KYZ205   Nesne Tabanlı Programlama      Vize:  85.0  Final:  90.0  Ortalama:  88.00  Harf: BA
Genel Ortalama: 88.00   GANO: 3.50
```

5. `14` → Ders istatistikleri: `KYZ205`

```
=== KYZ205 Nesne Tabanlı Programlama (4 kredi) - Ayşe Yılmaz ===
Öğrenci sayısı : 3
Sınıf ortalaması: 77.40
En yüksek       : 93.20 (Zeynep Çelik)
En düşük        : 51.00 (Can Aydın)
Geçen / Kalan   : 2 / 1
Başarı oranı    : %66.7
```

6. `15` → Harf notu dağılımı: `KYZ205`

```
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

7. `16` → CSV olarak dışa aktar: ders kodu boş bırakılırsa genel sıralama `siralama.csv`
   dosyasına, ders kodu girilirse o dersin not listesi `KYZ205-notlar.csv` dosyasına yazılır

```
Sıra;Öğrenci No;Ad Soyad;Vize;Final;Ortalama;Harf;Durum
1;2024002;Zeynep Çelik;95,00;92,00;93,20;AA;Geçti
2;2024001;Ali Demir;85,00;90,00;88,00;BA;Geçti
3;2024003;Can Aydın;45,00;55,00;51,00;FD;Kaldı
```

8. `9` → Dosyaya kaydet (varsayılan `notdefteri.txt`)

### Not hesaplama kuralları

| Kural | Değer |
|-------|-------|
| Ortalama | vize × 0.40 + final × 0.60 |
| Harf notu | AA ≥ 90, BA ≥ 85, BB ≥ 80, CB ≥ 75, CC ≥ 70, DC ≥ 65, DD ≥ 60, FD ≥ 50, FF < 50 |
| Geçme | DD ve üzeri |
| Genel ortalama | Derslerin kredi ağırlıklı ortalaması |
| GANO | Harf katsayılarının kredi ağırlıklı ortalaması (AA = 4.0 ... FF = 0.0) |

### Veri dosyası biçimi

Her satır bir kayıt, alanlar `;` ile ayrılır. `#` ile başlayan satırlar yorumdur.

```
DERS;KYZ205;Nesne Tabanlı Programlama;4;Ayşe;Yılmaz;Bilgisayar Mühendisliği
OGRENCI;2024001;Ali;Demir
NOT;2024001;KYZ205;85.0;90.0
```

Bir alanın içinde `;` veya `\` geçiyorsa önüne `\` konarak yazılır (örneğin soyadı
`Demir;Kaya` olan öğrenci dosyada `Demir\;Kaya` olarak durur) ve okurken geri çözülür.
Alan sayısı eksik ya da fazla olan satırlar, satır numarasını belirten bir hata ile reddedilir.

### CSV dosyası biçimi

Menüdeki **16** seçeneği ile üretilen CSV dosyaları Türkçe ayarlı Excel ile doğrudan
açılabilir: alan ayırıcı `;`, ondalık ayırıcı `,` kullanılır ve Türkçe karakterlerin
doğru görünmesi için dosya UTF-8 BOM ile başlar. Ayırıcı ya da çift tırnak içeren
alanlar çift tırnak içine alınır.

## Testler

JUnit 5 ile yazılmış 64 birim testi bulunur:

| Test sınıfı | Kapsam |
|-------------|--------|
| `NotTest` | Ağırlıklı ortalama, harf notu, geçme durumu, 0–100 doğrulaması |
| `HarfNotuTest` | Harf sınırları ve katsayılar |
| `OgrenciTest` | Boş alan doğrulaması, ders ekleme/çıkarma, eşitlik |
| `DersTest` | Kredi doğrulaması, kod normalizasyonu, öğretim üyesi raporu |
| `NotDefteriTest` | Not atama, mükerrer kayıt, silme, arama, ders kaydı silme, öğretim üyesi değiştirme, sınıf ortalaması, ders istatistikleri, harf dağılımı, kredi ağırlıklı ortalama, sıralama |
| `DosyaYoneticisiTest` | Kaydet/yükle döngüsü, ayırıcı karakter kaçışı, eksik alan ve hatalı dosya |
| `CsvDisaAktariciTest` | Sıralama ve ders notu CSV çıktısı, özel karakter kaçışı, boş defter |
| `MainTest` | Menünün uçtan uca denenmesi: sıralama, arama, ders kaydı silme, öğretim üyesi değiştirme, geçersiz seçim, hata mesajı, oturumlar arası kayıt, girdi sonu |
| `YerelAyarTest` | Türkçe yerel ayarda ders kodu dönüşümü (i/İ), ondalık ayırıcı ve eşitlik tutarlılığı |

```bash
mvnw.cmd test
```

Program bilgisayarın dil ve bölge ayarından bağımsız çalışır: ders kodları her zaman
aynı biçimde büyük harfe çevrilir (`fiz101` → `FIZ101`) ve raporlarda ondalık ayırıcı
olarak nokta kullanılır. Testler Türkçe ve İngilizce yerel ayarların ikisinde de geçer.

## Şartname Karşılığı

| Gereksinim | Durum |
|------------|-------|
| En az 3 sınıf | 11 sınıf + 1 arayüz + 1 enum |
| En az 1 kalıtım veya arayüz | `Kisi` kalıtımı ve `Raporlanabilir` arayüzü |
| Koleksiyon veya dosya G/Ç | Her ikisi: `HashMap`/`ArrayList`/`EnumMap` ve `DosyaYoneticisi`, `CsvDisaAktarici` |
| UML sınıf diyagramı | Yukarıda (Mermaid), `docs/uml.puml` ve `docs/uml.png` |
| Proje raporu | `docs/RAPOR_TASLAGI.md` |
| En az 3 birim testi | 64 test |
| README.md | Bu dosya |
| GitHub reposu | `kyz205-proje-grup-4` |
