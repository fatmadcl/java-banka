package proje.arayuz;

import proje.Banka;
import proje.Musteri;
import proje.Hesap;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FaturaEkrani extends JFrame {

    public FaturaEkrani(Banka banka, Musteri musteri) {
        setTitle("Fatura Ödeme");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTur = new JLabel("Fatura Türü:");
        lblTur.setBounds(40, 50, 100, 25);
        add(lblTur);

        String[] faturalar = {"Elektrik", "Su", "İnternet", "Doğalgaz","Telefon"};
        JComboBox<String> cmbFatura = new JComboBox<>(faturalar);
        cmbFatura.setBounds(150, 50, 180, 25);
        add(cmbFatura);

        JLabel lblTutar = new JLabel("Tutar:");
        lblTutar.setBounds(40, 90, 100, 25);
        add(lblTutar);

        JTextField txtTutar = new JTextField();
        txtTutar.setBounds(150, 90, 180, 25);
        add(txtTutar);

        JButton btnOde = new JButton("Öde");
        btnOde.setBounds(80, 150, 220, 30);
        add(btnOde);

        JButton btnGeri = new JButton("Geri");
        btnGeri.setBounds(80, 190, 220, 30);
        add(btnGeri);

        btnOde.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                double tutar;

                try {
                    tutar = Double.parseDouble(txtTutar.getText());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,
                            "Geçerli bir tutar giriniz!");
                    return;
                }

                Hesap hesap = musteri.getHesaplar().get(0);

                if (hesap.paraCek(tutar)) {
                    JOptionPane.showMessageDialog(null,
                            cmbFatura.getSelectedItem() +
                                    " faturası ödendi!");
                    new AnaMenu(banka, musteri).setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Bakiye yetersiz!");
                }
            }
        });

        btnGeri.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AnaMenu(banka, musteri).setVisible(true);
                dispose();
            }
        });
    }
}
