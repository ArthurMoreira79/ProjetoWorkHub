package ProjetoWorkHub.Excecoes;

public class ClienteJaCadastradoException extends Exception {

    private static final long serialVersionUID = 1L;
    
    public ClienteJaCadastradoException(String mensagem){
        super("Erro: Cliente com este CPF já está cadastrado.");
    }
}
