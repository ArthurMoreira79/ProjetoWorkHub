package ProjetoWorkHub.Excecoes;

public class EspacoJaCadastradoException extends Exception{
    
    private static final long serialVersionUID = 1L;

    public EspacoJaCadastradoException(String mensagem){
        super("Erro: Já existe um espáço com esse ID cadastrado.");
    }
}
