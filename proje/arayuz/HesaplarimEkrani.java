package proje.arayuz;

import proje.Banka;
import proje.Musteri;
import proje.Hesap;
import proje.Kredi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HesaplarimEkrani extends JFrame {

    public HesaplarimEkrani(Banka banka, Musteri musteri) {
        setTitle("Hesaplarım");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        String[] kolonlar = {"IBAN", "Hesap Türü", "Bakiye / Borç"};
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0);

        for (Hesap h : musteri.getHesaplar()) {
            String tur = (h instanceof Kredi) ? "Kredi" : "Vadesiz";
            double tutar = (h instanceof Kredi)
                    ? ((Kredi) h).getBorc()
                    : h.getBakiye();

            model.addRow(new Object[]{
                    h.getIban(),
                    tur,
                    tutar
            });
        }

        JTable tablo = new JTable(model);
        JScrollPane sp = new JScrollPane(tablo);
        sp.setBounds(30, 30, 420, 160);
        add(sp);

        JButton btnGeri = new JButton("Ana Menü");
        btnGeri.setBounds(160, 210, 180, 30);
        add(btnGeri);

        btnGeri.addActionListener(e -> {
            new AnaMenu(banka, musteri).setVisible(true);
            dispose();
        });
    }
}
