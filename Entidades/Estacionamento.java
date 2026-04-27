package ProjetoWorkHub.Entidades;

public class Estacionamento implements ServicoAdicional{
    
    private static final long serialVersionUID = 1L;

    private static final double VALOR_HORA = 8.0;
 
    private int duracaoHoras;
 
    public Estacionamento(int duracaoHoras) {
        this.duracaoHoras = duracaoHoras;
    }
 
    public int getDuracaoHoras()     { return duracaoHoras; }
 
    @Override
    public String getDescricao() { return "Estacionamento (" + duracaoHoras + " horas)"; }
 
    @Override
    public double getValorTotal() { return duracaoHoras * VALOR_HORA; }
}
