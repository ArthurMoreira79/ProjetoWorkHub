package ProjetoWorkHub.Controle;

import ProjetoWorkHub.Entidades.Espaco;
import ProjetoWorkHub.Excecoes.FalhaPersistenciaException;
import java.io.*;
import java.util.*;

public class RepositorioEspacos implements Serializable{
    
    private static final long serialVersionUID = 1L;
    private Map<String, Espaco> espacos = new HashMap<>();
    private final String CAMINHO = "espacos.dat";

    public RepositorioEspacos() throws FalhaPersistenciaException{
        carregarArquivo(CAMINHO);
    }

    //Insere um espaço no mapa usando o ID como chave e persiste os dados imediatamente.
    public void inserir(Espaco e) throws FalhaPersistenciaException{
        espacos.put(e.getId(), e);
        salvarArquivo(CAMINHO);
    }

    //Busca e retorna um espaço pelo ID. Retorna null se não encontrado.
    public Espaco buscar(String id){
        return espacos.get(id);
    }

    //Retorna uma lista com todos os espaços cadastrados.
    public List<Espaco> listarTodos(){
        return new ArrayList<>(espacos.values());
    }

    //Serializa o mapa de espaços para o arquivo espacos.dat.
    //Lança FalhaPersistenciaException se ocorrer erro de I/O.
    private void salvarArquivo(String caminho) throws FalhaPersistenciaException{
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(caminho))){
            oos.writeObject(espacos);
        } catch(IOException e){
            throw new FalhaPersistenciaException("Erro ao salvar espaços.");
        }
    }

    //Desserializa o mapa de espaços a partir do arquivo espacos.dat.
    //Se o arquivo não existir, inicia com o mapa vazio.
    //Se existir mas estiver corrompido, lança FalhaPersistenciaException.
    @SuppressWarnings("unchecked")
    private void carregarArquivo(String caminho) throws FalhaPersistenciaException{
        File file =  new File(caminho);
        if(file.exists()){
            try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))){
                espacos = (Map<String, Espaco>) ois.readObject();
            } catch(IOException | ClassNotFoundException e){
                throw new FalhaPersistenciaException("Erro ao carregar o arquivo de espaços.");
            }
        } else{
            espacos = new HashMap<>();
        }
    }
}
