package proje.arayuz;

import proje.Banka;
import proje.Musteri;
import proje.Varlik;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VarliklarimEkrani extends JFrame {

    private DefaultListModel<Varlik> model;
    private JList<Varlik> listVarlik;

    public VarliklarimEkrani(Banka banka, Musteri musteri) {
        setTitle("Varlıklarım");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblBaslik = new JLabel("Sahip Olduğunuz Varlıklar");
        lblBaslik.setBounds(30, 10, 400, 25);
        add(lblBaslik);

        model = new DefaultListModel<>();
        ArrayList<Varlik> varliklar = musteri.getVarliklar();
        for (Varlik v : varliklar) {
            model.addElement(v);
        }

        listVarlik = new JList<>(model);
        listVarlik.setBounds(30, 50, 420, 200);
        listVarlik.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listVarlik.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                                                          int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Varlik) {
                    Varlik v = (Varlik) value;
                    setText(v.getTur() + " - Değer: " + String.format("%.2f ₺", v.getMiktar()));
                }
                return this;
            }
        });
        add(listVarlik);

        JButton btnVarlikEkle = new JButton("Varlık Ekle");
        btnVarlikEkle.setBounds(30, 270, 180, 35);
        add(btnVarlikEkle);

        JButton btnGeri = new JButton("Ana Menü");
        btnGeri.setBounds(250, 270, 180, 35);
        add(btnGeri);

        btnVarlikEkle.addActionListener(e -> {
            String[] turler = {"Ev", "Araç", "Arsa", "İş Yeri", "Altın", "Döviz"};
            String tur = (String) JOptionPane.showInputDialog(
                    null,
                    "Varlık türünü seçin:",
                    "Varlık Türü",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    turler,
                    turler[0]
            );
            if (tur == null) return;

            String miktarStr = JOptionPane.showInputDialog("Varlık değerini girin (₺):");
            if (miktarStr == null || miktarStr.isEmpty()) return;

            double miktar;
            try {
                miktar = Double.parseDouble(miktarStr);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Geçerli bir değer giriniz!");
                return;
            }

            Varlik yeniVarlik = new Varlik(tur, miktar);
            musteri.varlikEkle(yeniVarlik);
            model.addElement(yeniVarlik);

            JOptionPane.showMessageDialog(null, "Varlık eklendi!");
        });


        btnGeri.addActionListener(e -> {
            new AnaMenu(banka, musteri).setVisible(true);
            dispose();
        });
    }
}
