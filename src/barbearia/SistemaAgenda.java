package barbearia;

public class SistemaAgenda implements Agenda {
    @Override
    public void marcar_horario() {
        System.out.println("Sistema: Marcando um horário.");
    }

    @Override
    public void desmarcar_horario() {
        System.out.println("Sistema: Desmarcando o horário.");
    }

    @Override
    public void ver_agenda() {
        System.out.println("Sistema: Exibindo a agenda completa.");
    }

    public void marcar_horario(Cliente cliente, String dataHora) {
        System.out.println("Sistema: Horário marcado!");
        System.out.println("Cliente: " +cliente.getNome());
        System.out.println("Data: " +dataHora);
    }

    public void marcar_horario(Cliente cliente, Barbeiro barbeiro, String dataHora) {
        System.out.println("Sistema: Horário marcado!");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Barbeiro: " + barbeiro.getNome());
        System.out.println("Data: " + dataHora);
    }
}

