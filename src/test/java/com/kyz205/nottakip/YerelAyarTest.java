package com.kyz205.nottakip;

import com.kyz205.nottakip.model.Ders;
import com.kyz205.nottakip.model.Not;
import com.kyz205.nottakip.model.Ogrenci;
import com.kyz205.nottakip.model.Ogretmen;
import com.kyz205.nottakip.service.NotDefteri;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Programın Türkçe yerel ayarlı bilgisayarlarda da aynı davrandığını doğrular.
 *
 * Türkçe yerel ayarda küçük "i" büyütülünce noktalı "İ" olur ve ondalık ayırıcı
 * virgüldür. Ders kodları ve raporlar bu farktan etkilenmemelidir; bu yüzden
 * testler varsayılan yerel ayarı geçici olarak Türkçe yapar.
 */
class YerelAyarTest {

    @TempDir
    Path geciciKlasor;

    private Locale oncekiYerelAyar;

    @BeforeEach
    void turkceYerelAyaraGec() {
        oncekiYerelAyar = Locale.getDefault();
        Locale.setDefault(Locale.forLanguageTag("tr-TR"));
    }

    @AfterEach
    void yerelAyariGeriAl() {
        Locale.setDefault(oncekiYerelAyar);
    }

    @Test
    @DisplayName("İçinde i harfi geçen ders kodu noktalı İ'ye dönüşmez")
    void dersKodundaIHarfi() {
        assertEquals("FIZ101", new Ders("fiz101", "Fizik I", 3).getKod());

        NotDefteri defter = new NotDefteri();
        defter.dersEkle(new Ders("FIZ101", "Fizik I", 3));
        assertEquals("Fizik I", defter.dersBul("fiz101").getAd());
        assertEquals("Fizik I", defter.dersBul("Fiz101").getAd());
    }

    @Test
    @DisplayName("Büyük ve küçük I ile yazılan aynı ad için eşitlik ve hashCode tutarlıdır")
    void kisiEsitligiVeHashCode() {
        Ogretmen buyuk = new Ogretmen("ISIL", "IRMAK", "Fizik");
        Ogretmen kucuk = new Ogretmen("isil", "irmak", "Fizik");
        assertEquals(buyuk, kucuk);
        assertEquals(buyuk.hashCode(), kucuk.hashCode());
    }

    @Test
    @DisplayName("Raporlar yerel ayardan bağımsız olarak ondalık nokta kullanır")
    void raporlardaOndalikNokta() {
        NotDefteri defter = new NotDefteri();
        defter.dersEkle(new Ders("KYZ205", "Nesne Tabanlı Programlama", 4));
        defter.ogrenciEkle(new Ogrenci("1001", "Ali", "Demir"));
        defter.notAta("1001", "KYZ205", 80, 90); // 86.00 -> BA

        assertTrue(new Not(80, 90).toString().contains("Ortalama:  86.00"));
        assertTrue(defter.ogrenciRaporu("1001").contains("Genel Ortalama: 86.00   GANO: 3.50"));
        assertTrue(defter.dersRaporu("KYZ205").contains("Sınıf ortalaması: 86.00"));
        assertTrue(defter.dersRaporu("KYZ205").contains("Başarı oranı    : %100.0"));
        assertTrue(defter.harfDagilimiRaporu("KYZ205").contains("BA    1  100.0%  *"));
    }

    @Test
    @DisplayName("Menü çıktısı Türkçe yerel ayarda da ondalık nokta kullanır")
    void menuCiktisindaOndalikNokta() {
        ByteArrayOutputStream tampon = new ByteArrayOutputStream();
        PrintStream cikti = new PrintStream(tampon, true, StandardCharsets.UTF_8);
        byte[] girdi = "11\n6\n5\nkyz205\n0\n".getBytes(StandardCharsets.UTF_8);

        new Main(new ByteArrayInputStream(girdi), cikti, geciciKlasor.resolve("veri.txt")).calistir();
        String ekran = tampon.toString(StandardCharsets.UTF_8);

        assertTrue(ekran.contains("89.12"));
        assertTrue(ekran.contains("sınıf ortalaması: 77.40 (3 öğrenci)"));
    }
}
