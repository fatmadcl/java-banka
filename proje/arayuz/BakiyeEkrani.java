package proje.arayuz;

import proje.Banka;
import proje.Musteri;
import proje.Hesap;
import proje.Kredi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BakiyeEkrani extends JFrame {

    public BakiyeEkrani(Banka banka, Musteri musteri) {
        setTitle("Bakiye Bilgileri");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // 🔹 Kolonları güncelledik
        String[] kolonlar = {"Hesap Türü", "IBAN", "Bilgi"};
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0);

        for (Hesap h : musteri.getHesaplar()) {

            if (h instanceof Kredi) {
                Kredi k = (Kredi) h;

                Object[] satir = {
                        "Kredi Hesabı",
                        "-",
                        "Borç: " + k.getBorc() + " / Limit: " + k.getKrediLimiti()
                };
                model.addRow(satir);

            } else {
                Object[] satir = {
                        "Vadesiz Hesap",
                        h.getIban(),
                        "Bakiye: " + h.getBakiye()
                };
                model.addRow(satir);
            }
        }

        JTable tablo = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tablo);
        scrollPane.setBounds(30, 30, 520, 150);
        add(scrollPane);

        JButton btnGeri = new JButton("Ana Menüye Dön");
        btnGeri.setBounds(200, 200, 180, 30);
        add(btnGeri);

        btnGeri.addActionListener(e -> {
            new AnaMenu(banka, musteri).setVisible(true);
            dispose();
        });
    }
}
