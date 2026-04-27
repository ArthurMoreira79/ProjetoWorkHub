package ProjetoWorkHub.Controle;

import ProjetoWorkHub.Entidades.*;
import ProjetoWorkHub.Excecoes.*;
import java.time.Duration;
import java.util.*;

public class AdministradorSistema {
    
    private RepositorioClientes repoClientes;
    private RepositorioEspacos repoEspacos;
    private RepositorioReservas repoReservas;

    public AdministradorSistema() throws FalhaPersistenciaException{
        this.repoClientes = new RepositorioClientes();
        this.repoEspacos = new RepositorioEspacos();
        this.repoReservas = new RepositorioReservas();
    }

    //--- CLIENTES

    //Cadastra um novo cliente no sistema. Verifica se o CPF já existe antes de inserir. Lança exceção se duplicado.
    public void cadastrarCliente(Cliente c) throws ClienteJaCadastradoException, FalhaPersistenciaException{
        if(repoClientes.buscar(c.getCpf()) != null){
            throw new ClienteJaCadastradoException("CPF já existe.");
        }
        repoClientes.inserir(c);
    }

    //Busca e retorna um cliente pelo CPF. Lança exceção se o CPF não estiver cadastrado.
    public Cliente buscarCliente(String cpf) throws ClienteNaoEncontradoExcepiton{
        Cliente c = repoClientes.buscar(cpf);
        if(c == null) throw new ClienteNaoEncontradoExcepiton("Cliente não encontrado.");
        return c;
    }

    //--- ESPAÇOS

    //Cadastra um novo espaço no repositório. Se o ID já existir, lança EspacoJaCadastradoException.
    public void cadastrarEspaco(Espaco e) throws EspacoJaCadastradoException, FalhaPersistenciaException{
        if(repoEspacos.buscar(e.getId()) != null){
            throw new EspacoJaCadastradoException("Já existe um espaço com esse ID.");
        }
        repoEspacos.inserir(e);
    }

    //Busca e retorna um espaço pelo ID. Retorna null se não encontrado (Tratado no menu).
    public Espaco buscarEspaco(String id){
        return repoEspacos.buscar(id);
    }

    //Expõe o repositório de espaços para que o MenuReservas possa consultar espaços diretamente.
    public RepositorioEspacos getRepositorioEspacos(){
        return repoEspacos;
    }
    //--- RESERVAS

    //Tenta registrar uma nova reserva. Percorre todas as reservas existentes verificando sobreposição de horário no mesmo espaço e data.
    //Calcula e define valor total (espaço + serviços).
    //Lança EspacoIndisponivelException se houver conflito.
    public void realizarReserva(Reserva nova) throws EspacoIndisponivelExcepiton, FalhaPersistenciaException{
        for(Reserva r : repoReservas.listarTodos()){
            if(r.getEspaco().getId().equals(nova.getEspaco().getId()) && r.getDataReserva().equals(nova.getDataReserva())){
                if(nova.getHoraInicio().isBefore(r.getHoraFim()) && nova.getHoraFim().isAfter(r.getHoraInicio())){
                    throw new EspacoIndisponivelExcepiton("Espaço já reservado das " + r.getHoraInicio() + " às " + r.getHoraFim());
                }
            }
        }

        long horas = Duration.between(nova.getHoraInicio(), nova.getHoraFim()).toHours();
        if(horas <= 0) horas = 1;
        double valorEspaco = horas * nova.getEspaco().getValorHora();
        double valorServicos = nova.getServicosAdicionais().stream()
                                   .mapToDouble(ServicoAdicional :: getValorTotal).sum();
        nova.setValorTotal(valorEspaco + valorServicos);
        repoReservas.inserir(nova);
    }

    //Cancela a reserva pelo ID.
    public void cancelarReserva(int id) throws ReservaNaoEncontradaException, FalhaPersistenciaException{
        if (repoReservas.buscar(id) == null) throw new ReservaNaoEncontradaException("Reserva não encontrada.");
    repoReservas.remover(id);
    }

    //Retorna a lista completa de reservas.
    public List<Reserva> listarReservas(){
        return repoReservas.listarTodos();
    }

    //Delega ao repositório a geração do próximo ID único para uma nova reserva.
    public int gerarIdReserva(){
        return repoReservas.gerarProximoId();
    }

    //--- RELATÓRIOS

    //Relatório 1 - Filtra e retorna todas as reservas feitas por um determinado cliente (via CPF).
    public List<Reserva> relatorioPorCliente(String cpf){
        List<Reserva> lista = new ArrayList<>();
        for(Reserva r : repoReservas.listarTodos()){
            if(r.getCliente().getCpf().equals(cpf)) lista.add(r);
        }
        return lista;
    }

    //Relatório 2 - Soma e retorna o faturamento total do sistema a partir do valorTotal de todas as reservas registradas.
    public double calcularFaturamentoTotal(){
        return repoReservas.listarTodos().stream()
                           .mapToDouble(Reserva::getValorTotal)
                           .sum();
    }
}
