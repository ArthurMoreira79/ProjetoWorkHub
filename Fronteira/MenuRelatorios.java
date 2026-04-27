package ProjetoWorkHub.Fronteira;

import java.util.List;
import java.util.Scanner;
import ProjetoWorkHub.Controle.AdministradorSistema;
import ProjetoWorkHub.Entidades.Reserva;

public class MenuRelatorios {
    
    private Scanner leitor = new Scanner(System.in);
    private AdministradorSistema admin;
 
    public MenuRelatorios(AdministradorSistema admin) {
        this.admin = admin;
    }

    //Exibe o menu de relátorios com 2 opções e redireciona para o método correspondente. Captura entradas numéricas inválidas e exceções gerais sem encerrar o sistema.
    public void exibir() {
        try {
            System.out.println("\n===== MENU DE RELATÓRIOS =====");
            System.out.println("1. Reservas por Cliente");
            System.out.println("2. Faturamento Total");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
 
            int opcao = Integer.parseInt(leitor.nextLine());
 
            switch (opcao) {
                case 1 -> relatorioPorCliente();
                case 2 -> relatorioFaturamento();
                case 0 -> { /* volta ao menu principal */ }
                default -> System.out.println("Opção inválida.");
            }
 
        } catch (NumberFormatException e) {
            System.out.println("Erro: opção inválida.");
        } catch (Exception e) {
            System.out.println("Erro ao gerar relatório: " + e.getMessage());
        }
    }

    //Solicita um CPF e exibe todas as reservas associadas a esse cliente. Chama admin.relatorioPorCliente() e imprime cada reserva registrada.
    private void relatorioPorCliente() {
        System.out.println("\n--- RELATÓRIO: RESERVAS POR CLIENTE ---");
        System.out.print("CPF do Cliente: ");
        String cpf = leitor.nextLine();
 
        List<Reserva> reservas = admin.relatorioPorCliente(cpf);
 
        if (reservas.isEmpty()) {
            System.out.println("Nenhuma reserva encontrada para este cliente.");
        } else {
            System.out.println("Reservas encontradas: " + reservas.size());
            System.out.println("-------------------------------");
            reservas.forEach(r -> {
                System.out.println(r);
                System.out.println("-------------------------------");
            });
        }
    }

    //Exibe o faturamento total do sistema chamando admin.calcularFaturamentoTotal(). O valor retornado é a soma de todas as reservas registradas.
    private void relatorioFaturamento() {
        System.out.println("\n--- RELATÓRIO: FATURAMENTO TOTAL ---");
        double total = admin.calcularFaturamentoTotal();
        System.out.printf("Faturamento total do sistema: R$ %.2f%n", total);
    }
}
