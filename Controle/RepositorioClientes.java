package ProjetoWorkHub.Controle;

import ProjetoWorkHub.Entidades.Cliente;
import ProjetoWorkHub.Excecoes.FalhaPersistenciaException;
import java.io.*;
import java.util.*;

public class RepositorioClientes implements Serializable{

    private static final long serialVersionUID = 1L;
    private Map<String, Cliente> clientes = new HashMap<>();
    private final String CAMINHO = "clientes.dat";

    public RepositorioClientes() throws FalhaPersistenciaException {
        carregarArquivo(CAMINHO);
    }

    //Insere um cliente no mapa usando o CPF como chave e persiste os dados imediatamente.
    public void inserir(Cliente c) throws FalhaPersistenciaException{
        clientes.put(c.getCpf(), c);
        salvarArquivo(CAMINHO);
    }

    //Busca e retorna um cliente pelo CPF. Retorna null se não encontrado.
    public Cliente buscar(String cpf){
        return clientes.get(cpf);
    }

    //Retorna uma lista com todos os clientes cadastrados.
    public List<Cliente> listarTodos(){
        return new ArrayList<>(clientes.values());
    }

    //Serializa o mapa de clientes para o arquivo clientes.dat.
    //Lança FalhaPersistenciaException em caso de falha de I/O.
    private void salvarArquivo(String caminho) throws FalhaPersistenciaException{
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(caminho))){
            oos.writeObject(clientes);
        } catch(IOException e){
            throw new FalhaPersistenciaException(e.getMessage());
        }
    }

    //Desserializa o mapa de clientes a partir do arquivo clientes.dat.
    //Se o arquivo não existir, o sistema inicia com o mapa vazio.
    //Se existir mas estiver corrompido, lança FalhaPersistenciaException.
    @SuppressWarnings("unchecked")
    private void carregarArquivo(String caminho) throws FalhaPersistenciaException{
        File file = new File(caminho);
        if(file.exists()){
            try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))){
                clientes = (Map <String, Cliente>) ois.readObject();
            } catch(IOException | ClassNotFoundException e){
                throw new FalhaPersistenciaException(e.getMessage());
            }
        }
    }
}
