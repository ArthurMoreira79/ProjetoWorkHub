package ProjetoWorkHub.Fronteira;

import java.util.Scanner;
import ProjetoWorkHub.Controle.AdministradorSistema;
import ProjetoWorkHub.Entidades.*;
import ProjetoWorkHub.Excecoes.EspacoJaCadastradoException;
import ProjetoWorkHub.Excecoes.FalhaPersistenciaException;

public class MenuEspacos {
    
    private Scanner leitor = new Scanner(System.in);
    private AdministradorSistema admin;

    public MenuEspacos(AdministradorSistema admin){
        this.admin = admin;
    }

    //Exibe o submenu de espaços com 2 opções: cadastrar e listar. Redireciona para o método correspondente conforme escolha do usuário. Captura entradas numéricas invélidas sem encerrar o sistema.

    public void exibir(){
        try{
            System.out.println("\n===== MENU DE ESPAÇOS =====");
            System.out.println("1. Cadastrar novo espaço");
            System.out.println("2. Listar espaços cadastrados");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
 
            int opcao = Integer.parseInt(leitor.nextLine());

            switch(opcao){
                case 1 -> cadastrar();
                case 2 -> listar();
                case 0 -> {} //Volta ao menu principal
                default -> System.out.println("Opção inválida.");
            }

        } catch (NumberFormatException e){
            System.out.println("Erro: Valor numérico inválido.");
        } catch (FalhaPersistenciaException e){
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        } catch (Exception e){
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }

    //Solicita ao usuário o tipo e o ID do espaço a ser cadastrado. O nome é gerado automaticamente com base no tipo e no ID informado.
    //Instancia a subclasse correta de Espaco via Switch e delega o cadastro ao AdministradorSistema. Lança EspacoJaCadastradoException se o ID já existir.
    private void cadastrar() throws FalhaPersistenciaException {
        System.out.println("\n--- CADASTRO DE ESPAÇO ---");
        System.out.println("1. Estação de Trabalho  (R$50,00/h)");
        System.out.println("2. Sala Privada          (R$100,00/h)");
        System.out.println("3. Sala de Reunião       (R$150,00/h)");
        System.out.println("4. Auditório             (R$300,00/h)");
        System.out.print("Tipo: ");
        int tipo = Integer.parseInt(leitor.nextLine());
 
        System.out.print("ID do espaço: ");
        String id = leitor.nextLine();
 
        // Nome gerado automaticamente para consistência
        String nome = switch (tipo) {
            case 1 -> "Estação de Trabalho " + id;
            case 2 -> "Sala Privada " + id;
            case 3 -> "Sala de Reunião " + id;
            default -> "Auditório " + id;
        };
 
        Espaco espaco = switch (tipo) {
            case 1 -> new EstacaoTrabalho(id, nome, true);
            case 2 -> new SalaPrivada(id, nome, true);
            case 3 -> new SalaReuniao(id, nome, true);
            default -> new Auditorio(id, nome, true);
        };
 
        try {
            admin.cadastrarEspaco(espaco);
            System.out.println("Espaço cadastrado com sucesso!");
            System.out.println(espaco.getDescricaoCompleta());
        } catch (EspacoJaCadastradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    //Lista todos os espaços cadastrados no sistema usando getDescricaoCompleta(); Exibe mensagem informativa caso não haja nenhum espaço registrado.
    private void listar() {
        var lista = admin.getRepositorioEspacos().listarTodos();
 
        if (lista.isEmpty()) {
            System.out.println("Nenhum espaço cadastrado.");
            return;
        }
 
        System.out.println("\n--- ESPAÇOS CADASTRADOS ---");
        lista.forEach(e -> System.out.println(e.getDescricaoCompleta()));
    }
}
