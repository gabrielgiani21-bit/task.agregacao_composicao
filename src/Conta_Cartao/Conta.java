package Conta_Cartao;

public class Conta {

    private String titular;
    private String agencia;
    private Cartao cartao;

    public Conta(String titular, String agencia, String numeroCartao, double limite) {
        this.titular = titular;
        this.agencia = agencia;
        this.cartao = new Cartao(numeroCartao, limite);
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public Cartao getCartao() {
        return cartao;
    }

    public void alterarLimite(double novoLimite) {
        cartao.setLimite(novoLimite);
    }

    @Override
    public String toString() {
        return "Conta de " + titular + " | Agencia: " + agencia + " | " + cartao;
    }
}