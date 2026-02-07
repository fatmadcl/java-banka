package proje;

import java.util.ArrayList;

public class Musteri {

    private String tc;
    private String ad;
    private String soyad;
    private String sifre;

    private ArrayList<Hesap> hesaplar;
    private ArrayList<Kart> kartlar;
    private ArrayList<Varlik> varliklar;

    public Musteri(String tc, String ad, String soyad, String sifre) {
        this.tc = tc;
        this.ad = ad;
        this.soyad = soyad;
        this.sifre = sifre;
        this.hesaplar = new ArrayList<>();
        this.kartlar = new ArrayList<>();
        this.varliklar = new ArrayList<>();
    }

    public boolean sifreKontrol(String girilenSifre) {
        return sifre.equals(girilenSifre);
    }


    public void hesapEkle(Hesap h) {
        hesaplar.add(h);
    }

    public ArrayList<Hesap> getHesaplar() {
        return hesaplar;
    }

    public Hesap getVadesizHesap() {
        for (Hesap h : hesaplar) {
            if (!(h instanceof Kredi)) {
                return h;
            }
        }
        return null;
    }

    public Kredi getKrediHesabi() {
        for (Hesap h : hesaplar) {
            if (h instanceof Kredi) {
                return (Kredi) h;
            }
        }
        return null;
    }

    public void kartEkle(Kart kart) {
        kartlar.add(kart);
    }

    public ArrayList<Kart> getKartlar() {
        return kartlar;
    }


    public KrediKarti getKrediKarti() {
        for (Kart k : kartlar) {
            if (k instanceof KrediKarti) {
                return (KrediKarti) k;
            }
        }
        return null;
    }


    public void varlikEkle(Varlik varlik) {
        varliklar.add(varlik);
    }

    public ArrayList<Varlik> getVarliklar() {
        return varliklar;
    }

    public double toplamVarlik() {
        double toplam = 0;
        for (Hesap h : hesaplar) {
            toplam += h.getBakiye();
        }
        return toplam;
    }


    public double toplamVarlikDegeri() {

        double toplam = 0;

        for (Hesap h : hesaplar) {
            toplam += h.getBakiye();
        }

        for (Varlik v : varliklar) {
            toplam += v.getMiktar();
        }

        return toplam;
    }

    public String getTc() {
        return tc;
    }

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public String getSifre() {
        return sifre;
    }
}
