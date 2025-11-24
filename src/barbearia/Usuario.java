package barbearia;

// Abstração: A classe é declarada como 'abstract', ou seja, ela é um modelo genérico
// e não pode ser instanciada diretamente, servindo de base para outras classes.
public abstract class Usuario {

    // Encapsulamento: Os atributos são 'private', protegendo o acesso direto a eles
    // de fora da classe.
    private String nome;
    private String email;
    private String senha;

    public Usuario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    // Abstração: Este é um metodo abstrato (sem corpo). Ele define um "contrato",
    // obrigando as classes filhas a implementarem sua própria versão deste comportamento.
    public abstract void exibirInformacoes();

    // Encapsulamento: Métodos públicos (Getters e Setters) que permitem o acesso controlado
    // aos atributos privados.
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}