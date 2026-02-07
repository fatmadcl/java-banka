package proje;

public class Kredi extends Hesap {

    private double krediLimiti;
    private double borc;
    private double NakitAvansLimiti;

    public Kredi(String iban, double krediLimiti,double NakitAvansLimiti) {
        super(iban, 0); // kredi hesabının bakiyesi olmaz
        this.krediLimiti = krediLimiti;

        this.NakitAvansLimiti=NakitAvansLimiti;
        this.borc = 0;
    }

    @Override
    public boolean paraCek(double miktar) {
        return false;
    }

    @Override
    public void paraYatir(double miktar) {
    }

    public double getKrediLimiti() {
        return krediLimiti;
    }

    public double getNakitAvansLimiti(){
        return NakitAvansLimiti;
    }

    public void setNakitAvansLimiti(double nakitAvansLimiti){
        this.NakitAvansLimiti=nakitAvansLimiti;
    }

    public double getBorc() {
        return borc;
    }

    public void setBorc(double borc) {
        this.borc = borc;
    }

    public double getKalanLimit() {
        return krediLimiti - borc;
    }
}
