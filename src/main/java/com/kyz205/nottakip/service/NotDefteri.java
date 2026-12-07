package com.kyz205.nottakip.service;

import com.kyz205.nottakip.model.Ders;
import com.kyz205.nottakip.model.DersIstatistigi;
import com.kyz205.nottakip.model.HarfNotu;
import com.kyz205.nottakip.model.Not;
import com.kyz205.nottakip.model.Ogrenci;
import com.kyz205.nottakip.model.Ogretmen;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/**
 * Sistemin merkezi sınıfı. Öğrencileri, dersleri ve öğrenci-ders-not
 * ilişkilerini koleksiyonlar (HashMap, ArrayList) ile yönetir;
 * ortalama, sınıf ortalaması ve başarı sıralaması hesaplar.
 */
public class NotDefteri {

    /** Öğrenci numarası -> Ogrenci. Ekleme sırası korunur. */
    private final Map<String, Ogrenci> ogrenciler = new LinkedHashMap<>();

    /** Ders kodu -> Ders. Ekleme sırası korunur. */
    private final Map<String, Ders> dersler = new LinkedHashMap<>();

    /** Öğrenci numarası -> (Ders kodu -> Not). */
    private final Map<String, Map<String, Not>> notlar = new HashMap<>();

    // ---------------------------------------------------------------- kayıt

    public void ogrenciEkle(Ogrenci ogrenci) {
        Objects.requireNonNull(ogrenci, "Öğrenci null olamaz.");
        if (ogrenciler.containsKey(ogrenci.getOgrenciNo())) {
            throw new IllegalArgumentException(
                    "Bu numaralı öğrenci zaten kayıtlı: " + ogrenci.getOgrenciNo());
        }
        ogrenciler.put(ogrenci.getOgrenciNo(), ogrenci);
    }

    public void dersEkle(Ders ders) {
        Objects.requireNonNull(ders, "Ders null olamaz.");
        if (dersler.containsKey(ders.getKod())) {
            throw new IllegalArgumentException("Bu kodlu ders zaten kayıtlı: " + ders.getKod());
        }
        dersler.put(ders.getKod(), ders);
    }

    /**
     * Öğrenciyi ve ona ait tüm notları siler. Silinen öğrenciyi döndürür.
     * Öğrenci kayıtlı değilse KayitBulunamadiException fırlatır.
     */
    public Ogrenci ogrenciSil(String ogrenciNo) {
        Ogrenci ogrenci = ogrenciBul(ogrenciNo);
        ogrenciler.remove(ogrenci.getOgrenciNo());
        notlar.remove(ogrenci.getOgrenciNo());
        return ogrenci;
    }

    /**
     * Dersi siler; dersi alan öğrencilerin ders listesinden ve not kayıtlarından
     * da kaldırır. Silinen dersi döndürür. Ders kayıtlı değilse
     * KayitBulunamadiException fırlatır.
     */
    public Ders dersSil(String dersKodu) {
        Ders ders = dersBul(dersKodu);
        dersler.remove(ders.getKod());
        for (Map<String, Not> ogrencininNotlari : notlar.values()) {
            ogrencininNotlari.remove(ders.getKod());
        }
        for (Ogrenci ogrenci : ogrenciler.values()) {
            ogrenci.dersCikar(ders);
        }
        return ders;
    }

    /**
     * Dersin öğretim üyesini değiştirir ve önceki öğretim üyesini döndürür
     * (daha önce atanmamışsa null). Ders kayıtlı değilse
     * KayitBulunamadiException fırlatır.
     */
    public Ogretmen ogretimUyesiAta(String dersKodu, Ogretmen yeni) {
        Objects.requireNonNull(yeni, "Öğretim üyesi null olamaz.");
        Ders ders = dersBul(dersKodu);
        Ogretmen onceki = ders.getOgretimUyesi();
        ders.setOgretimUyesi(yeni);
        return onceki;
    }

    public Ogrenci ogrenciBul(String ogrenciNo) {
        Ogrenci ogrenci = ogrenciler.get(ogrenciNo);
        if (ogrenci == null) {
            throw new KayitBulunamadiException("Öğrenci bulunamadı: " + ogrenciNo);
        }
        return ogrenci;
    }

    public Ders dersBul(String dersKodu) {
        Ders ders = dersler.get(dersKodu == null ? null : dersKodu.trim().toUpperCase(Locale.ROOT));
        if (ders == null) {
            throw new KayitBulunamadiException("Ders bulunamadı: " + dersKodu);
        }
        return ders;
    }

    public Collection<Ogrenci> tumOgrenciler() {
        return Collections.unmodifiableCollection(ogrenciler.values());
    }

    public Collection<Ders> tumDersler() {
        return Collections.unmodifiableCollection(dersler.values());
    }

    // ---------------------------------------------------------------- arama

    private static final Locale TURKCE = Locale.forLanguageTag("tr-TR");

    /**
     * Numarasında, adında veya soyadında aranan metin geçen öğrencileri kayıt
     * sırasıyla döndürür. Büyük/küçük harf ayrımı yapılmaz ve Türkçe harfler
     * sade karşılıklarıyla eşleşir; örneğin "celik" araması "Çelik" soyadını bulur.
     * Arama metni boşsa IllegalArgumentException fırlatır.
     */
    public List<Ogrenci> ogrenciAra(String aranan) {
        if (aranan == null || aranan.isBlank()) {
            throw new IllegalArgumentException("Arama metni boş olamaz.");
        }
        String anahtar = sadelestir(aranan.trim());
        List<Ogrenci> bulunanlar = new ArrayList<>();
        for (Ogrenci ogrenci : ogrenciler.values()) {
            if (sadelestir(ogrenci.getOgrenciNo()).contains(anahtar)
                    || sadelestir(ogrenci.tamAd()).contains(anahtar)) {
                bulunanlar.add(ogrenci);
            }
        }
        return bulunanlar;
    }

    /**
     * Karşılaştırma için metni küçük harfe çevirir ve Türkçe harfleri sade
     * karşılıklarına indirger (ç-c, ğ-g, ı-i, ö-o, ş-s, ü-u). Küçültme her
     * bilgisayarda aynı sonucu versin diye Türkçe yerel ayar açıkça verilir.
     */
    private static String sadelestir(String metin) {
        return metin.toLowerCase(TURKCE)
                .replace('ç', 'c')
                .replace('ğ', 'g')
                .replace('ı', 'i')
                .replace('ö', 'o')
                .replace('ş', 's')
                .replace('ü', 'u');
    }

    // ------------------------------------------------------------------ not

    /**
     * Öğrenciye bir dersten not atar. Daha önce not varsa üzerine yazar.
     * Dersi öğrencinin ders listesine de ekler.
     */
    public Not notAta(String ogrenciNo, String dersKodu, double vize, double finalNotu) {
        Ogrenci ogrenci = ogrenciBul(ogrenciNo);
        Ders ders = dersBul(dersKodu);
        Not not = new Not(vize, finalNotu);
        ogrenci.dersEkle(ders);
        notlar.computeIfAbsent(ogrenci.getOgrenciNo(), k -> new HashMap<>())
              .put(ders.getKod(), not);
        return not;
    }

    public Not notGetir(String ogrenciNo, String dersKodu) {
        Ogrenci ogrenci = ogrenciBul(ogrenciNo);
        Ders ders = dersBul(dersKodu);
        Map<String, Not> ogrencininNotlari = notlar.get(ogrenci.getOgrenciNo());
        Not not = ogrencininNotlari == null ? null : ogrencininNotlari.get(ders.getKod());
        if (not == null) {
            throw new KayitBulunamadiException(
                    ogrenci.tamAd() + " için " + ders.getKod() + " dersine not girilmemiş.");
        }
        return not;
    }

    /**
     * Öğrencinin bir dersteki kaydını siler: notu kaldırır ve dersi öğrencinin
     * ders listesinden çıkarır. Silinen notu döndürür. Öğrenci o dersi
     * almıyorsa KayitBulunamadiException fırlatır.
     */
    public Not dersKaydiSil(String ogrenciNo, String dersKodu) {
        Ogrenci ogrenci = ogrenciBul(ogrenciNo);
        Ders ders = dersBul(dersKodu);
        Not silinen = notGetir(ogrenci.getOgrenciNo(), ders.getKod());
        Map<String, Not> ogrencininNotlari = notlar.get(ogrenci.getOgrenciNo());
        ogrencininNotlari.remove(ders.getKod());
        if (ogrencininNotlari.isEmpty()) {
            notlar.remove(ogrenci.getOgrenciNo());
        }
        ogrenci.dersCikar(ders);
        return silinen;
    }

    /** Öğrencinin aldığı derslerin notlarını ders sırasıyla döndürür. */
    public Map<Ders, Not> ogrencininNotlari(String ogrenciNo) {
        Ogrenci ogrenci = ogrenciBul(ogrenciNo);
        Map<String, Not> ham = notlar.getOrDefault(ogrenci.getOgrenciNo(), Map.of());
        Map<Ders, Not> sonuc = new LinkedHashMap<>();
        for (Ders ders : ogrenci.getDersler()) {
            Not not = ham.get(ders.getKod());
            if (not != null) {
                sonuc.put(ders, not);
            }
        }
        return sonuc;
    }

    // ------------------------------------------------------------ hesaplar

    /**
     * Öğrencinin kredi ağırlıklı genel not ortalaması (0-100 ölçeği).
     * Not girilmemişse 0 döner.
     */
    public double ogrenciOrtalamasi(String ogrenciNo) {
        Map<Ders, Not> notlari = ogrencininNotlari(ogrenciNo);
        if (notlari.isEmpty()) {
            return 0.0;
        }
        double toplamPuan = 0;
        int toplamKredi = 0;
        for (Map.Entry<Ders, Not> giris : notlari.entrySet()) {
            int kredi = giris.getKey().getKredi();
            toplamPuan += giris.getValue().ortalama() * kredi;
            toplamKredi += kredi;
        }
        return toplamPuan / toplamKredi;
    }

    /**
     * Öğrencinin kredi ağırlıklı GANO değeri (0-4 ölçeği).
     * Not girilmemişse 0 döner.
     */
    public double ogrenciGano(String ogrenciNo) {
        Map<Ders, Not> notlari = ogrencininNotlari(ogrenciNo);
        if (notlari.isEmpty()) {
            return 0.0;
        }
        double toplamPuan = 0;
        int toplamKredi = 0;
        for (Map.Entry<Ders, Not> giris : notlari.entrySet()) {
            int kredi = giris.getKey().getKredi();
            HarfNotu harf = giris.getValue().harfNotu();
            toplamPuan += harf.getKatsayi() * kredi;
            toplamKredi += kredi;
        }
        return toplamPuan / toplamKredi;
    }

    /**
     * Bir dersin sınıf ortalaması: o dersten not almış tüm öğrencilerin
     * ortalamalarının aritmetik ortalaması. Kimse not almamışsa 0 döner.
     */
    public double dersOrtalamasi(String dersKodu) {
        Ders ders = dersBul(dersKodu);
        double toplam = 0;
        int sayac = 0;
        for (Map<String, Not> ogrencininNotlari : notlar.values()) {
            Not not = ogrencininNotlari.get(ders.getKod());
            if (not != null) {
                toplam += not.ortalama();
                sayac++;
            }
        }
        return sayac == 0 ? 0.0 : toplam / sayac;
    }

    /**
     * Bir dersin sınıf istatistiklerini hesaplar: öğrenci sayısı, ortalama,
     * en yüksek ve en düşük not (sahipleriyle), geçen sayısı.
     * Dersi kimse almamışsa boş istatistik döner.
     */
    public DersIstatistigi dersIstatistigi(String dersKodu) {
        Ders ders = dersBul(dersKodu);
        int sayac = 0;
        int gecen = 0;
        double toplam = 0;
        Ogrenci enYuksekOgrenci = null;
        Not enYuksekNot = null;
        Ogrenci enDusukOgrenci = null;
        Not enDusukNot = null;

        for (Ogrenci ogrenci : ogrenciler.values()) {
            Map<String, Not> ogrencininNotlari = notlar.get(ogrenci.getOgrenciNo());
            Not not = ogrencininNotlari == null ? null : ogrencininNotlari.get(ders.getKod());
            if (not == null) {
                continue;
            }
            sayac++;
            toplam += not.ortalama();
            if (not.gectiMi()) {
                gecen++;
            }
            if (enYuksekNot == null || not.ortalama() > enYuksekNot.ortalama()) {
                enYuksekNot = not;
                enYuksekOgrenci = ogrenci;
            }
            if (enDusukNot == null || not.ortalama() < enDusukNot.ortalama()) {
                enDusukNot = not;
                enDusukOgrenci = ogrenci;
            }
        }
        if (sayac == 0) {
            return DersIstatistigi.bos(ders);
        }
        return new DersIstatistigi(ders, sayac, toplam / sayac,
                enYuksekOgrenci, enYuksekNot, enDusukOgrenci, enDusukNot, gecen);
    }

    /** Ders istatistiklerini okunabilir çok satırlı metin olarak döndürür. */
    public String dersRaporu(String dersKodu) {
        DersIstatistigi ist = dersIstatistigi(dersKodu);
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(ist.getDers().rapor()).append(" ===").append(System.lineSeparator());
        if (ist.bosMu()) {
            sb.append("Bu dersi alan öğrenci yok.").append(System.lineSeparator());
            return sb.toString();
        }
        sb.append(String.format(Locale.ROOT, "Öğrenci sayısı : %d", ist.getOgrenciSayisi())).append(System.lineSeparator());
        sb.append(String.format(Locale.ROOT, "Sınıf ortalaması: %.2f", ist.getOrtalama())).append(System.lineSeparator());
        sb.append(String.format(Locale.ROOT, "En yüksek       : %.2f (%s)", ist.getEnYuksekNot().ortalama(),
                ist.getEnYuksekOgrenci().tamAd())).append(System.lineSeparator());
        sb.append(String.format(Locale.ROOT, "En düşük        : %.2f (%s)", ist.getEnDusukNot().ortalama(),
                ist.getEnDusukOgrenci().tamAd())).append(System.lineSeparator());
        sb.append(String.format(Locale.ROOT, "Geçen / Kalan   : %d / %d", ist.getGecenSayisi(), ist.getKalanSayisi()))
          .append(System.lineSeparator());
        sb.append(String.format(Locale.ROOT, "Başarı oranı    : %%%.1f", ist.getBasariOrani())).append(System.lineSeparator());
        return sb.toString();
    }

    // ------------------------------------------------------ harf dağılımı

    /**
     * Bir dersteki harf notu dağılımı: her harf için öğrenci sayısı.
     * Hiç öğrencisi olmayan harfler de 0 ile yer alır; sıra AA'dan FF'ye.
     */
    public Map<HarfNotu, Integer> harfDagilimi(String dersKodu) {
        Ders ders = dersBul(dersKodu);
        Map<HarfNotu, Integer> dagilim = bosDagilim();
        for (Map<String, Not> ogrencininNotlari : notlar.values()) {
            Not not = ogrencininNotlari.get(ders.getKod());
            if (not != null) {
                dagilim.merge(not.harfNotu(), 1, Integer::sum);
            }
        }
        return dagilim;
    }

    /** Tüm derslerdeki tüm notların harf dağılımı. */
    public Map<HarfNotu, Integer> harfDagilimi() {
        Map<HarfNotu, Integer> dagilim = bosDagilim();
        for (Map<String, Not> ogrencininNotlari : notlar.values()) {
            for (Not not : ogrencininNotlari.values()) {
                dagilim.merge(not.harfNotu(), 1, Integer::sum);
            }
        }
        return dagilim;
    }

    /** Bir dersin harf dağılımını çubuk grafik biçiminde metin olarak döndürür. */
    public String harfDagilimiRaporu(String dersKodu) {
        Ders ders = dersBul(dersKodu);
        return dagilimGrafigi("Harf Dağılımı: " + ders, harfDagilimi(dersKodu));
    }

    /** Tüm derslerin harf dağılımını çubuk grafik biçiminde metin olarak döndürür. */
    public String harfDagilimiRaporu() {
        return dagilimGrafigi("Harf Dağılımı: Tüm Dersler", harfDagilimi());
    }

    private static Map<HarfNotu, Integer> bosDagilim() {
        Map<HarfNotu, Integer> dagilim = new EnumMap<>(HarfNotu.class);
        for (HarfNotu harf : HarfNotu.values()) {
            dagilim.put(harf, 0);
        }
        return dagilim;
    }

    private static String dagilimGrafigi(String baslik, Map<HarfNotu, Integer> dagilim) {
        int toplam = 0;
        for (int sayi : dagilim.values()) {
            toplam += sayi;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(baslik).append(" ===").append(System.lineSeparator());
        if (toplam == 0) {
            sb.append("Henüz not girilmemiş.").append(System.lineSeparator());
            return sb.toString();
        }
        for (Map.Entry<HarfNotu, Integer> giris : dagilim.entrySet()) {
            int sayi = giris.getValue();
            double yuzde = 100.0 * sayi / toplam;
            sb.append(String.format(Locale.ROOT, "%-3s %3d  %5.1f%%  %s", giris.getKey(), sayi, yuzde, "*".repeat(sayi)))
              .append(System.lineSeparator());
        }
        sb.append("Toplam not sayısı: ").append(toplam).append(System.lineSeparator());
        return sb.toString();
    }

    /** Dersi alan öğrenci sayısı. */
    public int dersiAlanSayisi(String dersKodu) {
        Ders ders = dersBul(dersKodu);
        int sayac = 0;
        for (Map<String, Not> ogrencininNotlari : notlar.values()) {
            if (ogrencininNotlari.containsKey(ders.getKod())) {
                sayac++;
            }
        }
        return sayac;
    }

    /**
     * Tüm öğrencileri genel ortalamaya göre büyükten küçüğe sıralar.
     * Eşitlikte öğrenci numarasına göre sıralanır.
     */
    public List<Ogrenci> basariSiralamasi() {
        List<Ogrenci> liste = new ArrayList<>(ogrenciler.values());
        liste.sort(Comparator
                .comparingDouble((Ogrenci o) -> ogrenciOrtalamasi(o.getOgrenciNo())).reversed()
                .thenComparing(Ogrenci::getOgrenciNo));
        return liste;
    }

    /**
     * Belirli bir dersi alan öğrencileri o dersteki ortalamalarına göre
     * büyükten küçüğe sıralar.
     */
    public List<Ogrenci> basariSiralamasi(String dersKodu) {
        Ders ders = dersBul(dersKodu);
        List<Ogrenci> liste = new ArrayList<>();
        for (Ogrenci ogrenci : ogrenciler.values()) {
            Map<String, Not> ogrencininNotlari = notlar.get(ogrenci.getOgrenciNo());
            if (ogrencininNotlari != null && ogrencininNotlari.containsKey(ders.getKod())) {
                liste.add(ogrenci);
            }
        }
        liste.sort(Comparator
                .comparingDouble((Ogrenci o) -> notGetir(o.getOgrenciNo(), ders.getKod()).ortalama())
                .reversed()
                .thenComparing(Ogrenci::getOgrenciNo));
        return liste;
    }

    // -------------------------------------------------------------- rapor

    /** Öğrencinin tüm derslerini, notlarını ve genel ortalamasını içeren metin raporu. */
    public String ogrenciRaporu(String ogrenciNo) {
        Ogrenci ogrenci = ogrenciBul(ogrenciNo);
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(ogrenci.rapor()).append(" ===").append(System.lineSeparator());
        Map<Ders, Not> notlari = ogrencininNotlari(ogrenciNo);
        if (notlari.isEmpty()) {
            sb.append("Henüz not girilmemiş.").append(System.lineSeparator());
            return sb.toString();
        }
        for (Map.Entry<Ders, Not> giris : notlari.entrySet()) {
            sb.append(String.format(Locale.ROOT, "%-8s %-30s %s", giris.getKey().getKod(),
                            giris.getKey().getAd(), giris.getValue()))
              .append(System.lineSeparator());
        }
        sb.append(String.format(Locale.ROOT, "Genel Ortalama: %.2f   GANO: %.2f",
                        ogrenciOrtalamasi(ogrenciNo), ogrenciGano(ogrenciNo)))
          .append(System.lineSeparator());
        return sb.toString();
    }

    /** Dosyaya kaydetme için tüm not kayıtlarının salt okunur görünümü. */
    public Map<String, Map<String, Not>> tumNotlar() {
        Map<String, Map<String, Not>> kopya = new LinkedHashMap<>();
        for (Map.Entry<String, Map<String, Not>> giris : notlar.entrySet()) {
            kopya.put(giris.getKey(), Collections.unmodifiableMap(giris.getValue()));
        }
        return Collections.unmodifiableMap(kopya);
    }
}
