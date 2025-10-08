import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class PainelDoJogo extends JPanel implements Runnable {
    static final int LARGURA_JOGO = 1000;
    static final int ALTURA_JOGO = (int)(LARGURA_JOGO* (0.555));
    static final Dimension TAMANHO_TELA = new Dimension(LARGURA_JOGO, ALTURA_JOGO);

    Thread threadDoJogo;
    Image imagem;
    Graphics graficos;
    Raquete raquete1, raquete2;
    Bola bola;
    private Image imagemFundo;
    Placar placar;

    public PainelDoJogo(){
        this.setFocusable(true);
        this.addKeyListener(new AdaptadorDeTeclado());
        this.setPreferredSize(TAMANHO_TELA);

        carregarImagemFundo();
        novaRaquete();
        novaBola();
        carregarFonte();
        placar = new Placar(LARGURA_JOGO, ALTURA_JOGO, fontePlacar);

        threadDoJogo = new Thread(this);
        threadDoJogo.start();
    }


    private void carregarImagemFundo(){
        try{
            imagemFundo = ImageIO.read(getClass().getResourceAsStream("recursos/pingpong.png"));
        } catch (IOException e){
            System.out.println("Erro ao carregar a imagem de fundo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void novaRaquete(){
        raquete1 = new Raquete(0, (ALTURA_JOGO/2)-50, 20, 100, 1, Color.red);
        raquete2 = new Raquete(LARGURA_JOGO - 20, (ALTURA_JOGO/2) - 50, 20, 100, 2, Color.blue);
    }

    public void run(){
        long ultimoTempo = System.nanoTime();
        double quantidadeDeTicks = 60.0;
        double ns = 1000000000 / quantidadeDeTicks;
        double delta = 0;

        while(true){
            long agora = System.nanoTime();
            delta += (agora - ultimoTempo) / ns;
            ultimoTempo = agora;
            if(delta >= 1){
                mover();
                verificarColisao();
                repaint();
                delta--;
            }
        }
    }

    public void mover(){
        raquete1.mover();
        raquete2.mover();
        bola.mover();
    }

    public void verificarColisao(){
        if(bola.intersects(raquete1)){
            bola.velocidadeX = Math.abs(bola.velocidadeX);
        }
        if(bola.intersects(raquete2) && bola.velocidadeX > 0){
            bola.velocidadeX = -Math.abs(bola.velocidadeX);
        }
        if(bola.y <= 0 || bola.y >= ALTURA_JOGO - bola.height){
            bola.velocidadeY = -bola.velocidadeY;
        }

        if(bola.x <= 0){
            placar.jogador2++;
            if(placar.jogador2 < 5){
                novaRaquete();
                novaBola();
            }
        }
        if(bola.x >= LARGURA_JOGO - bola.width){
            placar.jogador1++;
            if(placar.jogador1 < 5){
                novaRaquete();
                novaBola();
            }
        }
        verificarVitoria();
    }

    public void novaBola(){
        bola = new Bola(LARGURA_JOGO/2-10, ALTURA_JOGO/2-10, 20, 20);
    }

    public void verificarVitoria(){
        if(placar.jogador1 >= 6 || placar.jogador2 >= 6){
            exibirMenuVitoria();
        }
    }

    public void exibirMenuVitoria(){
        String vitoria = (placar.jogador1 >=6) ? "Jogador 1 VENCEU!" : "Jogador 2 VENCEU!";
        JOptionPane.showMessageDialog(this, vitoria, "Fim De Jogo", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);

    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        if(imagemFundo != null){
            g.drawImage(imagemFundo, 0, 0, LARGURA_JOGO, ALTURA_JOGO, this);
        } else{
            g.setColor(Color.black);
            g.fillRect(0, 0, getWidth(), getHeight());
        }
        desenhar(g);
    }

    public void desenhar(Graphics g){
        raquete1.desenhar(g);
        raquete2.desenhar(g);
        bola.desenhar(g);
        placar.desenhar(g);
    }

    public class AdaptadorDeTeclado extends KeyAdapter{
        @Override
        public void keyPressed(KeyEvent e){
            raquete1.teclaPressionada(e);
            raquete2.teclaPressionada(e);
        }

        @Override
        public void keyReleased(KeyEvent e){
            raquete1.teclaLiberada(e);
            raquete2.teclaLiberada(e);
        }
    }

    private Font fontePlacar;

    private void carregarFonte(){
        try{
            fontePlacar = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream("/recursos/Minecraft.ttf"));
            fontePlacar = fontePlacar.deriveFont(Font.BOLD, 60);
        } catch(FontFormatException | IOException e){
            System.out.println("Erro ao carregar a fonte: " + e.getMessage());
            fontePlacar = new Font("Consolas", Font.BOLD, 60);
        }
    }
}
