package ProjetoWorkHub.Fronteira;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import ProjetoWorkHub.Controle.AdministradorSistema;
import ProjetoWorkHub.Entidades.*;
import ProjetoWorkHub.Excecoes.*;

public class MenuReservas {

    private Scanner leitor = new Scanner(System.in);
    private AdministradorSistema admin;

    public MenuReservas(AdministradorSistema admin){
        this.admin = admin;
    }

    //Exibe o submenu de reservas com 3 opções: criar reserva, cancelar reserva e listar.
    //Redireciona para o método correspondente conforme escolha do usuário.
    //Captura entradas numéricas inválidas sem encerrar o sistema.
    public void exibir() {
        try {
            System.out.println("\n===== MENU DE RESERVAS =====");
            System.out.println("1. Nova reserva");
            System.out.println("2. Cancelar reserva");
            System.out.println("3. Listar todas as reservas");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
 
            int opcao = Integer.parseInt(leitor.nextLine());
 
            switch (opcao) {
                case 1 -> novaReserva();
                case 2 -> cancelar();
                case 3 -> listar();
                case 0 -> {} //Volta ao menu principal
                default -> System.out.println("Opção inválida.");
            }
 
        } catch (NumberFormatException e) {
            System.out.println("Erro: Entrada numérica inválida.");
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }

    //Conduz o fluxo completo de criação de uma nova reserva:
    //1. Busca o cliente pelo CPF - lança ClienteNaoEncontradoException se não existir.
    //2. Busca o espaço pelo ID — lança RuntimeException se não existir.
    //3. Lê data, hora de início e hora de fim.
    //4. Abre um submenu de serviços adicionais em loop até o usuário digitar 0.
    //5. Chama admin.realizarReserva() — lança EspacoIndisponivelException se houver conflito.
    //6. Exibe o resumo da reserva criada.
     private void novaReserva() throws Exception {
        System.out.println("\n--- NOVA RESERVA ---");
 
        System.out.print("CPF do Cliente: ");
        String cpf = leitor.nextLine();
        Cliente cliente = admin.buscarCliente(cpf);
 
        System.out.print("ID do Espaço: ");
        String idEspaco = leitor.nextLine();
        Espaco espaco = admin.getRepositorioEspacos().buscar(idEspaco);
        if (espaco == null) {
            throw new RuntimeException("Espaço com ID '" + idEspaco + "' não encontrado.");
        }
 
        System.out.print("Data (AAAA-MM-DD): ");
        LocalDate data = LocalDate.parse(leitor.nextLine());
 
        System.out.print("Início (HH:MM): ");
        LocalTime inicio = LocalTime.parse(leitor.nextLine());
 
        System.out.print("Fim (HH:MM): ");
        LocalTime fim = LocalTime.parse(leitor.nextLine());
 
        int idReserva = admin.gerarIdReserva();
        Reserva reserva = new Reserva(idReserva, cliente, espaco, data, inicio, fim);
 
        //--- Submenu de serviços adicionais
        int opcaoServico = -1;
        while (opcaoServico != 0) {
            System.out.println("\n--- SERVIÇOS ADICIONAIS ---");
            System.out.println("1. Café Premium              (R$15,00)");
            System.out.println("2. Estacionamento            (R$8,00/h)");
            System.out.println("3. Locker                    (R$10,00/unidade)");
            System.out.println("4. Recebimento Correspondência (R$20,00)");
            System.out.println("0. Finalizar e confirmar reserva");
            System.out.print("Escolha: ");
 
            opcaoServico = Integer.parseInt(leitor.nextLine());
 
            switch (opcaoServico) {
                case 1 -> {
                    reserva.adicionarServico(new CafePremium());
                    System.out.println("Café Premium adicionado. (+R$15,00)");
                }
                case 2 -> {
                    System.out.print("Duração do estacionamento (horas): ");
                    int horas = Integer.parseInt(leitor.nextLine());
                    reserva.adicionarServico(new Estacionamento(horas));
                    System.out.println("Estacionamento adicionado. (+R$" + (horas * 8.0) + ")");
                }
                case 3 -> {
                    System.out.print("Quantidade de lockers: ");
                    int qtd = Integer.parseInt(leitor.nextLine());
                    reserva.adicionarServico(new Locker(qtd));
                    System.out.println("Locker adicionado. (+R$" + (qtd * 10.0) + ")");
                }
                case 4 -> {
                    reserva.adicionarServico(new RecebimentoCorrespondencia());
                    System.out.println("Recebimento de Correspondência adicionado. (+R$20,00)");
                }
                case 0 -> System.out.println("Finalizando escolha de serviços...");
                default -> throw new ServicoInvalidoException("Opção de serviço inexistente.");
            }
        }
 
        admin.realizarReserva(reserva);
 
        System.out.println("\n✔ Reserva realizada com sucesso!");
        System.out.println(reserva);
    }

    //Solicita o ID de uma reserva e a cancela chamando admin.cancelarReserva().
    //Lança ReservaNaoEncontradaException se o ID não existir no sistema.
    //Lança FalhaPersistenciaException se houver erro ao salvar o arquivo após a remoção.
    private void cancelar() throws ReservaNaoEncontradaException, FalhaPersistenciaException {
        System.out.println("\n--- CANCELAR RESERVA ---");
        System.out.print("ID da reserva: ");
        int id = Integer.parseInt(leitor.nextLine());
        admin.cancelarReserva(id);
        System.out.println("Reserva #" + id + " cancelada com sucesso.");
    }

    //Lista todas as reservas registradas no sistema. Exibe mensagem informativa caso não haja nenhuma reserva cadastrada.
    private void listar() {
        var lista = admin.listarReservas();
 
        if (lista.isEmpty()) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }
 
        System.out.println("\n--- RESERVAS CADASTRADAS ---");
        lista.forEach(r -> {
            System.out.println(r);
            System.out.println("-----------------------------");
        });
    }
}
