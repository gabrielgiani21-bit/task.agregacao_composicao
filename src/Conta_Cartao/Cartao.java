package Conta_Cartao;

public class Cartao {

    private String numero;
    private double limite;

    public Cartao(String numero, double limite) {
        this.numero = numero;
        this.limite = limite;
    }

    public String getNumero() {
        return numero;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    @Override
    public String toString() {
        return "Cartao: " + numero + " | Limite: R$ " + limite;
    }
}