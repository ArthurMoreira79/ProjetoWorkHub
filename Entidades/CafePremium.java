package ProjetoWorkHub.Entidades;

public class CafePremium implements ServicoAdicional{
    
    private static final long serialVersionUID = 1L;

    private static final double PRECO = 15.0;

    public CafePremium(){}

    @Override
    public String getDescricao() { return "Café Premium"; }

    @Override 
    public double getValorTotal() { return PRECO; }
}
