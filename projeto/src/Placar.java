import java.awt.*;
public class Placar {
    static int LARGURA_JOGO;
    static int ALTURA_JOGO;
    int jogador1;
    int jogador2;

    private Font fonte;

    public Placar(int larguraJogo, int alturaJogo, Font fonte){
        Placar.LARGURA_JOGO = larguraJogo;
        Placar.ALTURA_JOGO = alturaJogo;
        jogador1 = 0;
        jogador2 = 0;
        this.fonte = fonte;
    }

    public void desenhar(Graphics g){
        g.setColor(Color.white);
        g.setFont(fonte);
        g.drawLine(LARGURA_JOGO/2,0,LARGURA_JOGO/2,ALTURA_JOGO);
        g.drawString(String.valueOf(jogador1),(LARGURA_JOGO/2)-85,50);
        g.drawString(String.valueOf(jogador2),(LARGURA_JOGO/2)+55,50);
    }
}
