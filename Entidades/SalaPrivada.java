package ProjetoWorkHub.Entidades;

public class SalaPrivada extends Espaco{
    
    private static final long serialVersionUID = 1L;

    private static final double VALOR_HORA_FIXO = 100.0;

    public SalaPrivada(String id, String nome, boolean disponivel){
        super(id, nome, VALOR_HORA_FIXO, disponivel);
    }

    @Override
    public String getTipo() { return "Sala Privada"; }

    @Override
    public String getDescricaoCompleta(){
        return "Tipo: " + getTipo() + " | ID: " + getId() + " | Nome: " + getNome() + " | Valor/h: R$" + getValorHora();
    }
}
