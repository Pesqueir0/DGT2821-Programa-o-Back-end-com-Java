package repository;
import java.io.*;
import java.util.*;
import model.Pessoa;

public class PessoaRepository {
    public void serializar(List<Pessoa> lista, String arquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(lista);
            System.out.println("Arquivo gravado com sucesso!");
        }
    }

    public List<Pessoa> desserializar(String arquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (List<Pessoa>) ois.readObject();
        }
    }
}