package proje;

import java.util.ArrayList;

public class Banka {

    private ArrayList<Musteri> musteriler;

    public Banka() {
        musteriler = new ArrayList<>();
    }

    public void musteriEkle(Musteri m) {
        musteriler.add(m);
    }

    public Musteri girisYap(String tc, String sifre) {
        for (Musteri m : musteriler) {
            if (m.getTc().equals(tc) && m.sifreKontrol(sifre)) {
                return m;
            }
        }
        return null;
    }


    public boolean musteriVarMi(String tc) {

        for (Musteri m : musteriler) {
            if (m.getTc().equals(tc)) {
                return true;
            }
        }
        return false;
    }


    public ArrayList<Musteri> getMusteriler() {
        return musteriler;
    }
}
