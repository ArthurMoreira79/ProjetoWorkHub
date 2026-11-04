package ProjetoWorkHub.Excecoes;

public class EspacoJaCadastradoException extends Exception{
    
    private static final long serialVersionUID = 1L;

    public EspacoJaCadastradoException(String mensagem){
        super("Erro: Já existe um espaço com esse ID cadastrado.");
    }
}
