import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors; //

public class MainAgenda {

    private static final AgendaManager manager = new AgendaManager("agenda.txt");
    private static final Scanner scanner = new Scanner(System.in);
    private static List<Contato> agenda;

    public static void main(String[] args) {
        agenda = manager.carregarContatos();
        System.out.println("Bem-Vindo à sua agenda de Contatos Digital!");

        int opcao = 0;
        while (opcao != 5) {
            exibirMenu();
            if (scanner.hasNext()) {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        adicionarContato();
                        break;
                    case 2:
                        listarContato();
                        break;
                    case 3:
                        buscarContato();
                        break;
                    case 4:
                        removerContato();
                        break;
                    case 5:
                        System.out.println("Salvando agenda e saindo...");
                        break;
                    default:
                        System.out.println("Opção invalida! ");
                        break;
                }
            }else {
                System.out.println("Por favor, digite um numero.");
                scanner.next();
            }
        }

        manager.salvarContatos(agenda);
        System.out.println("Agenda salva com sucesso. Até mais!");
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n--- AGENDA DE CONTATOS ---");
        System.out.println("1. Adicionar novo contato");
        System.out.println("2. Listar todos os contatos");
        System.out.println("3. Buscar contatos por nome");
        System.out.println("4. Remover contato");
        System.out.println("5. Sair e Salvar");
        System.out.println("Escolha uma opção: ");
    }
    private static void adicionarContato() {
        System.out.println("\n--- Adicionar Contato ---");
        System.out.println("Nome: ");
        String nome = scanner.nextLine();

        //
        if (agenda.stream().anyMatch(c -> c.getNome().equalsIgnoreCase(nome))) {
            System.out.println("Erro: Já existe um contato com este nome.");
            return;
        }

        System.out.println("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.println("Email: ");
        String email = scanner.nextLine();

        agenda.add(new Contato(nome, telefone, email));
        System.out.println("Contato adicionado com sucesso!");
    }

    private static void listarContato() {
        System.out.println("\n--- Seus Contatos ---");
        if (agenda.isEmpty()) {
            System.out.println("Nenhum contato na agenda. ");
        }else {
            agenda.forEach(System.out::println);
        }
    }

    private static void buscarContato() {
        System.out.println("\n --- Buscar Contato ---");
        System.out.println("Digite o nome ou parte do nome para buscar: ");
        String termoBusca = scanner.nextLine().toLowerCase();

        List<Contato> resultado = agenda.stream()
                .filter(c -> c.getNome().toLowerCase().contains(termoBusca))
                .collet(Collectors.toList());

        if (resultado.isEmpty()) {
            System.out.println("Nenhum contato encontrado com o termo '" + termoBusca + "'.");
        }else{
            System.out.println("Resultado da busca: ");
            resultado.forEach(System.out::println);
        }
    }

    private static void removerContato() {
        System.out.println("\n--- Remover Contato ---");
        System.out.println("Digite o nome exato do cntato a ser removido: ");
        String nomeParaResolver = scanner.nextLine();

        boolean removido = agenda.removeIf(contato -> contato.getNome().equalsIgnoreCase(nomeParaResolver));

        if (removido) {
            System.out.println("Contato '" + nomeParaResolver + "' removido com sucesso. ");
        }else {
            System.out.println("Nenhum contato com o nome '" + nomeParaResolver + "'foi encontrado. ");
        }
    }

}
