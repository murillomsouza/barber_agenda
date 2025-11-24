package barbearia;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // ABSTRAÇÃO: SistemaAgenda representa o sistema sem expor implementação
        SistemaAgenda sistema =  new SistemaAgenda();
        Admin admin = new Admin("Admin Geral", 1, "admin@barbearia.com", "admin123");
        Barbeiro barbeiro = new Barbeiro("João Barbeiro", "joao@barbearia.com", "barbeiro123", 101, 50.0, 999998888);
        Cliente cliente = new Cliente("Carlos Cliente", "carlos@email.com", "cliente123", 201, 1990, 888887777);

        Scanner scanner = new Scanner(System.in);
        int perfil;

        System.out.println("### Bem-vindo ao Sistema da Barbearia ###");
        System.out.println("Login como: (1-Cliente, 2-Barbeiro, 3-Admin)");
        perfil = scanner.nextInt();

        switch (perfil) {

            case 1:
                System.out.println("\n--- Perfil de Cliente ---");
                System.out.println("O que deseja fazer?");
                System.out.println("Testando as funções do cliente:");
                cliente.ver_agenda();
                cliente.ver_barbeiros();
                cliente.marcar_horario();

                System.out.println("\n--- Sistema de Agendamento ---");
                System.out.println("Testando Marcar Horário (Cliente, Data):");
                sistema.marcar_horario(cliente, "25/11/2025 10:00");

                System.out.println("\nTestando Marcar Horário (Cliente, Barbeiro, Data):");
                sistema.marcar_horario(cliente, barbeiro, "26/11/2025 14:00");

                System.out.println("\nTestando Marcar Horário (sem parâmetros):");
                sistema.marcar_horario();

                System.out.println("\nVer Agenda do sistema:");
                sistema.ver_agenda();
                break;

            case 2:
                System.out.println("\n--- Perfil de Barbeiro ---");
                System.out.println("O que deseja fazer?");
                System.out.println("Testando as funções do barbeiro:");
                barbeiro.inserir_cliente();
                barbeiro.marcar_horario();
                barbeiro.desmarcar_horario();
                barbeiro.alterar_preco();
                barbeiro.ver_agenda();
                barbeiro.ver_clientes();
                break;

            case 3:
                System.out.println("\n--- Perfil de Administrador ---");
                System.out.println("Testando as funções do admin:");
                admin.inserir_cliente();
                admin.deletar_cliente();
                admin.deletar_barbeiro();
                admin.alterar_preco();
                admin.ver_clientes();
                admin.ver_barbeiro();
                break;

            default:
                System.out.println("Opção inválida.");
                break;
        }

        scanner.close();
    }
}