import java.util.Scanner;

public class Menu {
    
    public static void exibirMenu() {
            System.out.println("---------------------------------------------");
            System.out.println("\n---- Calculadora Simples ----\n");
            System.out.println("\nFaça calculos simples de adição [+], subtração [-], divisão [/] e multiplicação [*]\n");
            
            System.out.println("\nEscolha o operador: ");
            System.out.println("[1] - Soma (+)");
            System.out.println("[2] - Subtração (-)");
            System.out.println("[3] - Divisão (/)");
            System.out.println("[4] - Multiplicação (*)");
            System.out.println("[5] - Sair ");
    }

    public static int lerNumero(Scanner scanner, String mensagem) {
        System.out.println(mensagem);
        return scanner.nextInt();
    }
}
