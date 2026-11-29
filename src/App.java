import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       Scanner scanner = new Scanner(System.in);

       int numero1;
       int numero2;
       int resultado;
       int operador;
       boolean parar = false;

       while (!parar) {

            Menu.exibirMenu();

            operador = scanner.nextInt();
  
            /*System.out.println("Digite o primeiro número: ");
            numero1 = scanner.nextInt();
            System.out.println("\nDigite o segundo número: ");
            numero2 = scanner.nextInt();*/
            
            switch (operador) {
                case 1:
                    System.out.println("Digite o primeiro número: ");
                    numero1 = scanner.nextInt();
                    System.out.println("\nDigite o segundo número: ");
                    numero2 = scanner.nextInt();
                    resultado = numero1 + numero2;
                    System.out.println("\nA soma dos números resulta em: " + resultado);
                    System.out.println("Tente novamente! :)\n");
                    break;
                case 2:
                    System.out.println("Digite o primeiro número: ");
                    numero1 = scanner.nextInt();
                    System.out.println("\nDigite o segundo número: ");
                    numero2 = scanner.nextInt();  
                    resultado = numero1 - numero2;
                    System.out.println("\nA subtração dos números resulta em: " + resultado);
                    System.out.println("Tente novamente! :)\n");
                    break;
                case 3: 
                    System.out.println("Digite o primeiro número: ");
                    numero1 = scanner.nextInt();
                    System.out.println("\nDigite o segundo número: ");
                    numero2 = scanner.nextInt(); 
                    resultado = numero1 / numero2;
                    System.out.println("\nA divisão dos números resulta em: " + resultado);
                    System.out.println("Tente novamente! :)\n");
                    break;
                case 4:
                    System.out.println("Digite o primeiro número: ");
                    numero1 = scanner.nextInt();
                    System.out.println("\nDigite o segundo número: ");
                    numero2 = scanner.nextInt();  
                    resultado = numero1 * numero2;
                    System.out.println("\nA multiplicação dos números resulta em: " + resultado);
                    System.out.println("Tente novamente! :)\n");
                    break;
                case 5:
                    parar = true;
                    System.out.println("\nAté a próxima!");
                    System.out.println("Encerrando.......");
                    break;  
                default:
                    System.out.println("\nOperador inválido! Tente novamente.");
                    break;                          
            }
       }

       scanner.close();
    }
}
