package ProjetoWorkHub.Entidades;

public class RecebimentoCorrespondencia implements ServicoAdicional{
    
    private static final long serialVersionUID = 1L;
 
    private static final double VALOR_FIXO = 20.0;
 
    public RecebimentoCorrespondencia(){}
 
    @Override
    public String getDescricao() { return "Recebimento de Correspondência"; }
 
    @Override
    public double getValorTotal() { return VALOR_FIXO; }
}
