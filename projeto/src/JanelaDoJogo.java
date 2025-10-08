import javax.swing.*;
import java.awt.Color;

public class JanelaDoJogo extends JFrame {
    PainelDoJogo painel;

    public JanelaDoJogo(){
        painel = new PainelDoJogo();
        this.add(painel);
        this.setTitle("Ping Pong");
        this.setResizable(false);
        this.setBackground(java.awt.Color.black);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
}
