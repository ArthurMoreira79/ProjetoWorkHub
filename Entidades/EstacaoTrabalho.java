package ProjetoWorkHub.Entidades;

public class EstacaoTrabalho extends Espaco{
    
    private static final long serialVersionUID = 1L;

    private static final double VALOR_HORA_FIXO = 50.0;

    public EstacaoTrabalho(String id, String nome, boolean disponivel){
        super(id, nome, VALOR_HORA_FIXO, disponivel);
    }

    @Override
    public String getTipo() { return "Estação de Trabalho"; }

    @Override
    public String getDescricaoCompleta() {
        return "Tipo: " + getTipo() + " | ID: " + getId() + " | Nome: " + getNome() + " | Valor/h: R$" + getValorHora();
    }
}
