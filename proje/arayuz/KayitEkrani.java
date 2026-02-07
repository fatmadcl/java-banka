package proje.arayuz;

import proje.Banka;
import proje.Musteri;
import proje.VadesizHesap;
import proje.Islemler;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.UUID;

public class KayitEkrani extends JFrame {

    private JTextField txtTc;
    private JTextField txtAd;
    private JTextField txtSoyad;
    private JPasswordField txtSifre;

    private JButton btnKaydol;
    private JButton btnIptal;

    public KayitEkrani(Banka banka) {
        setTitle("Yeni Müşteri Kaydı");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTc = new JLabel("TC:");
        lblTc.setBounds(40, 40, 100, 25);
        add(lblTc);

        txtTc = new JTextField();
        txtTc.setBounds(150, 40, 180, 25);
        add(txtTc);

        JLabel lblAd = new JLabel("Ad:");
        lblAd.setBounds(40, 80, 100, 25);
        add(lblAd);

        txtAd = new JTextField();
        txtAd.setBounds(150, 80, 180, 25);
        add(txtAd);

        JLabel lblSoyad = new JLabel("Soyad:");
        lblSoyad.setBounds(40, 120, 100, 25);
        add(lblSoyad);

        txtSoyad = new JTextField();
        txtSoyad.setBounds(150, 120, 180, 25);
        add(txtSoyad);

        JLabel lblSifre = new JLabel("Şifre:");
        lblSifre.setBounds(40, 160, 100, 25);
        add(lblSifre);

        txtSifre = new JPasswordField();
        txtSifre.setBounds(150, 160, 180, 25);
        add(txtSifre);

        btnKaydol = new JButton("Kaydol");
        btnKaydol.setBounds(70, 230, 110, 30);
        add(btnKaydol);

        btnIptal = new JButton("İptal");
        btnIptal.setBounds(200, 230, 110, 30);
        add(btnIptal);

        btnKaydol.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String tc = txtTc.getText().trim();
                String ad = txtAd.getText().trim();
                String soyad = txtSoyad.getText().trim();
                String sifre = new String(txtSifre.getPassword()).trim();

                if (tc.isEmpty() || ad.isEmpty() || soyad.isEmpty() || sifre.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Tüm alanları doldurunuz!",
                            "Uyarı",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }


                if (banka.musteriVarMi(tc)) {
                    JOptionPane.showMessageDialog(null,
                            "Bu TC ile kayıtlı müşteri zaten var!");
                    return;
                }

                Musteri m = new Musteri(tc, ad, soyad, sifre);

                String iban = "TR" + UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

                VadesizHesap hesap = new VadesizHesap(iban, 0);
                m.hesapEkle(hesap);

                banka.musteriEkle(m);

                Islemler.musteriDosyayaKaydet(m);

                JOptionPane.showMessageDialog(null,
                        "Kayıt başarılı!\nIBAN: " + iban);

                new GirisEkrani(banka).setVisible(true);
                dispose();
            }
        });

        btnIptal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new GirisEkrani(banka).setVisible(true);
                dispose();
            }
        });
    }

}
