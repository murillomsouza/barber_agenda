package barbearia;

// HERANÇA: Cliente herda de Usuario
// ABSTRAÇÃO: Cliente implementa a interface Agenda
public class Cliente extends Usuario implements Agenda {

	// ENCAPSULAMENTO: atributo privado
	private int ano_nascimento;
	private int id_cliente;
	private boolean ativo;
	private int contato;

	// HERANÇA: chamada ao construtor da superclasse
	public Cliente(String nome, String email, String senha, int id_cliente, int ano_nascimento, int contato) {
		super(nome, email, senha);
		this.id_cliente = id_cliente;
		this.ano_nascimento = ano_nascimento;
		this.contato = contato;
		this.ativo = true;
	}

	// POLIMORFISMO (SOBRESCRITA): redefinição do método herdado
	@Override
	public void exibirInformacoes() {
		System.out.println("--- Informações do Cliente ---");
		System.out.println("Nome: " + this.getNome());
		System.out.println("Email: " + this.getEmail());
		System.out.println("ID Cliente: " + this.id_cliente);
	}

	public void ver_barbeiros() {
		System.out.println("Cliente: Exibindo a lista de barbeiros disponíveis...");
	}

	// POLIMORFISMO (SOBRESCRITA): implementação do metodo da interface
	@Override
	public void marcar_horario() {
		System.out.println("Cliente: Solicitando a marcação de um novo horário...");
	}

	@Override
	public void desmarcar_horario() {
		System.out.println("Cliente: Solicitando o cancelamento de um horário...");
	}

	// POLIMORFISMO (SOBRESCRITA)
	@Override
	public void ver_agenda() {
		System.out.println("Cliente: Verificando seus horários agendados...");
	}
}