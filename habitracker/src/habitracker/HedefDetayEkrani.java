package habitracker;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;

public class HedefDetayEkrani extends JFrame {
    
    // Yapıcı metot
    public HedefDetayEkrani(String baslik, int yuzde) {
        setTitle("Hedef İncelemesi");
        setSize(550, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Kapatma işlemi
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(Habitracker.BgBase);

        // Üst panel
        JPanel ustPanel = new JPanel(new BorderLayout(20, 0));
        ustPanel.setBackground(Habitracker.BgElevated);
        ustPanel.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        // Başlık alanı
        JTextArea baslikArea = new JTextArea(baslik);
        baslikArea.setFont(new Font("Segoe UI", Font.BOLD, 20));
        baslikArea.setForeground(Habitracker.TextPrimary);
        baslikArea.setBackground(Habitracker.BgElevated);
        baslikArea.setLineWrap(true);
        baslikArea.setEditable(false);
        ustPanel.add(baslikArea, BorderLayout.CENTER);

        // Grafik alanı
        KategoriGrafikPaneli detayGrafik = new KategoriGrafikPaneli(yuzde);
        detayGrafik.setPreferredSize(new Dimension(80, 80));
        ustPanel.add(detayGrafik, BorderLayout.EAST);
        add(ustPanel, BorderLayout.NORTH);

        // Orta panel
        JPanel ortaPanel = new JPanel();
        ortaPanel.setLayout(new BoxLayout(ortaPanel, BoxLayout.Y_AXIS));
        ortaPanel.setBackground(Habitracker.BgBase);
        ortaPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        // Liste başlığı
        JLabel lblChecklist = new JLabel("İşlem Adımları");
        lblChecklist.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblChecklist.setForeground(Habitracker.TextSecondary);
        ortaPanel.add(lblChecklist);
        ortaPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Örnek adımlar
        ortaPanel.add(sahteAdimOlustur("Gerekli araştırmalar", true));
        ortaPanel.add(sahteAdimOlustur("Taslak oluşturma", true));
        ortaPanel.add(sahteAdimOlustur("Son kontroller", false));
        ortaPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        // Notlar başlığı
        JLabel lblNotlar = new JLabel("Sistem Notları");
        lblNotlar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblNotlar.setForeground(Habitracker.TextSecondary);
        ortaPanel.add(lblNotlar);
        ortaPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Not alanı
        JTextArea notAlani = new JTextArea("Sistem notları.");
        notAlani.setFont(new Font("Consolas", Font.PLAIN, 14));
        notAlani.setBackground(Habitracker.BgElevated);
        notAlani.setForeground(Habitracker.TextPrimary);
        notAlani.setBorder(new MatteBorder(1, 1, 1, 1, Habitracker.BorderColor));
        ortaPanel.add(notAlani);

        add(ortaPanel, BorderLayout.CENTER);

        // Alt panel
        JPanel altButtonPaneli = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        altButtonPaneli.setBackground(Habitracker.BgBase);
        altButtonPaneli.setBorder(new EmptyBorder(10, 30, 20, 30));

        // Kaydet butonu
        JButton kaydetButonu = new JButton("Değişiklikleri Kaydet");
        kaydetButonu.setBackground(Habitracker.Accent);
        kaydetButonu.setForeground(Color.WHITE);
        kaydetButonu.setFont(new Font("Segoe UI", Font.BOLD, 13));
        kaydetButonu.setFocusPainted(false);
        kaydetButonu.setBorder(new EmptyBorder(12, 25, 12, 25));
        
        // Çıkış işlemi
        kaydetButonu.addActionListener(e -> dispose());
        
        altButtonPaneli.add(kaydetButonu);
        add(altButtonPaneli, BorderLayout.SOUTH);
    }

    // Seçenek oluşturucu
    private JPanel sahteAdimOlustur(String metin, boolean seciliMi) {
        JPanel pnl = new JPanel(new BorderLayout(10, 0));
        pnl.setBackground(Habitracker.BgBase);
        pnl.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        JCheckBox cb = new JCheckBox(metin, seciliMi);
        cb.setBackground(Habitracker.BgBase);
        cb.setForeground(Habitracker.TextPrimary);
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        pnl.add(cb, BorderLayout.CENTER);
        return pnl;
    }
}