package proje.arayuz;

import proje.Banka;
import proje.Musteri;
import proje.Hesap;
import proje.Kredi;

import javax.swing.*;

public class BorcOdemeEkrani extends JFrame {

    private Kredi kredi;

    public BorcOdemeEkrani(Banka banka, Musteri musteri) {


        setTitle("Borç Ödeme");
        setSize(420, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        for (Hesap h : musteri.getHesaplar()) {
            if (h instanceof Kredi) {
                kredi = (Kredi) h;
            }
        }

        if (kredi == null) {
            JOptionPane.showMessageDialog(null,
                    "Kredi kartınız bulunmamaktadır.");
            new AnaMenu(banka, musteri).setVisible(true);
            dispose();
            return;
        }

        JLabel lblToplamBorc = new JLabel("Toplam Borç: " + kredi.getBorc());
        lblToplamBorc.setBounds(40, 40, 300, 25);
        add(lblToplamBorc);

        JLabel lblOdeme = new JLabel("Ödenecek Tutar:");
        lblOdeme.setBounds(40, 90, 150, 25);
        add(lblOdeme);

        JTextField txtTutar = new JTextField();
        txtTutar.setBounds(190, 90, 150, 25);
        add(txtTutar);

        JButton btnOde = new JButton("Borcu Öde");
        btnOde.setBounds(80, 140, 250, 30);
        add(btnOde);

        JButton btnGeri = new JButton("Geri");
        btnGeri.setBounds(80, 190, 250, 30);
        add(btnGeri);

        btnOde.addActionListener(e -> {

            double tutar;

            try {
                tutar = Double.parseDouble(txtTutar.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null,
                        "Geçerli bir tutar giriniz!");
                return;
            }

            if (tutar <= 0) {
                JOptionPane.showMessageDialog(null,
                        "Tutar 0'dan büyük olmalıdır!");
                return;
            }

            Hesap vadesiz = musteri.getVadesizHesap();

            if (vadesiz == null || !vadesiz.paraCek(tutar)) {
                JOptionPane.showMessageDialog(null,
                        "Vadesiz hesap bakiyesi yetersiz!");
                return;
            }

            kredi.paraYatir(tutar);

            JOptionPane.showMessageDialog(null,
                    "Borç ödeme başarılı!");

            new AnaMenu(banka, musteri).setVisible(true);
            dispose();
        });

        btnGeri.addActionListener(e -> {
            new AnaMenu(banka, musteri).setVisible(true);
            dispose();
        });
    }
}

