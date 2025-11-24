package barbearia;

// HERANÇA: Barbeiro herda de Usuario
// ABSTRAÇÃO: Barbeiro é obrigado a implementar os metodos da interface Agenda
public class Barbeiro extends Usuario implements Agenda {

    // ENCAPSULAMENTO: atributo privado
    private int id_barbeiro;
    private boolean ativo;
    private double preco;
    private int contato;

    // HERANÇA: chamada ao construtor da superclasse
    public Barbeiro(String nome, String email, String senha, int id_barbeiro, double preco, int contato) {
        super(nome, email, senha);
        this.id_barbeiro = id_barbeiro;
        this.ativo = true;
        this.preco = preco;
        this.contato = contato;
    }

    // POLIMORFISMO (SOBRESCRITA): redefinição do metodo da superclasse Usuario
    @Override
    public void exibirInformacoes() {
        System.out.println("--- Informações do Barbeiro ---");
        System.out.println("Nome: " + this.getNome());
        System.out.println("Email: " + this.getEmail());
        System.out.println("ID Barbeiro: " + this.id_barbeiro);
        System.out.println("Preço: R$" + this.preco);
    }

    public void inserir_cliente() {
        System.out.println("Barbeiro: Inserindo novo cliente na sua lista...");
    }

    public void alterar_preco() {
        System.out.println("Barbeiro: Alterando o preço dos seus serviços...");
    }

    public void ver_clientes() {
        System.out.println("Barbeiro: Exibindo a sua lista de clientes...");
    }

    // POLIMORFISMO (SOBRESCRITA): metodo da interface Agenda implementado
    @Override
    public void marcar_horario() {
        System.out.println("Barbeiro: Marcando novo horário na agenda...");
    }

    // POLIMORFISMO (SOBRESCRITA)
    @Override
    public void desmarcar_horario() {
        System.out.println("Barbeiro: Desmarcando um horário na agenda...");
    }

    @Override
    public void ver_agenda() {
        System.out.println("Barbeiro: Exibindo sua agenda de horários...");
    }
}