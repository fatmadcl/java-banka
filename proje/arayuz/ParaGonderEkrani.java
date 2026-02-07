package proje.arayuz;

import proje.Banka;
import proje.Musteri;
import proje.Hesap;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ParaGonderEkrani extends JFrame {

    private JTextField txtIban;
    private JTextField txtTutar;

    public ParaGonderEkrani(Banka banka, Musteri musteri) {
        setTitle("Para Gönder");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblIban = new JLabel("Alıcı IBAN:");
        lblIban.setBounds(40, 50, 100, 25);
        add(lblIban);

        txtIban = new JTextField();
        txtIban.setBounds(150, 50, 180, 25);
        add(txtIban);

        JLabel lblTutar = new JLabel("Tutar:");
        lblTutar.setBounds(40, 90, 100, 25);
        add(lblTutar);

        txtTutar = new JTextField();
        txtTutar.setBounds(150, 90, 180, 25);
        add(txtTutar);

        JButton btnGonder = new JButton("Gönder");
        btnGonder.setBounds(70, 150, 110, 30);
        add(btnGonder);

        JButton btnIptal = new JButton("İptal");
        btnIptal.setBounds(200, 150, 110, 30);
        add(btnIptal);


        btnGonder.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String aliciIban = txtIban.getText();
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

                Hesap gonderen = null;
                for (Hesap h : musteri.getHesaplar()) {
                    gonderen = h;
                    break;
                }

                if (gonderen == null) {
                    JOptionPane.showMessageDialog(null,
                            "Gönderen hesabı bulunamadı!");
                    return;
                }

                Hesap alici = null;
                for (Musteri m : banka.getMusteriler()) {
                    for (Hesap h : m.getHesaplar()) {
                        if (h.getIban().equals(aliciIban)) {
                            alici = h;
                            break;
                        }
                    }
                }

                if (alici == null) {
                    JOptionPane.showMessageDialog(null,
                            "Alıcı IBAN bulunamadı!");
                    return;
                }

                if (!gonderen.paraCek(tutar)) {
                    JOptionPane.showMessageDialog(null,
                            "Bakiye yetersiz!");
                    return;
                }

                alici.paraYatir(tutar);

                JOptionPane.showMessageDialog(null,
                        "Para transferi başarılı!");

                new AnaMenu(banka, musteri).setVisible(true);
                dispose();
            }
        });

        btnIptal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AnaMenu(banka, musteri).setVisible(true);
                dispose();
            }
        });
    }
}
