package proje.arayuz;

import proje.Banka;
import proje.Musteri;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GirisEkrani extends JFrame {

    private JTextField txtTc;
    private JPasswordField txtSifre;
    private JButton btnGiris;
    private JButton btnKayit;

    public GirisEkrani(Banka banka) {


        setTitle("Banka Uygulaması - Giriş");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTc = new JLabel("TC:");
        lblTc.setBounds(40, 40, 80, 25);
        add(lblTc);

        txtTc = new JTextField();
        txtTc.setBounds(120, 40, 150, 25);
        add(txtTc);

        JLabel lblSifre = new JLabel("Şifre:");
        lblSifre.setBounds(40, 80, 80, 25);
        add(lblSifre);

        txtSifre = new JPasswordField();
        txtSifre.setBounds(120, 80, 150, 25);
        add(txtSifre);

        btnGiris = new JButton("Giriş Yap");
        btnGiris.setBounds(40, 130, 110, 30);
        add(btnGiris);

        btnKayit = new JButton("Kayıt Ol");
        btnKayit.setBounds(160, 130, 110, 30);
        add(btnKayit);

        btnGiris.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                System.out.println("Girişteki müşteri sayısı: "
                        + banka.getMusteriler().size());

                String tc = txtTc.getText().trim();
                String sifre = new String(txtSifre.getPassword()).trim();

                Musteri girisYapan = banka.girisYap(tc, sifre);

                if (girisYapan != null) {
                    JOptionPane.showMessageDialog(null,
                            "Hoş geldiniz "
                                    + girisYapan.getAd() + " "
                                    + girisYapan.getSoyad());

                    new AnaMenu(banka, girisYapan).setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null,
                            "TC veya şifre hatalı!",
                            "Hata",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnKayit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new KayitEkrani(banka).setVisible(true);
                dispose();
            }
        });
    }
}
