package ProjetoWorkHub.Entidades;

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Reserva implements Serializable {
    
    private static final long serialVersionUID = 1L;

    private int id;
    private Cliente cliente;
    private Espaco espaco;
    private LocalDate dataReserva;
    private LocalTime horaInicio;
    private LocalTime horaFim;
    private List<ServicoAdicional> servicosAdicionais;
    private double valorTotal;

    public Reserva(int id, Cliente cliente, Espaco espaco, LocalDate dataReserva, LocalTime horaInicio, LocalTime horaFim){
        this.id = id;
        this.cliente = cliente;
        this.espaco = espaco;
        this.dataReserva = dataReserva;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
        this.servicosAdicionais = new ArrayList<>();
        this.valorTotal = calcularValorInicial();
    }

    //Calcula o valor base da reserva considerando a duração e o preço por hora do espaço
    //Chamado automaticamente no construtor. Garante mínimo de 1 hora para evitar valor zero
    private double calcularValorInicial(){
        long horas = Duration.between(horaInicio, horaFim).toHours();
        if(horas <= 0) horas = 1;
        return horas * espaco.getValorHora();
    }

    //Recalcula o valor total da reserva somando o custo do espaço com todos os serviços adiicionais vinculados.
    //Pode ser chamado a qualquer momento para obter o preço atualizado após adição de serviços.
    public double calcularPrecoFinal(){
        long horas = Duration.between(horaInicio, horaFim).toHours();
        if(horas <= 0) horas = 1;
        double totalServicos = servicosAdicionais.stream()
                                                 .mapToDouble(ServicoAdicional::getValorTotal)
                                                 .sum();
        return (horas * espaco.getValorHora()) + totalServicos;
    }   
    
    //Adiciona um serviço adicional à lista da reserva e atualiza o valorTotal, somando o valor do serviço ao total.
    public void adicionarServico(ServicoAdicional servico){
        this.servicosAdicionais.add(servico);
        this.valorTotal += servico.getValorTotal();
    }

    //Getters e Setters

    public int getId()                                         { return id; }
    public Cliente getCliente()                                { return cliente; }
    public Espaco getEspaco()                                  { return espaco; }
    public LocalDate getDataReserva()                          { return dataReserva; }
    public LocalTime getHoraInicio()                           { return horaInicio; }
    public LocalTime getHoraFim()                              { return horaFim; }
    public List<ServicoAdicional> getServicosAdicionais()      { return servicosAdicionais; }
    public double getValorTotal()                              { return valorTotal; }
    public void setValorTotal(double valorTotal)               { this.valorTotal = valorTotal; }

    @Override
    public String toString(){
        return "Reserva #" + id
             + " | Cliente: " + cliente.getNome()
             + " | Espaço: " + espaco.getNome()
             + " | Data: " + dataReserva
             + " | " + horaInicio + " - " + horaFim
             + " | Total: R$" + String.format("%.2f", valorTotal);
    }
}
