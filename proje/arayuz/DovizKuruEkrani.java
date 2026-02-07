package proje.arayuz;

import proje.Banka;
import proje.Musteri;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DovizKuruEkrani extends JFrame {

    public DovizKuruEkrani(Banka banka, Musteri musteri) {

        setTitle("Döviz, Altın ve Kripto Kurları");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        String[] kolonlar = {"Varlık", "Alış", "Satış"};
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0);

        model.addRow(new Object[]{"USD", "32.50 ₺", "32.80 ₺"});
        model.addRow(new Object[]{"EUR", "35.20 ₺", "35.60 ₺"});

        model.addRow(new Object[]{"Gram Altın", "2.450 ₺", "2.480 ₺"});
        model.addRow(new Object[]{"Çeyrek Altın", "4.000 ₺", "4.150 ₺"});

        model.addRow(new Object[]{"Bitcoin (BTC)", "2.100.000 ₺", "2.150.000 ₺"});

        JTable tablo = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tablo);
        scrollPane.setBounds(30, 30, 420, 200);
        add(scrollPane);

        JButton btnGeri = new JButton("Ana Menüye Dön");
        btnGeri.setBounds(150, 250, 200, 30);
        add(btnGeri);

        btnGeri.addActionListener(e -> {
            new AnaMenu(banka, musteri).setVisible(true);
            dispose();
        });
    }
}
