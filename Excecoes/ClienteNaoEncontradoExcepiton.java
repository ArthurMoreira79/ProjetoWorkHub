package ProjetoWorkHub.Excecoes;

public class ClienteNaoEncontradoExcepiton extends Exception{

    private static final long serialVersionUID = 1L;
    
    public ClienteNaoEncontradoExcepiton(String mensagem){
        super("Erro: Cliente não encontrado no sistema.");
    }
}
