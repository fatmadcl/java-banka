package proje;

import java.io.FileWriter;
import java.io.IOException;
import java.util.UUID;

public class Islemler {

    public static void musteriDosyayaKaydet(Musteri m) {
        try (FileWriter fw = new FileWriter("musteri.txt", true)) {
            fw.write(
                m.getTc() + ";" +
                m.getAd() + ";" +
                m.getSoyad() + ";" +
                m.getSifre() + ";" +
                m.getHesaplar().get(0).getIban() + ";" +
                m.getHesaplar().get(0).getBakiye() + "\n"
            );
        } catch (IOException e) {
            System.out.println("Müşteri dosyaya yazılamadı!");
        }
    }

    public static boolean paraGonder(Hesap gonderen, Hesap alan, double miktar) {
        if (miktar <= 0) return false;
        if (gonderen.paraCek(miktar)) {
            alan.paraYatir(miktar);
            return true;
        }
        return false;
    }

    public static boolean kayitOl(Banka banka, String ad, String soyad, String tc, String sifre) {
        if (ad == null || soyad == null || tc == null || sifre == null) return false;
        if (ad.isEmpty() || soyad.isEmpty() || tc.isEmpty() || sifre.isEmpty()) return false;
        if (banka.musteriVarMi(tc)) return false;

        Musteri musteri = new Musteri(tc, ad, soyad, sifre);
        String iban = "TR" + UUID.randomUUID().toString().substring(0, 10);
        Hesap hesap = new VadesizHesap(iban, 0);

        musteri.hesapEkle(hesap);
        banka.musteriEkle(musteri);
        DosyaKaydet.musteriKaydet(musteri);

        return true;
    }

    public static void krediHesabiOlustur(Musteri musteri) {
        if (musteri == null) return;

        double toplamVarlik = musteri.toplamVarlikDegeri();
        double kartLimiti = toplamVarlik * 5;
        double nakitAvansLimiti = kartLimiti * 0.3;

        String iban = "KR" + UUID.randomUUID().toString().substring(0, 10);
        Kredi kredi = new Kredi(iban, kartLimiti, nakitAvansLimiti);
        musteri.hesapEkle(kredi);

        String kartNo = "5401 " + UUID.randomUUID().toString().substring(0, 12);
        KrediKarti krediKarti = new KrediKarti(kartNo, kartLimiti, kredi);
        musteri.kartEkle(krediKarti);
    }

    public static void borcOde(Kredi kredi, double miktar) {
        if (kredi == null || miktar <= 0) return;
        kredi.setBorc(Math.max(0, kredi.getBorc() - miktar));
    }

    public static boolean nakitAvansCek(Kredi kredi, Hesap hedefHesap, double miktar) {
        if (kredi == null || hedefHesap == null || miktar <= 0) return false;

        if (miktar <= kredi.getNakitAvansLimiti()) {
            kredi.setBorc(kredi.getBorc() + miktar);
            kredi.setNakitAvansLimiti(kredi.getNakitAvansLimiti() - miktar);
            hedefHesap.paraYatir(miktar);
            return true;
        }
        return false;
    }

    public static boolean vergiOde(Hesap hesap, double tutar) {
        if (hesap == null || tutar <= 0) return false;
        return hesap.paraCek(tutar);
    }

    public static double vergiHesapla(Musteri musteri) {
        if (musteri == null) return 0;

        double toplamVergi = 0;

        for (Varlik v : musteri.getVarliklar()) {
            double oran = 0.0;
            switch (v.getTur()) {
                case "Ev": oran = 0.01; break;
                case "Araç": oran = 0.02; break;
                case "Arsa": oran = 0.015; break;
                case "İş Yeri": oran = 0.025; break;
                case "Altın": oran = 0.01; break;
                case "Döviz": oran = 0.005; break;
            }
            toplamVergi += v.getMiktar() * oran;
        }

        return toplamVergi;
    }
}
