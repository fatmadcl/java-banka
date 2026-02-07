package proje;

public class KrediKarti extends Kart {

    private String kartNo;
    private double kartLimiti;
    private Kredi kredi; // bağlı olduğu kredi hesabı

    public KrediKarti(String kartNo, double kartLimiti, Kredi kredi) {
        this.kartNo = kartNo;
        this.kartLimiti = kartLimiti;
        this.kredi = kredi;
    }

    public String getKartNo() {
        return kartNo;
    }

    public double getKartLimiti() {
        return kartLimiti;
    }

    public double getKalanLimit() {
        return kartLimiti - kredi.getBorc();
    }

    public boolean harcamaYap(double tutar) {

        if (tutar <= 0) return false;

        if (tutar > getKalanLimit()) return false;

        kredi.setBorc(kredi.getBorc() + tutar);
        return true;
    }

    @Override
    public String toString() {
        return "💳 Kredi Kartı\n" +
               "Kart No: " + kartNo + "\n" +
               "Limit: " + kartLimiti + "\n" +
               "Borç: " + kredi.getBorc();
    }
}
