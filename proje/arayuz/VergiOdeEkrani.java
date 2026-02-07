package proje.arayuz;

import proje.Banka;
import proje.Musteri;
import proje.Hesap;
import proje.Islemler;

import javax.swing.*;
import java.util.concurrent.atomic.AtomicReference;

public class VergiOdeEkrani extends JFrame {

    private AtomicReference<Double> toplamVergiRef = new AtomicReference<>();

    public VergiOdeEkrani(Banka banka, Musteri musteri) {
        setTitle("Vergi Öde");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblBaslik = new JLabel("Vergi Ödeme Ekranı");
        lblBaslik.setBounds(30, 10, 300, 25);
        add(lblBaslik);

        toplamVergiRef.set(Islemler.vergiHesapla(musteri));
        JLabel lblTahminiVergi = new JLabel("Tahmini Vergi: " + String.format("%.2f ₺", toplamVergiRef.get()));
        lblTahminiVergi.setBounds(30, 40, 300, 25);
        add(lblTahminiVergi);

        JLabel lbl = new JLabel("Ödenecek Tutar:");
        lbl.setBounds(30, 80, 120, 25);
        add(lbl);

        JTextField txt = new JTextField();
        txt.setBounds(150, 80, 180, 25);
        add(txt);

        JButton btnOde = new JButton("Öde");
        btnOde.setBounds(90, 130, 160, 30);
        add(btnOde);

        JButton btnGeri = new JButton("Ana Menü");
        btnGeri.setBounds(90, 180, 160, 30);
        add(btnGeri);

        Hesap vadesiz = musteri.getVadesizHesap();

        btnOde.addActionListener(e -> {
            try {
                double tutar = Double.parseDouble(txt.getText());

                if (tutar <= 0) {
                    JOptionPane.showMessageDialog(this, "Geçerli bir tutar girin!");
                    return;
                }

                if (tutar > toplamVergiRef.get()) {
                    JOptionPane.showMessageDialog(this, "Ödenecek tutar tahmini vergiden büyük olamaz!");
                    return;
                }

                boolean basarili = Islemler.vergiOde(vadesiz, tutar);

                if (!basarili) {
                    JOptionPane.showMessageDialog(this, "Bakiye yetersiz!");
                    return;
                }

                JOptionPane.showMessageDialog(this, "Vergi başarıyla ödendi!");

                toplamVergiRef.set(Islemler.vergiHesapla(musteri));
                lblTahminiVergi.setText("Tahmini Vergi: " + String.format("%.2f ₺", toplamVergiRef.get()));

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Lütfen sayısal bir değer girin!");
            }
        });

        btnGeri.addActionListener(e -> {
            new AnaMenu(banka, musteri).setVisible(true);
            dispose();
        });
    }
}
