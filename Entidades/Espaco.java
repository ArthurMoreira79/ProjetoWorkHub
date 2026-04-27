package ProjetoWorkHub.Entidades;

import java.io.Serializable;

public abstract class Espaco implements Serializable {
    
    private static final long serialVersionUID = 1L;

    private String id;
    private String nome;
    private double valorHora;
    private boolean disponivel;

    public Espaco(String id, String nome, double valorHora, boolean disponivel){
        this.id = id;
        this.nome = nome;
        this.valorHora = valorHora;
        this.disponivel = disponivel;
    }

    //Getters e Setters

    public String getId()                        { return id; }
    public void setId(String id)                 { this.id = id; }
 
    public String getNome()                      { return nome; }
    public void setNome(String nome)             { this.nome = nome; }
 
    public double getValorHora()                 { return valorHora; }
    public void setValorHora(double valorHora)   { this.valorHora = valorHora; }
 
    public boolean isDisponivel()                { return disponivel; }
    public void setDisponivel(boolean disponivel){ this.disponivel = disponivel; }
    
    //Retorna uma string indentificando o tipo concreto do espaço
    public abstract String getTipo(); 
    //Retorna uma string formatada com todas as infos do espaço, usada para exibição nos menus de listagem
    public abstract String getDescricaoCompleta(); 
}
