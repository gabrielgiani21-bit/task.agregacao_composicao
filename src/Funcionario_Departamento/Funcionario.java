package Funcionario_Departamento;

public class Funcionario {

    private String nome;
    private String cargo;
    private Departamento departamento;

    public Funcionario(String nome, String cargo, Departamento departamento) {
        this.nome = nome;
        this.cargo = cargo;
        this.departamento = departamento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void transferir(Departamento novoDepartamento) {
        this.departamento = novoDepartamento;
    }

    @Override
    public String toString() {
        return "Funcionario: " + nome + " | Cargo: " + cargo + " | " + departamento;
    }
}