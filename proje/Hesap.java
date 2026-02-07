package proje;

public abstract class Hesap {

    protected String iban;
    protected double bakiye;

    public Hesap(String iban, double bakiye) {
        this.iban = iban;
        this.bakiye = bakiye;
    }

    public abstract boolean paraCek(double miktar);

    public void paraYatir(double miktar) {
        if (miktar > 0) {
            bakiye += miktar;
        }
    }

    public double getBakiye() {
        return bakiye;
    }

    public String getIban() {
        return iban;
    }
}
