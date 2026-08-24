package Jogo_Placar;

public class Placar {

    private int pontosJogador1;
    private int pontosJogador2;

    public Placar() {
        this.pontosJogador1 = 0;
        this.pontosJogador2 = 0;
    }

    public int getPontosJogador1() {
        return pontosJogador1;
    }

    public int getPontosJogador2() {
        return pontosJogador2;
    }

    public void pontuarJogador1() {
        this.pontosJogador1 = this.pontosJogador1 + 1;
    }

    public void pontuarJogador2() {
        this.pontosJogador2 = this.pontosJogador2 + 1;
    }

    @Override
    public String toString() {
        return "Placar: " + pontosJogador1 + " x " + pontosJogador2;
    }
}