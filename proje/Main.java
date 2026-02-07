package proje;

import javax.swing.SwingUtilities;

import proje.arayuz.GirisEkrani;
  
public class Main {

    public static Banka banka = new Banka();

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {

                try {
                    DosyaOku.musterileriYukle(banka);
                } catch (Exception e) {
                    System.out.println("Veriler yüklenemedi: " + e.getMessage());
                }

                
                GirisEkrani girisEkrani = new GirisEkrani(banka);
                girisEkrani.setVisible(true);
            }
        });
    }
}
