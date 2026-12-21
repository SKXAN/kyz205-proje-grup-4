# Sunum Senaryosu

Dönem sonu sunumu için konuşma planı, programın gösterim adımları ve olası sorular.
Süre yaklaşık 8,5 dakika sunum + 5 dakika soru olarak planlanmıştır. Program sunum sırasında
açılmaz; 7. slayttaki ekran görüntüleri üzerinden anlatılır. Programı görmek isteyen olursa
3. bölümdeki adımlar izlenir.

## 1. Akış ve süre

| # | Bölüm | Süre | Anlatan | Slayt |
|---|-------|------|---------|-------|
| 1 | Açılış: proje adı, ekip ve roller | 0:30 | Ayşe | 1, 2 |
| 2 | Problem ve amaç, şartnamedeki gereksinimler | 1:00 | Ayşe | 3, 4 |
| 3 | Tasarım: UML diyagramı ve paket yapısı | 1:30 | Kamer | 5 |
| 4 | Nesne tabanlı programlama ilkeleri, projeden örneklerle | 1:30 | Kamer | 6 |
| 5 | Program çalışırken: ekran görüntüleriyle anlatım | 1:30 | Kamer | 7 |
| 6 | Testler: birim testleri ve elle yapılan testler | 1:00 | Hasan | 8 |
| 7 | GitHub süreci: branch, commit, PR | 1:00 | Kamer | 9 |
| 8 | Sonuç ve gelecek çalışmalar | 0:30 | Ayşe | 10 |

## 2. Slayt içerikleri

Slaytlar `docs/sunum.pptx` dosyasındadır. Her slaytın konuşmacı notunda kimin anlatacağı
ve söylenecekler yazılıdır; PowerPoint'te Sunucu Görünümü ile sunum sırasında görülebilir.

1. **Başlık:** Öğrenci Not Takip Sistemi, KYZ205, Grup 4, üye adları.
2. **Ekip ve roller:** Üyeler, rolleri, sorumlulukları ve branch adları.
3. **Problem ve amaç:** Notların elle takibi hataya açık; sağda notun girilmesinden
   rapora kadar dört adım, örnek değerlerle (80 ve 90 → 86.0 → BA).
4. **Gereksinimler:** Şartnamedeki 5 minimum özellik ve karşılık gelen menü seçenekleri;
   yanında 8 ek özellik.
5. **UML sınıf diyagramı:** Sadeleştirilmiş gösterim. Vurgulanacaklar: `Kisi` kalıtımı,
   `Raporlanabilir` arayüzü, `NotDefteri` merkezde, dosya sınıfları ayrı. Her kutunun altında
   kısa açıklama var; anlatım slayttaki 1 (model), 2 (service), 3 (Main) sırasıyla yapılır.
6. **Nesne tabanlı programlama ilkeleri:** Kapsülleme, kalıtım, çok biçimlilik, soyutlama; her biri için projeden bir örnek (slaytta kod yok).
7. **Program çalışırken:** Programın üç gerçek ekran görüntüsü: hatalı notun reddedilmesi,
   öğrenci raporu ve başarı sıralaması. Program açılmaz, görüntüler sırayla anlatılır.
8. **Testler:** 64 birim testi, test sınıfı başına test sayısı, testlerin koşulduğu iki yerel ayar.
9. **GitHub süreci:** Branch yapısı ve Pull Request akışı. İstenirse GitHub'da
   Pull requests ve Insights → Contributors sayfaları gösterilir.
10. **Sonuç:** Neler yapıldı, ileride ne eklenebilir; sorular.

## 3. Programın gösterimi (istenirse)

Sunumda program açılmaz. Programı çalışırken görmek isteyen olursa aşağıdaki adımlar izlenir.

Hazırlık (sunumdan önce):

- Proje klasöründe `notdefteri.txt` varsa silin; program boş başlasın.
- `calistir.cmd` dosyasını bir kez çalıştırıp derlendiğinden emin olun, sonra kapatın.
- Konsol yazı boyutunu büyütün (başlık çubuğu → Özellikler → Yazı Tipi → 20).

Gösterim:

| Adım | Yazılacak | Söylenecek |
|------|-----------|------------|
| 1 | `calistir.cmd` | Program menüyle açılıyor. Seçenekler bir tablodan üretiliyor. |
| 2 | `11` | Hız için örnek veri yüklüyoruz: 3 ders, 3 öğrenci, 7 not. |
| 3 | `1` → `2024010`, kendi adınız, soyadınız | Yeni öğrenci ekliyoruz. |
| 4 | `3` → `2024010`, `KYZ205`, `150`, `90` | Geçersiz not: 0–100 dışı değer reddediliyor, program kapanmıyor. |
| 5 | `3` → `2024010`, `KYZ205`, `80`, `90` | Geçerli not: ortalama 86, harf notu BA anında hesaplanıyor. |
| 6 | `4` → `2024010` | Öğrenci raporu: dersler, ortalama ve GANO. |
| 7 | `6` | Genel başarı sıralaması, kredi ağırlıklı ortalamaya göre. |
| 7b | `17` → `celik` | Arama: Türkçe harf yazmadan da "Çelik" bulunuyor. |
| 8 | `14` → `KYZ205` | Ders istatistikleri: en yüksek, en düşük, başarı oranı. |
| 9 | `15` → `KYZ205` | Harf notu dağılımı, çubuk grafik. |
| 10 | `16` → `KYZ205` → Enter | CSV dosyası üretiliyor; Excel'de açıp gösterin. |
| 11 | `0` | Çıkışta veriler otomatik kaydediliyor. |
| 12 | `calistir.cmd`, sonra `8` | Yeniden açınca kayıtlar geri geliyor. |

Zaman daralırsa 8, 9 ve 12. adımlar atlanabilir.

Yedek plan: Program sunum bilgisayarında açılmazsa `docs/ekran-goruntuleri/`
klasöründeki görüntüler ve `docs/manuel-test.md` çıktıları gösterilir.

## 4. Olası sorular ve cevaplar

**Kalıtımı nerede kullandınız?**
`Ogrenci` ve `Ogretmen` sınıfları `Kisi` soyut sınıfından türüyor. Ad, soyad ve `tamAd()`
tek yerde yazılı; alt sınıflar yalnızca kendilerine özgü alanı (numara, branş) ekliyor.

**Neden `Kisi` soyut sınıf, `Raporlanabilir` ise arayüz?**
`Kisi` ortak veri (ad, soyad) ve ortak davranış taşıdığı için soyut sınıf. `Raporlanabilir`
ise veri taşımıyor, yalnızca "özetini verebilir" sözleşmesi. `Ders` bir kişi değil ama
raporlanabilir; arayüz olmasaydı bu ilişkiyi kuramazdık.

**Çok biçimlilik örneği gösterir misiniz?**
Menüdeki 8. seçenek dersleri ve öğrencileri aynı `rapor()` çağrısıyla yazdırıyor; hangi
sınıfın metodu çalışacağı nesnenin türüne göre belirleniyor. `Kisi.rol()` da öğrenci için
"Öğrenci", öğretim üyesi için "Öğretim Üyesi" döndürüyor.

**Kapsüllemeyi nasıl sağladınız?**
Bütün alanlar `private`. `Not` sınıfına 0–100 dışında değer verilemiyor, kontrol setter
içinde. `Ogrenci.getDersler()` listenin değiştirilemez görünümünü döndürüyor.

**Neden `HashMap` kullandınız, `ArrayList` yetmez miydi?**
Öğrenciyi numarasıyla, dersi koduyla arıyoruz. `HashMap` ile bu arama listenin tamamını
dolaşmadan yapılıyor. Sıralama gibi sıranın önemli olduğu yerlerde `ArrayList` kullanıyoruz.

**Notlar nerede tutuluyor?**
`NotDefteri` içinde iç içe iki `Map`: öğrenci numarası → (ders kodu → `Not`). Böylece bir
öğrencinin bir dersteki notuna iki adımda ulaşılıyor.

**Program kapanınca veriler kayboluyor mu?**
Hayır. Çıkışta `DosyaYoneticisi` verileri `notdefteri.txt` dosyasına yazıyor, açılışta
geri yüklüyor. Dosya düz metin, her satır bir kayıt.

**Kullanıcı hatalı giriş yaparsa ne oluyor?**
Model sınıfları `IllegalArgumentException`, arama işlemleri `KayitBulunamadiException`
fırlatıyor. `Main` bunları yakalayıp mesaj gösteriyor, program çalışmaya devam ediyor.

**Testleri nasıl yazdınız?**
JUnit 5 ile 64 test. Hesaplar (ortalama, harf notu, sıralama), dosya kaydet/yükle döngüsü
ve menünün kendisi test ediliyor. Menü testinde klavye yerine hazır girdi veriliyor,
ekrana yazılanlar kontrol ediliyor. Ayrıca testler Türkçe yerel ayarda da koşuluyor.

**Ortalama nasıl hesaplanıyor?**
Ders ortalaması vizenin %40'ı ile finalin %60'ı. Genel ortalama derslerin kredi ağırlıklı
ortalaması. GANO, harf notlarının 4'lük katsayılarının kredi ağırlıklı ortalaması.

**Projeyi nasıl paylaştınız?**
Her üyenin kendi branch'i var. `main`'e doğrudan yazılmıyor, her değişiklik Pull Request
ile giriyor. Hafta hafta yapılanlar `docs/HAFTALIK_ILERLEME.md` dosyasında.

## 5. Sunum öncesi kontrol listesi

- [ ] `mvnw.cmd test` çalıştırıldı, bütün testler geçiyor
- [ ] `docs/sunum.pptx` sunum bilgisayarında açıldı; yazılar ve diyagram düzgün görünüyor
- [ ] Yedek olarak slaytların PDF kopyası ve program ekran görüntüleri hazır
- [ ] Program, istenirse gösterilebilmesi için bir kez baştan sona denendi
- [ ] Sunum bilgisayarında Java kurulu ve `calistir.cmd` açılıyor
- [ ] Herkes kendi bölümünü ve olası soruları okudu
