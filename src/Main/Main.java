package Main;

import Conta_Cartao.Conta;
import Funcionario_Departamento.Departamento;
import Funcionario_Departamento.Funcionario;
import Jogo_Placar.Jogo;
import Livro_Editora.Editora;
import Livro_Editora.Livro;

public class Main {

    public static void main(String[] args) {

        // ---------- Exercicio 1 - Funcionario e Departamento (Agregacao) ----------
        System.out.println("=== Exercicio 1 - Funcionario e Departamento (Agregacao) ===");

        Departamento ti = new Departamento("Tecnologia da Informacao", "Bloco A");
        Departamento rh = new Departamento("Recursos Humanos", "Bloco B");

        Funcionario funcionario = new Funcionario("Gabriel", "Desenvolvedor", ti);
        System.out.println(funcionario);

        funcionario.transferir(rh);
        System.out.println("Depois da transferencia:");
        System.out.println(funcionario);

        // ---------- Exercicio 2 - Livro e Editora (Agregacao) ----------
        System.out.println();
        System.out.println("=== Exercicio 2 - Livro e Editora (Agregacao) ===");

        Editora editora = new Editora("Casa do Codigo", "Sao Paulo");

        Livro livro = new Livro("Java Basico", "Maria Silva", editora);
        System.out.println(livro);

        Editora outraEditora = new Editora("Novatec", "Rio de Janeiro");
        livro.setEditora(outraEditora);
        System.out.println("Depois de trocar a editora:");
        System.out.println(livro);

        // ---------- Exercicio 3 - Conta e Cartao (Composicao) ----------
        System.out.println();
        System.out.println("=== Exercicio 3 - Conta e Cartao (Composicao) ===");

        Conta conta = new Conta("Ana Souza", "0001", "1234 5678 9012", 1500.0);
        System.out.println(conta);

        conta.alterarLimite(3000.0);
        System.out.println("Depois de alterar o limite:");
        System.out.println(conta);

        // ---------- Exercicio 4 - Jogo e Placar (Composicao) ----------
        System.out.println();
        System.out.println("=== Exercicio 4 - Jogo e Placar (Composicao) ===");

        Jogo jogo = new Jogo("Gabriel", "Lucas");
        System.out.println(jogo);

        jogo.marcarPontoJogador1();
        jogo.marcarPontoJogador1();
        jogo.marcarPontoJogador2();

        System.out.println("Depois dos pontos:");
        System.out.println(jogo);
    }
}