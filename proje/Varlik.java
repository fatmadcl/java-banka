package proje;

public class Varlik {

    private String tur;   // Ev, Araç, Arsa, İş Yeri, Altın, Döviz vb.
    private double miktar; // Değeri (₺)

    public Varlik(String tur, double miktar) {
        this.tur = tur;
        this.miktar = miktar;
    }

    public String getTur() {
        return tur;
    }

    public double getMiktar() {
        return miktar;
    }
}
