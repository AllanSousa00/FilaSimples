import java.util.Scanner;

class No {
    int valor;
    No proximo;

    No(int valor) {
        this.valor = valor;
        this.proximo = null;
    }
}

class Fila {
    No inicio = null;
    No fim = null;

    void enfileirar(int valor) {
        No novo = new No(valor);
        if (fim != null) {
            fim.proximo = novo;
        }
        fim = novo;
        if (inicio == null) {
            inicio = novo;
        }
        System.out.println("Enfileirado: " + valor);
    }

    void desenfileirar() {
        if (inicio == null) {
            System.out.println("Fila vazia!");
            return;
        }
        System.out.println("Removido: " + inicio.valor);
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
    }

    void mostrarPrimeiro() {
        if (inicio == null) {
            System.out.println("Fila vazia!");
        } else {
            System.out.println("Primeiro: " + inicio.valor);
        }
    }

    void mostrarFila() {
        if (inicio == null) {
            System.out.println("Fila vazia!");
            return;
        }
        No atual = inicio;
        System.out.print("Fila: ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}

public class FilaSimples {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Fila fila = new Fila();
            int opcao;

            do {
                System.out.println("\n--- MENU ---");
                System.out.println("1 - Enfileirar");
                System.out.println("2 - Desenfileirar");
                System.out.println("3 - Mostrar primeiro");
                System.out.println("4 - Mostrar fila");
                System.out.println("5 - Sair");
                System.out.print("Escolha: ");
                opcao = sc.nextInt();

                switch (opcao) {
                    case 1 -> {
                        System.out.print("Digite um número: ");
                        int valor = sc.nextInt();
                        fila.enfileirar(valor);
                    }
                    case 2 -> fila.desenfileirar();
                    case 3 -> fila.mostrarPrimeiro();
                    case 4 -> fila.mostrarFila();
                    case 5 -> System.out.println("Saindo...");
                    default -> System.out.println("Opção inválida!");
                }
            } while (opcao != 5);
        }
    }
}
