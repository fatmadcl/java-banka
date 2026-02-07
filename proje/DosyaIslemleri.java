package proje;

import java.io.*;
import java.util.ArrayList;

public class DosyaIslemleri {

    private static final String DOSYA_ADI = "musteriler.txt";

    public static void musterileriKaydet(ArrayList<Musteri> musteriler) throws IOException {

        BufferedWriter bw = new BufferedWriter(new FileWriter(DOSYA_ADI));

        for (Musteri m : musteriler) {

            Hesap h = m.getHesaplar().get(0);

            bw.write(
                m.getTc() + ";" +
                m.getAd() + ";" +
                m.getSoyad() + ";" +
                "****" + ";" +  
                h.getIban() + ";" +
                h.getBakiye()
            );
            bw.newLine();
        }

        bw.close();
    }

    public static void musterileriOku(Banka banka) throws IOException {

        File file = new File(DOSYA_ADI);
        if (!file.exists()) return;

        BufferedReader br = new BufferedReader(new FileReader(file));
        String satir;

        while ((satir = br.readLine()) != null) {

            String[] parca = satir.split(";");

            String tc = parca[0];
            String ad = parca[1];
            String soyad = parca[1];
            String sifre = "1234"; 
            String iban = parca[3];
            double bakiye = Double.parseDouble(parca[4]);

            Musteri m = new Musteri(tc, ad, soyad, sifre);
            VadesizHesap h = new VadesizHesap(iban, bakiye);

            m.hesapEkle(h);
            banka.musteriEkle(m);
        }

        br.close();
    }
}

