package proje;

import java.io.FileWriter;
import java.io.IOException;

public class DosyaKaydet {

    public static void musteriKaydet(Musteri musteri) {

        try (FileWriter writer = new FileWriter("musteri.txt", true)) {

            Hesap h = musteri.getHesaplar().get(0);

            writer.write(
                    musteri.getTc() + ";" +
                    musteri.getAd() + ";" +
                    musteri.getSoyad() + ";" +
                    musteri.getSifre() + ";" +
                    h.getIban() + ";" +
                    h.getBakiye() + "\n"
            );

        } catch (IOException e) {
            System.out.println("Dosyaya yazma hatası!");
        }
    }
}

