package proje.arayuz;

import proje.Banka;
import proje.Musteri;
import proje.Hesap;
import proje.Kredi;

import javax.swing.*;

public class KartlarimEkrani extends JFrame {

    public KartlarimEkrani(Banka banka, Musteri musteri) {

        setTitle("Kartlarım");
        setSize(420, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        StringBuilder sb = new StringBuilder();

        // 🔥 GERÇEK VERİ OKUMA
        for (Hesap h : musteri.getHesaplar()) {

            if (h instanceof Kredi) {
                Kredi k = (Kredi) h;

                sb.append("💳 Kredi Kartı\n");
                sb.append("Kart No: **** **** **** ")
                  .append((int)(Math.random() * 9000 + 1000)).append("\n");
                sb.append("Limit: ").append(k.getKrediLimiti()).append("\n");
                sb.append("Borç: ").append(k.getBorc()).append("\n");
                sb.append("Durum: Aktif\n\n");

            } else {
                sb.append("💳 Banka Kartı\n");
                sb.append("IBAN: ").append(h.getIban()).append("\n");
                sb.append("Bakiye: ").append(h.getBakiye()).append("\n");
                sb.append("Durum: Aktif\n\n");
            }
        }

        if (sb.length() == 0) {
            sb.append("Henüz kartınız bulunmamaktadır.");
        }

        area.setText(sb.toString());

        JScrollPane sp = new JScrollPane(area);
        sp.setBounds(30, 30, 350, 170);
        add(sp);

        JButton btnGeri = new JButton("Ana Menü");
        btnGeri.setBounds(120, 215, 160, 30);
        add(btnGeri);

        btnGeri.addActionListener(e -> {
            new AnaMenu(banka, musteri).setVisible(true);
            dispose();
        });
    }
}
