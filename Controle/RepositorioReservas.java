package ProjetoWorkHub.Controle;

import ProjetoWorkHub.Entidades.Reserva;
import ProjetoWorkHub.Excecoes.FalhaPersistenciaException;
import java.io.*;
import java.util.*;

public class RepositorioReservas implements Serializable {
    
    private static final long serialVersionUID = 1L;
    private Map<Integer, Reserva> reservas = new HashMap<>();
    private final String CAMINHO = "reservas.dat";
    private int proximoId = 1; //Contador incremental de IDs, persistindo junto com o mapa para garantir unicidade entre sessões

    public RepositorioReservas() throws FalhaPersistenciaException{
        carregarArquivo();
    }

    //Retorna o próx ID disponível e já incrementa o contador interno.
    //Garante que cada reserva receba um ID único mesmo entre sessões diferentes
    public int gerarProximoId(){
        return proximoId++;
    }

    //Insere uma reserva no mapa usando o ID numérico como chave e persiste imediatamente.
    public void inserir(Reserva r) throws FalhaPersistenciaException{
        reservas.put(r.getId(), r);
        salvarArquivo();
    }

    //Remove uma reserva do mapa pelo ID e persiste a alteração.
    //Usado no cancelamento de reservas.
    public void remover(int id) throws FalhaPersistenciaException{
        reservas.remove(id);
        salvarArquivo();
    }

    //Busca e retorna uma reserva pelo ID. Retorna null se não encontrada.
    public Reserva buscar(int id){
        return reservas.get(id);
    }

    //Retorna uma lista com todas as reservas registradas.
    public List<Reserva> listarTodos(){
        return new ArrayList<>(reservas.values());
    }

    //Serializa o mapa de reservas para o arquivo reservas.dat.
    //Ambos são escritos em sequência para que o ID seja restaurado corretamente.
    //Lança FalhaPersistenciaException se ocorrer erro de I/O.
    private void salvarArquivo() throws FalhaPersistenciaException{
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(CAMINHO))){
            oos.writeObject(reservas);
            oos.writeInt(proximoId);
        } catch(IOException e){
            throw new FalhaPersistenciaException("Erro ao salvar reservas.");
        }
    }

    //Desserializa o mapa de reservas e o proximoId a partir do arquivo reservas.dat.
    //Se o arquivo não existir, inicia tudo zerado.
    //Se ocorrer eero na leitura, reinicia com o mapa vazio e id = 1 (sem lançar exceção, pois o arquivo pode estar simplesmente malformado de uma sessão anterior interrompida).    
    @SuppressWarnings("unchecked")
    private void carregarArquivo() throws FalhaPersistenciaException{
        File file = new File(CAMINHO);
        if(file.exists()){
            try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))){
                reservas = (Map<Integer, Reserva>) ois.readObject();
                proximoId = ois.readInt();
            } catch(Exception e){
                reservas = new HashMap<>();
                proximoId = 1;
            }
        }
    }
}
