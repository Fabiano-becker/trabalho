import java.util.ArrayList;
import java.util.Scanner;
public class GerenciadorTarefas {

    static ArrayList<String> tarefas = new ArrayList<>();
    static Scanner leitor = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = -1;

        System.out.println("=== BEM-VINDO AO APP DE TAREFAS ===");


        while (opcao != 0) {
            exibirMenu();
            opcao = leitor.nextInt();
            leitor.nextLine();

            processarOpcao(opcao);

        }
        System.out.println("Aplicativo encerrado. Até logo!");
    }


    static void exibirMenu() {
        System.out.println("\n1. Adicionar Tarefa");
        System.out.println("2. Listar Tarefas");
        System.out.println("3. Remover Tarefa");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }


    static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                adicionarTarefa();
                break;
            case 2:
                listarTarefas();
                break;
            case 3:
                removerTarefa();
                break;
            case 0:
                break;
            default:
                System.out.println("Opção invalida!");
        }
    }

    static void adicionarTarefa() {
        System.out.print("Digite o nome da tarefa: ");
        String nome = leitor.nextLine();
        tarefas.add(nome);
        System.out.println("Tarefa adicionada com sucesso!");
    }

    static void listarTarefas() {
        System.out.println("\n--- SUAS TAREFAS ---");
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
        } else {
            for (int i = 0; i < tarefas.size(); i++) {
                System.out.println((i + 1) + ". " + tarefas.get(i));
            }
        }
    }

    static void removerTarefa() {
        listarTarefas();
        if (!tarefas.isEmpty()) {
            System.out.print("Digite o numero da tarefa para remover: ");
            int index = leitor.nextInt();
            if (index > 0 && index <= tarefas.size()) {
                tarefas.remove(index - 1);
                System.out.println("Tarefa removida!");
            } else {
                System.out.println("Número invalido.");
            }
        }
    }
}































