# Haftalık İlerleme

Projede hafta hafta yapılan işlerin kaydı. İlk yükleme dışındaki her değişiklik `main`
branch'ine Pull Request ile girmiştir. Tarihler commit tarihidir.

| Hafta | Tarih | Üye | Yapılan iş | PR |
|-------|-------|-----|------------|----|
| 1 | 09.10.2026 | Kamer | Proje iskeleti: model ve servis sınıfları, konsol menüsü, 20 birim testi, Maven Wrapper, README ve UML | ilk yükleme |
| 1 | 09.10.2026 | Kamer | Ekip tablosu ve branch adları belgelere işlendi | #1 |
| 2 | 12.10.2026 | Kamer | Görev dağılımı 3 kişilik gruba ve rollere göre yeniden yazıldı | #1 |
| 2 | 18.10.2026 | Kamer | Öğrenci ve ders silme, açılışta otomatik yükleme ve çıkışta otomatik kaydetme, `OgrenciTest` ve `DersTest` (32 test) | #2 |
| 3 | 21.10.2026 | Hasan | Birim testleri koşuldu, sonuçlar `docs/test-sonuclari.md` dosyasına kaydedildi | #3 |
| 4 | 27.10.2026 | Kamer | Ders istatistikleri raporu: en yüksek ve en düşük not, geçen/kalan sayısı, başarı oranı (34 test) | #4 |
| 5 | 03.11.2026 | Kamer | Harf notu dağılımı: ders bazlı ve genel çubuk grafik (37 test) | #5 |
| 5 | 04.11.2026 | Hasan | Program elle test edildi, çıktılar `docs/manuel-test.md` dosyasına kaydedildi | #6 |
| 6 | 15.11.2026 | Kamer | CSV dışa aktarma: genel sıralama ve ders not listesi Excel uyumlu dosyaya yazılıyor (42 test) | #7 |
| 6 | 15.11.2026 | Kamer | Veri dosyasında ayırıcı karakter kaçışı ve alan sayısı doğrulaması (45 test); README ve rapor güncellendi | #7 |
| 7 | 17.11.2026 | Hasan | Hatalı giriş ve yeni özellikler (14, 15, 16) elle test edildi, çıktılar kaydedildi | #8 |
| 8 | 23.11.2026 | Kamer | Menü yapısı tabloya dönüştürüldü, girdi/çıktı akışları dışarıdan verilebilir oldu, menü için 6 uçtan uca test (51 test); sunum senaryosu yazıldı | #9 |
| 8 | 28.11.2026 | Hasan | Menü düzenlemesi sonrası testler koşuldu; Türkçe yerel ayarda yüzde biçimlendirmesinin farklı çıktığı fark edildi (PR #10 geri çekildi, düzeltme 10. haftada yapıldı) | #10 |
| 10 | 07.12.2026 | Kamer | Yerel ayar düzeltmesi: biçimlendirme ve harf dönüşümleri `Locale.ROOT` ile sabitlendi, `fiz101` → `FİZ101` hatası giderildi, Türkçe yerel ayar testleri eklendi (55 test) | #11 |
| 10 | 08.12.2026 | Kamer | Öğrenci arama: ad, soyad veya numaraya göre, Türkçe harf duyarsız (59 test). *19–25 Ekim haftasının telafisi* | #12 |
| 10 | 08.12.2026 | Kamer | Öğrencinin tek bir dersteki kaydını ve notunu silme (62 test). *16–22 Kasım haftasının telafisi* | #12 |
| 10 | 08.12.2026 | Kamer | Dersin öğretim üyesini değiştirme (64 test); belgeler güncellendi. *30 Kasım–6 Aralık haftasının telafisi* | #12 |
| 11 | 14.12.2026 | Kamer | Dönem sonu sunumunun slaytları hazırlandı (`docs/sunum.pptx`: 10 slayt, her slaytta konuşmacı notu); sunum senaryosu slaytlara göre güncellendi | #13 |
| 11 | 20.12.2026 | Kamer | Sunum slaytları sadeleştirildi: tasarım slaytına kısa açıklamalar ve anlatım sırası eklendi, ilkeler slaytı kod yerine projeden örneklerle yazıldı; sunum senaryosu güncellendi | #14 |
| 12 | 21.12.2026 | Kamer | Programın çalışırken alınmış ekran görüntüleri (`docs/ekran-goruntuleri/`) ve UML sınıf diyagramı görseli (`docs/uml.png`) eklendi; rapor taslağına görseller yerleştirildi, README güncellendi; teslim edilecek proje raporu (Word) hazırlandı | #15 |
| 12 | 21.12.2026 | Kamer | Sunumun 7. slaytı canlı gösterim yerine programın ekran görüntüleriyle anlatılacak şekilde yeniden düzenlendi; sunum senaryosu buna göre güncellendi | #16 |
| 12 | 22.12.2026 | Ayşe | README'ye programın ekran görüntüleri eklendi | #17 |
| 12 | 22.12.2026 | Kamer | Rapor taslağının 1, 2, 7 ve 8. bölümleri tamamlandı | #18 |
| 12 | 22.12.2026 | Kamer | Teslim öncesi son kontrol: 64 birim testi yeniden koşuldu ve sonuç `docs/test-sonuclari.md` dosyasına işlendi; rapor taslağındaki sayılar güncellendi | #19 |

**Telafi notu:** 19–25 Ekim, 16–22 Kasım ve 30 Kasım–6 Aralık haftalarında Kamer'in commit'i
bulunmamaktadır (ilk iki haftada Hasan'ın commit'i vardır). Bu haftalar için planlanan
geliştirmeler 08.12.2026 tarihinde yapılmış ve tabloda telafi olarak işaretlenmiştir.

## Kalan işler

| İş | Sorumlu |
|----|---------|
| Dönem sonu sunumu: sunum provası (slaytlar `docs/sunum.pptx`, akış `docs/SUNUM_SENARYOSU.md`) | Tüm ekip |
