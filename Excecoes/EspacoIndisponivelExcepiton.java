package ProjetoWorkHub.Excecoes;

public class EspacoIndisponivelExcepiton extends Exception{

    private static final long serialVersionUID = 1L;
    
    public EspacoIndisponivelExcepiton(String mensagem){
        super ("Erro: O espaço solicitado não está disponível para este horário.");
    }
}
