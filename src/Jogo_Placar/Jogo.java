package Jogo_Placar;

public class Jogo {

    private String jogador1;
    private String jogador2;
    private Placar placar;

    public Jogo(String jogador1, String jogador2) {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.placar = new Placar();
    }

    public String getJogador1() {
        return jogador1;
    }

    public String getJogador2() {
        return jogador2;
    }

    public Placar getPlacar() {
        return placar;
    }

    public void marcarPontoJogador1() {
        placar.pontuarJogador1();
    }

    public void marcarPontoJogador2() {
        placar.pontuarJogador2();
    }

    @Override
    public String toString() {
        return "Jogo: " + jogador1 + " vs " + jogador2 + " | " + placar;
    }
}