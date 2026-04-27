package ProjetoWorkHub.Entidades;

public class SalaReuniao extends Espaco {
    
    private static final long serialVersionUID = 1L;

    private static final double VALOR_HORA_FIXO = 150.0;

    public SalaReuniao(String id, String nome, boolean disponivel){
        super(id, nome, VALOR_HORA_FIXO, disponivel);
    }

    @Override
    public String getTipo() { return "Sala de Reunião"; }

    @Override
    public String getDescricaoCompleta(){
        return "Tipo: " + getTipo() + " | ID: " + getId() + " | Nome: " + getNome() + " | Valor/h: R$" + getValorHora();
    }
}
