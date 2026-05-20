package habitracker;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class AnaEkran extends JFrame {
    private CardLayout kartDuzenleyici;
    private JPanel icerikPaneli;

    // Yapıcı metot
    public AnaEkran() {
        setTitle("Habitracker - Yönetim");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Habitracker.BgBase);

        // Sol menü
        JPanel yanMenu = new JPanel();
        yanMenu.setLayout(new BoxLayout(yanMenu, BoxLayout.Y_AXIS));
        yanMenu.setBackground(Habitracker.BgSidebar);
        yanMenu.setPreferredSize(new Dimension(240, getHeight()));
        yanMenu.setBorder(new MatteBorder(0, 0, 0, 1, Habitracker.BorderColor));

        // Logo alanı
        JLabel logo = new JLabel("habitracker.");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setForeground(Habitracker.TextPrimary);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        logo.setBorder(new EmptyBorder(35, 10, 45, 10));
        yanMenu.add(logo);

        // Kart düzeni
        kartDuzenleyici = new CardLayout();
        icerikPaneli = new JPanel(kartDuzenleyici);
        icerikPaneli.setBackground(Habitracker.BgBase);

        // Sayfaları ekle
        icerikPaneli.add(sayfaOlustur("Akademi", "DGS Denemesi", "İşletim Raporu"), "Akademi");
        icerikPaneli.add(sayfaOlustur("Kariyer", "CV Güncellemesi", "Staj Başvurusu"), "Kariyer");
        icerikPaneli.add(sayfaOlustur("Hayat", "Arayüz Tasarımı", "İngilizce Pratiği"), "Hayat");

        // Menü butonları
        yanMenu.add(butonOlustur("Akademi"));
        yanMenu.add(Box.createRigidArea(new Dimension(0, 10)));
        yanMenu.add(butonOlustur("Kariyer"));
        yanMenu.add(Box.createRigidArea(new Dimension(0, 10)));
        yanMenu.add(butonOlustur("Hayat"));

        // Ekrana yerleştir
        add(yanMenu, BorderLayout.WEST);
        add(icerikPaneli, BorderLayout.CENTER);
    }

    // Buton oluşturucu
    private JButton butonOlustur(String sayfaAdi) {
        JButton btn = new JButton(sayfaAdi);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Habitracker.TextSecondary);
        btn.setBackground(Habitracker.BgSidebar);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(200, 45));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Tıklama olayı
        btn.addActionListener(e -> kartDuzenleyici.show(icerikPaneli, sayfaAdi));
        return btn;
    }

    // Sayfa oluşturucu
    private JPanel sayfaOlustur(String baslik, String hedef1, String hedef2) {
        JPanel anaPanel = new JPanel(new BorderLayout(0, 20));
        anaPanel.setBackground(Habitracker.BgBase);
        anaPanel.setBorder(new EmptyBorder(40, 50, 40, 50));

        // Üst panel
        JPanel ustPanel = new JPanel(new BorderLayout(20, 0));
        ustPanel.setBackground(Habitracker.BgBase);
        
        // Başlık etiketi
        JLabel baslikLbl = new JLabel(baslik);
        baslikLbl.setFont(new Font("Segoe UI", Font.BOLD, 32));
        baslikLbl.setForeground(Habitracker.TextPrimary);
        ustPanel.add(baslikLbl, BorderLayout.CENTER);
        
        // Grafik paneli
        KategoriGrafikPaneli grafik = new KategoriGrafikPaneli(45);
        grafik.setPreferredSize(new Dimension(100, 100));
        ustPanel.add(grafik, BorderLayout.EAST);
        anaPanel.add(ustPanel, BorderLayout.NORTH);

        // Liste alanı
        JPanel listePaneli = new JPanel();
        listePaneli.setLayout(new BoxLayout(listePaneli, BoxLayout.Y_AXIS));
        listePaneli.setBackground(Habitracker.BgBase);

        // Hedef kartları
        listePaneli.add(kartOlustur(hedef1, "Kritik", 75, Habitracker.PriorityHigh));
        listePaneli.add(Box.createRigidArea(new Dimension(0, 12)));
        listePaneli.add(kartOlustur(hedef2, "Normal", 0, Habitracker.PriorityMed));

        // Kaydırma çubuğu
        JScrollPane scroll = new JScrollPane(listePaneli);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUI(new CustomScrollBarUI());
        
        anaPanel.add(scroll, BorderLayout.CENTER);
        
        // Ekleme alanı
        anaPanel.add(altPanelOlustur(), BorderLayout.SOUTH);

        return anaPanel;
    }

    // Alt panel
    private JPanel altPanelOlustur() {
        JPanel altPanel = new JPanel(new BorderLayout(15, 0));
        altPanel.setBackground(Habitracker.BgBase);
        altPanel.setBorder(new EmptyBorder(15, 0, 0, 0));

        // Metin girişi
        JTextField veriGirisi = new JTextField();
        veriGirisi.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        veriGirisi.setBackground(Habitracker.BgBase);
        veriGirisi.setForeground(Habitracker.TextPrimary);
        veriGirisi.setCaretColor(Habitracker.Accent);
        veriGirisi.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 1, 0, Habitracker.BorderColor),
            new EmptyBorder(10, 10, 10, 10)
        ));

        // Sağ grup
        JPanel sagGiris = new JPanel(new BorderLayout(15, 0));
        sagGiris.setBackground(Habitracker.BgBase);

        // Öncelik seçimi
        String[] oncelikler = {"Kritik", "Normal", "Düşük"};
        JComboBox<String> oncelikCombo = new JComboBox<>(oncelikler);
        oncelikCombo.setBackground(Habitracker.BgElevated);
        oncelikCombo.setForeground(Habitracker.TextPrimary);
        oncelikCombo.setFont(new Font("Segoe UI", Font.BOLD, 13));

        // Ekle butonu
        JButton ekleBtn = new JButton("Hedef Ekle");
        ekleBtn.setBackground(Habitracker.Accent);
        ekleBtn.setForeground(Color.WHITE);
        ekleBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        ekleBtn.setFocusPainted(false);
        ekleBtn.setBorder(new EmptyBorder(10, 25, 10, 25));
        ekleBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Sahte işlem
        ekleBtn.addActionListener(e -> veriGirisi.setText(""));

        sagGiris.add(oncelikCombo, BorderLayout.WEST);
        sagGiris.add(ekleBtn, BorderLayout.EAST);

        altPanel.add(veriGirisi, BorderLayout.CENTER);
        altPanel.add(sagGiris, BorderLayout.EAST);

        return altPanel;
    }

    // Kart oluşturucu
    private JPanel kartOlustur(String isim, String oncelik, int yuzde, Color renk) {
        JPanel kart = new JPanel(new BorderLayout(15, 0));
        kart.setBackground(Habitracker.BgElevated);
        kart.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        kart.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 4, 1, 1, renk), new EmptyBorder(12, 15, 12, 15)
        ));

        // İsim etiketi
        JLabel isimLbl = new JLabel(isim);
        isimLbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        isimLbl.setForeground(Habitracker.TextPrimary);
        kart.add(isimLbl, BorderLayout.CENTER);

        // Sağ panel
        JPanel sagPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        sagPanel.setBackground(Habitracker.BgElevated);

        // Yüzde etiketi
        JLabel yuzdeLbl = new JLabel("%" + yuzde);
        yuzdeLbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        yuzdeLbl.setForeground(Habitracker.TextSecondary);
        sagPanel.add(yuzdeLbl);

        // Yönet butonu
        JButton yonetBtn = new JButton("Yönet");
        yonetBtn.setBackground(Habitracker.BgElevated);
        yonetBtn.setForeground(Habitracker.Accent);
        yonetBtn.setBorder(new MatteBorder(1, 1, 1, 1, Habitracker.BorderColor));
        yonetBtn.setFocusPainted(false);
        yonetBtn.setPreferredSize(new Dimension(75, 32));
        
        // Ekranı açar
        yonetBtn.addActionListener(e -> new HedefDetayEkrani(isim, yuzde).setVisible(true));
        
        sagPanel.add(yonetBtn);
        kart.add(sagPanel, BorderLayout.EAST);
        return kart;
    }
}