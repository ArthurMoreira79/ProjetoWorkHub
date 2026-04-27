package ProjetoWorkHub.Fronteira;

import java.util.Scanner;
import java.time.LocalDate;
import ProjetoWorkHub.Entidades.Cliente;
import ProjetoWorkHub.Controle.AdministradorSistema;
import ProjetoWorkHub.Excecoes.ClienteJaCadastradoException;
import ProjetoWorkHub.Excecoes.FalhaPersistenciaException;

public class MenuClientes {

    private Scanner leitor = new Scanner(System.in);
    private AdministradorSistema admin;

    public MenuClientes(AdministradorSistema admin){
        this.admin = admin;
    }

    //Exibe o formulário de cadastro de cliente. Solicita CPF, nome, email e telefone via console.
    //Trata ClienteJaCadastradoException localmente e propaga FalhaPersistenciaException para ser capturada no Menu Principal caso o arquivo não possa ser salvo.
    public void exibir() throws FalhaPersistenciaException {
        System.out.println("\n--- CADASTRO DE CLIENTE ---");
        System.out.print("CPF: ");       String cpf      = leitor.nextLine();
        System.out.print("Nome: ");      String nome     = leitor.nextLine();
        System.out.print("Email: ");     String email    = leitor.nextLine();
        System.out.print("Telefone: ");  String telefone = leitor.nextLine();
 
        try {
            admin.cadastrarCliente(new Cliente(cpf, nome, email, telefone, LocalDate.now()));
            System.out.println("Cliente cadastrado com sucesso!");
        } catch (ClienteJaCadastradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
