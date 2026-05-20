package habitracker;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;

public class Habitracker {
    // Tema renkleri
    public static final Color BgSidebar = new Color(20, 20, 22);
    public static final Color BgBase = new Color(28, 28, 30);
    public static final Color BgElevated = new Color(40, 40, 42);
    public static final Color Accent = new Color(88, 86, 214);
    public static final Color TextPrimary = new Color(242, 242, 247);
    public static final Color TextSecondary = new Color(142, 142, 147);
    public static final Color BorderColor = new Color(58, 58, 60);
    
    // Öncelik renkleri
    public static final Color PriorityHigh = new Color(255, 69, 58);
    public static final Color PriorityMed = new Color(255, 159, 10);
    public static final Color PriorityLow = new Color(10, 132, 255);

    // Ana metot
    public static void main(String[] args) {
        UIManager.put("OptionPane.background", BgBase);
        UIManager.put("Panel.background", BgBase);
        UIManager.put("OptionPane.messageForeground", TextPrimary);
        UIManager.put("Button.focus", new Color(0, 0, 0, 0));

        SwingUtilities.invokeLater(() -> {
            new AnaEkran().setVisible(true);
        });
    }
}

// Özel grafik
class KategoriGrafikPaneli extends JPanel {
    private int yuzde;
    
    // Yapıcı metot
    public KategoriGrafikPaneli(int yuzde) { 
        this.yuzde = yuzde; 
        setBackground(Habitracker.BgBase); 
        setOpaque(false); 
    }
    
    // Çizim metodu
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cap = Math.min(getWidth(), getHeight()) - 10;
        int x = (getWidth() - cap) / 2, y = (getHeight() - cap) / 2;
        
        g2d.setColor(Habitracker.BorderColor);
        g2d.fillArc(x, y, cap, cap, 0, 360);
        
        int aci = (int) Math.round((yuzde * 360.0) / 100.0);
        g2d.setColor(yuzde == 100 ? new Color(0, 255, 127) : Habitracker.Accent);
        g2d.fillArc(x, y, cap, cap, 90, -aci);
        
        int icKalinlik = 8;
        Container p = getParent();
        g2d.setColor(p != null ? p.getBackground() : Habitracker.BgBase);
        g2d.fillOval(x + icKalinlik, y + icKalinlik, cap - (icKalinlik * 2), cap - (icKalinlik * 2));
        
        g2d.setColor(Habitracker.TextPrimary);
        g2d.setFont(new Font("Segoe UI", Font.BOLD, cap / 3));
        String txt = yuzde + "%";
        FontMetrics fm = g2d.getFontMetrics();
        g2d.drawString(txt, (getWidth() - fm.stringWidth(txt)) / 2, (getHeight() - fm.getHeight()) / 2 + fm.getAscent() - 3);
    }
}

// Özel kaydırma
class CustomScrollBarUI extends BasicScrollBarUI {
    // Renk ayarı
    @Override
    protected void configureScrollBarColors() {
        this.thumbColor = Habitracker.BorderColor;
        this.trackColor = Habitracker.BgBase;
    }
    // Buton iptali
    @Override protected JButton createDecreaseButton(int o) { return createZeroButton(); }
    // Buton iptali
    @Override protected JButton createIncreaseButton(int o) { return createZeroButton(); }
    // Gizli buton
    private JButton createZeroButton() {
        JButton b = new JButton();
        b.setPreferredSize(new Dimension(0, 0));
        return b;
    }
}