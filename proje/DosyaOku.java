package proje;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DosyaOku {

    public static void musterileriYukle(Banka banka) {

        System.out.println("Çalışma dizini: " + System.getProperty("user.dir"));


    try (BufferedReader br = new BufferedReader(new FileReader("musteri.txt"))) {

        String satir;
        br.readLine(); // başlık

        while ((satir = br.readLine()) != null) {

            if (satir.trim().isEmpty()) continue;

            System.out.println("OKUNAN SATIR: " + satir);


            String[] parca = satir.split(";");

            if (parca.length < 6) continue;

            String tc = parca[0].trim();
            String ad = parca[1].trim();
            String soyad = parca[2].trim();
            String sifre = parca[3].trim();
            String iban = parca[4].trim();
            double bakiye = Double.parseDouble(parca[5].trim());

            System.out.println(
    "Yüklendi -> TC: " + tc +
    " Şifre: " + sifre
);


            Musteri musteri = new Musteri(tc, ad, soyad, sifre);
            Hesap hesap = new VadesizHesap(iban, bakiye);

            musteri.hesapEkle(hesap);
            banka.musteriEkle(musteri);
        }

    } catch (IOException e) {
        System.out.println("musteri.txt bulunamadı, sistem boş başladı.");
    }
}

}
