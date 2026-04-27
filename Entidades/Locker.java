package ProjetoWorkHub.Entidades;

public class Locker implements ServicoAdicional {
    
    private static final long serialVersionUID = 1L;

    private static final double VALOR_POR_UNIDADE = 10.0;

    private int quantidade;

    public Locker(int quantidade){
        this.quantidade = quantidade;
    }

    public int getQuantidade()           { return quantidade; }

 
    @Override
    public String getDescricao() { return "Locker (" + quantidade + " unidades)"; }
 
    @Override
    public double getValorTotal() { return quantidade * VALOR_POR_UNIDADE; }
}
