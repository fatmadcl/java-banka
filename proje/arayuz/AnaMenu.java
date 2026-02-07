package proje.arayuz;

import proje.Banka;
import proje.Musteri;

import javax.swing.*;

public class AnaMenu extends JFrame {

    public AnaMenu(Banka banka, Musteri musteri) {
        setTitle("Ana Menü");
        setSize(420, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblHosgeldin = new JLabel(
                "Hoş geldiniz, " + musteri.getAd() + " " + musteri.getSoyad());
        lblHosgeldin.setBounds(40, 20, 350, 25);
        add(lblHosgeldin);

        int y = 40;
        int h = 30;

        JButton btnHesaplar = new JButton("Hesaplarım");
        btnHesaplar.setBounds(80, y, 250, h);
        add(btnHesaplar);
        y += 35;

        JButton btnVarliklar = new JButton("Varlıklarım");
        btnVarliklar.setBounds(80, y, 250, h);
        add(btnVarliklar);
        y += 35;

        JButton btnKartlar = new JButton("Kartlarım");
        btnKartlar.setBounds(80, y, 250, h);
        add(btnKartlar);
        y += 35;

        JButton btnBakiye = new JButton("Bakiye Görüntüle");
        btnBakiye.setBounds(80, y, 250, h);
        add(btnBakiye);
        y += 35;

        JButton btnParaGonder = new JButton("Para Gönder");
        btnParaGonder.setBounds(80, y, 250, h);
        add(btnParaGonder);
        y += 35;

        JButton btnKredi = new JButton("Kredi İşlemleri");
        btnKredi.setBounds(80, y, 250, h);
        add(btnKredi);
        y += 35;

        JButton btnVergi = new JButton("Vergi Öde");
        btnVergi.setBounds(80, y, 250, h);
        add(btnVergi);
        y += 35;

        JButton btnDoviz = new JButton("Döviz Kurları");
        btnDoviz.setBounds(80, y, 250, h);
        add(btnDoviz);
        y += 35;

        JButton btnFatura = new JButton("Fatura Öde");
        btnFatura.setBounds(80, y, 250, h);
        add(btnFatura);
        y += 35;

        JButton btnBorcOde = new JButton("Borç Öde");
        btnBorcOde.setBounds(80, y, 250, h);
        add(btnBorcOde);
        y += 50;

        JButton btnCikis = new JButton("Çıkış Yap");
        btnCikis.setBounds(80, y, 250, h);
        add(btnCikis);



        btnHesaplar.addActionListener(e -> {
            new HesaplarimEkrani(banka, musteri).setVisible(true);
            dispose();
        });

        btnVarliklar.addActionListener(e -> {
            new VarliklarimEkrani(banka, musteri).setVisible(true);
            dispose();
        });

        btnKartlar.addActionListener(e -> {
            new KartlarimEkrani(banka, musteri).setVisible(true);
            dispose();
        });

        btnBakiye.addActionListener(e -> {
            new BakiyeEkrani(banka, musteri).setVisible(true);
            dispose();
        });

        btnParaGonder.addActionListener(e -> {
            new ParaGonderEkrani(banka, musteri).setVisible(true);
            dispose();
        });

        btnKredi.addActionListener(e -> {
            new KrediEkrani(banka, musteri).setVisible(true);
            dispose();
        });

        btnVergi.addActionListener(e -> {
            new VergiOdeEkrani(banka, musteri).setVisible(true);
            dispose();
        });

        btnDoviz.addActionListener(e -> {
            new DovizKuruEkrani(banka, musteri).setVisible(true);
            dispose();
        });

        btnFatura.addActionListener(e -> {
            new FaturaEkrani(banka, musteri).setVisible(true);
            dispose();
        });

        btnCikis.addActionListener(e -> {
            new GirisEkrani(banka).setVisible(true);
            dispose();
        });

        btnBorcOde.addActionListener(e -> {
        new BorcOdemeEkrani(banka, musteri).setVisible(true);
        dispose();
        });

    }
}
