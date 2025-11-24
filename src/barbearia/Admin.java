package barbearia;

// HERANÇA: Admin herda de Usuario
public class Admin extends Usuario {

    private int id_admin;

    public Admin(String nome, int id_admin, String email, String senha) {
        super(nome, email, senha);
        this.id_admin = id_admin;
    }

    // POLIMORFISMO (SOBRESCRITA): metodo redefine o comportamento da superclasse
    @Override
    public void exibirInformacoes() {
        System.out.println("--- Informações do Administrador ---");
        System.out.println("Nome: " + this.getNome());
        System.out.println("Email: " + this.getEmail());
        System.out.println("ID Admin: " + this.id_admin);
    }

    public void inserir_cliente() {
        System.out.println("Administrador: Inserindo novo cliente...");
    }

    public void deletar_cliente() {
        System.out.println("Administrador: Deletando cliente...");
    }

    public void deletar_barbeiro() {
        System.out.println("Administrador: Deletando barbeiro...");
    }

    public void alterar_preco() {
        System.out.println("Administrador: Alterando preço de um serviço...");
    }

    public void ver_clientes() {
        System.out.println("Administrador: Exibindo lista de clientes...");
    }

    public void ver_barbeiro() {
        System.out.println("Administrador: Exibindo lista de barbeiros...");
    }
}