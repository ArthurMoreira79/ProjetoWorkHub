package ProjetoWorkHub.Entidades;

public class Auditorio extends Espaco{
    
    private static final long serialVersionUID = 1L;

    private static final double VALOR_HORA_FIXO = 300.0;

    public Auditorio(String id, String nome, boolean disponivel){
        super(id, nome, VALOR_HORA_FIXO, disponivel);
    }

    @Override
    public String getTipo() { return "Auditório"; }

    @Override
    public String getDescricaoCompleta(){
        return "Tipo: " + getTipo() + " | ID: " + getId() + " | Nome: " + getNome() + " | Valor/h: R$" + getValorHora();
    }
}
