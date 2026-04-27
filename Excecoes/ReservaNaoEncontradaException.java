package ProjetoWorkHub.Excecoes;

public class ReservaNaoEncontradaException extends Exception{

    private static final long serialVersionUID = 1L;
    
    public ReservaNaoEncontradaException(String mensagem){
        super("Erro: Reserva não localizada.");
    }
}
