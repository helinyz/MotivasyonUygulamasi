
import javax.swing.*;

public class AnaPencere extends JFrame {
    public AnaPencere() {
        setTitle("Günlük Destek ve Motivasyon");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        JLabel baslik = new JLabel("🌞 Hoş geldin! Bugünün nasıl geçiyor?");
        baslik.setHorizontalAlignment(SwingConstants.CENTER);

        add(baslik); 
    }
}
