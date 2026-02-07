package proje;

public class VadesizHesap extends Hesap {

    public VadesizHesap(String iban, double bakiye) {
        super(iban, bakiye);
    }

    @Override
    public boolean paraCek(double miktar) {

        if (miktar <= 0) {
            return false;
        }

        if (miktar > getBakiye()) {
            return false;
        }

        bakiye -= miktar;
        return true;
    }

    @Override
    public void paraYatir(double miktar) {

        if (miktar <= 0) {
            return;
        }

        bakiye += miktar;
    }
}
