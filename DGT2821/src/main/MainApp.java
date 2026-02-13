package main;

import java.util.*;
import model.*;
import repository.PessoaRepository;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PessoaRepository repo = new PessoaRepository();
        List<Pessoa> lista = new ArrayList<>();
        String arquivo = "dados.bin";
        int opcao;

        do {
            System.out.println("===============================");
            System.out.println("--- Sistema de Cadastros DGT2821 ---");
            System.out.println("1 - Incluir Pessoa");
            System.out.println("2 - Alterar Pessoa");
            System.out.println("3 - Excluir Pessoa");
            System.out.println("4 - Buscar pelo Id");
            System.out.println("5 - Exibir Todos");
            System.out.println("6 - Persistir Dados");
            System.out.println("7 - Recuperar Dados");
            System.out.println("0 - Finalizar Programa");
            System.out.println("===============================");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1: // Incluir
                    System.out.print("F - Fisica | J - Juridica: ");
                    String t = scanner.nextLine().toUpperCase();
                    System.out.print("ID: "); int id = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Nome: "); String n = scanner.nextLine();
                    if (t.equals("F")) {
                        System.out.print("CPF: "); String cpf = scanner.nextLine();
                        lista.add(new PessoaFisica(id, n, cpf));
                    } else {
                        System.out.print("CNPJ: "); String cnpj = scanner.nextLine();
                        lista.add(new PessoaJuridica(id, n, cnpj));
                    }
                    break;

                case 2: // Alterar
                    System.out.print("ID para alterar: ");
                    int idAlt = scanner.nextInt(); scanner.nextLine();
                    for (Pessoa p : lista) {
                        if (p.getId() == idAlt) {
                            System.out.print("Novo Nome: ");
                            p.setNome(scanner.nextLine()); 
                            System.out.println("Alterado com sucesso!");
                        }
                    }
                    break;

                case 3: // Excluir
                    System.out.print("ID para excluir: ");
                    int idExcluir = scanner.nextInt();
                    lista.removeIf(p -> p.getId() == idExcluir);
                    System.out.println("Exclusão processada.");
                    break;

                case 4: // Buscar
                    System.out.print("ID para buscar: ");
                    int idBusca = scanner.nextInt();
                    lista.stream().filter(p -> p.getId() == idBusca).forEach(Pessoa::exibir);
                    break;

                case 5: // Exibir Todos
                    for (Pessoa p : lista) p.exibir();
                    break;

                case 6: // Persistir
                    try {
                        repo.serializar(lista, arquivo);
                    } catch (Exception e) {
                        System.out.println("Erro ao salvar: " + e.getMessage());
                    }
                    break;

                case 7: // Recuperar
                    try {
                        lista = repo.desserializar(arquivo);
                        System.out.println("Dados carregados!");
                    } catch (Exception e) {
                        System.out.println("Erro ao carregar: " + e.getMessage());
                    }
                    break;

                case 0: 
                    System.out.println("Saindo..."); 
                    break;

                default: 
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}