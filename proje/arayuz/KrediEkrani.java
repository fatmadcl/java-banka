package proje.arayuz;

import proje.Banka;
import proje.Musteri;
import proje.Hesap;
import proje.Kredi;
import proje.Islemler;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class KrediEkrani extends JFrame {

    private JLabel lblLimit;
    private JLabel lblBorc;
    private JLabel lblKalan;

    private Kredi kredi;

    public KrediEkrani(Banka banka, Musteri musteri) {

        setTitle("Kredi İşlemleri");
        setSize(420, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);


        for (Hesap h : musteri.getHesaplar()) {
            if (h instanceof Kredi) {
                kredi = (Kredi) h;
                break;
            }
        }


        if (kredi == null) {

            JLabel lblBilgi = new JLabel("Kredi hesabınız yok.");
            lblBilgi.setBounds(40, 40, 300, 25);
            add(lblBilgi);

            JButton btnOlustur = new JButton("Kredi Hesabı Oluştur");
            btnOlustur.setBounds(80, 90, 250, 35);
            add(btnOlustur);

            JButton btnGeri = new JButton("Geri");
            btnGeri.setBounds(80, 140, 250, 35);
            add(btnGeri);

            btnOlustur.addActionListener(e -> {
                Islemler.krediHesabiOlustur(musteri);

                JOptionPane.showMessageDialog(
                        null,
                        "Kredi hesabı ve kredi kartı oluşturuldu!"
                );

                new KrediEkrani(banka, musteri).setVisible(true);
                dispose();
            });

            btnGeri.addActionListener(e -> {
                new AnaMenu(banka, musteri).setVisible(true);
                dispose();
            });

            return;
        }

        double kalanLimit = kredi.getKrediLimiti() - kredi.getBorc();

        lblLimit = new JLabel("Toplam Limit: " + kredi.getKrediLimiti());
        lblLimit.setBounds(40, 30, 300, 25);
        add(lblLimit);

        lblBorc = new JLabel("Mevcut Borç: " + kredi.getBorc());
        lblBorc.setBounds(40, 60, 300, 25);
        add(lblBorc);

        lblKalan = new JLabel("Kalan Limit: " + kalanLimit);
        lblKalan.setBounds(40, 90, 300, 25);
        add(lblKalan);

        JLabel lblCek = new JLabel("Nakit Avans:");
        lblCek.setBounds(40, 130, 100, 25);
        add(lblCek);

        JTextField txtCek = new JTextField();
        txtCek.setBounds(150, 130, 180, 25);
        add(txtCek);

        JButton btnCek = new JButton("Avans Çek");
        btnCek.setBounds(80, 165, 250, 30);
        add(btnCek);

        JButton btnGeri = new JButton("Geri");
        btnGeri.setBounds(80, 215, 250, 30);
        add(btnGeri);

        btnCek.addActionListener(e -> {

            double tutar;

            try {
                tutar = Double.parseDouble(txtCek.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Geçerli tutar giriniz!");
                return;
            }

            if (tutar <= 0 || tutar > kalanLimit) {
                JOptionPane.showMessageDialog(null, "Limit yetersiz!");
                return;
            }

            // borcu artır
            kredi.setBorc(kredi.getBorc() + tutar);

            // kredi dışı hesaplar
            List<Hesap> hedefler = new ArrayList<>();
            for (Hesap h : musteri.getHesaplar()) {
                if (!(h instanceof Kredi)) {
                    hedefler.add(h);
                }
            }

            if (hedefler.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Aktarılacak hesap yok!");
                return;
            }

            Hesap hedefHesap = (Hesap) JOptionPane.showInputDialog(
                    null,
                    "Paranın aktarılacağı hesabı seçin:",
                    "Hesap Seç",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    hedefler.toArray(),
                    hedefler.get(0)
            );

            if (hedefHesap == null) return;

            hedefHesap.paraYatir(tutar);

            JOptionPane.showMessageDialog(null, "Nakit avans çekildi!");

            new KrediEkrani(banka, musteri).setVisible(true);
            dispose();
        });

        btnGeri.addActionListener(e -> {
            new AnaMenu(banka, musteri).setVisible(true);
            dispose();
        });
    }
}
