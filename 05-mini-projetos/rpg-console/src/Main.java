import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Personagem> personagens = new ArrayList<>();

    public static void main(String[] args) {
        int opcao = 0;

        do {
            try {
                mostrarMenu();
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        criarPersonagem();
                        break;
                    case 2:
                        listarPersonagens();
                        break;
                    case 3:
                        atacarPersonagem();
                        break;
                    case 4:
                        recuperarVida();
                        break;
                    case 5:
                        System.out.println("Programa encerrado.");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: introduza apenas números.");
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 5);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== MENU RPG ===");
        System.out.println("1 - Criar personagem");
        System.out.println("2 - Listar personagens");
        System.out.println("3 - Atacar personagem");
        System.out.println("4 - Recuperar vida");
        System.out.println("5 - Sair");
        System.out.print("Opção: ");
    }

    private static void criarPersonagem() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.println("1 - Guerreiro");
        System.out.println("2 - Mago");
        System.out.print("Tipo: ");
        int tipo = scanner.nextInt();

        System.out.print("Vida: ");
        int vida = scanner.nextInt();

        System.out.print("Ataque: ");
        int ataque = scanner.nextInt();

        if (tipo == 1) {
            personagens.add(new Guerreiro(nome, vida, ataque));
            System.out.println("Guerreiro criado com sucesso.");
        } else if (tipo == 2) {
            personagens.add(new Mago(nome, vida, ataque));
            System.out.println("Mago criado com sucesso.");
        } else {
            System.out.println("Tipo inválido.");
        }
    }

    private static void listarPersonagens() {
        if (personagens.isEmpty()) {
            System.out.println("Sem personagens cadastrados.");
            return;
        }

        for (int i = 0; i < personagens.size(); i++) {
            System.out.println("\nPersonagem " + (i + 1));
            personagens.get(i).mostrar();
        }
    }

    private static void atacarPersonagem() {
        if (personagens.isEmpty()) {
            System.out.println("Sem personagens cadastrados.");
            return;
        }

        listarNomesPersonagens();
        System.out.print("Escolha: ");
        int posicao = scanner.nextInt() - 1;

        if (posicaoValida(posicao)) {
            Personagem personagem = personagens.get(posicao);
            int dano = personagem.atacar();
            personagem.receberDano(dano);

            System.out.println(personagem.getNome() + " recebeu " + dano + " de dano.");
        } else {
            System.out.println("Personagem inexistente.");
        }
    }

    private static void recuperarVida() {
        if (personagens.isEmpty()) {
            System.out.println("Sem personagens cadastrados.");
            return;
        }

        listarNomesPersonagens();
        System.out.print("Escolha: ");
        int posicao = scanner.nextInt() - 1;

        if (posicaoValida(posicao)) {
            System.out.print("Valor a recuperar: ");
            int valor = scanner.nextInt();
            personagens.get(posicao).curar(valor);
            System.out.println("Vida recuperada com sucesso.");
        } else {
            System.out.println("Personagem inexistente.");
        }
    }

    private static void listarNomesPersonagens() {
        for (int i = 0; i < personagens.size(); i++) {
            System.out.println((i + 1) + " - " + personagens.get(i).getNome());
        }
    }

    private static boolean posicaoValida(int posicao) {
        return posicao >= 0 && posicao < personagens.size();
    }
}
