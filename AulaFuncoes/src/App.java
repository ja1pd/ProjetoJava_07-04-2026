import java.util.Scanner;

public class App {

    public static double adicao(double a, double b) {
        return a + b;
    }

    public static double subtracao(double a, double b) {
        return a - b;
    }

    public static double multiplicacao(double a, double b) {
        return a * b;
    }

    public static double divisao(double a, double b) {
        return a / b;
    }

    public static void saudacaoNome(String nome) {
        System.out.println("Olá " + nome + "! Tudo bem?");
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Scanner scanner = new Scanner(System.in);

        double a, b;
        //double resultado;

        int operacao;
        String nome = "";

        System.out.print("Insira o seu nome: ");
        nome = scanner.nextLine();
        saudacaoNome(nome);

        System.out.print("Insira o primeiro número: ");
        a = scanner.nextDouble();

        System.out.print("Insira o segundo número: ");
        b = scanner.nextDouble();

        System.out.println("Digite qual operação você deseja fazer");
        System.out.println("1 - Adição");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        operacao = scanner.nextInt();

        switch (operacao) {
            case 1:
                //resultado = adicao(a,b)
                //System.out.println("O resultado da adição é: " + resultado);
                System.out.println("O resultado da adição é: " + adicao(a,b));
                break;

            case 2:
                System.out.println("O resultado da subtração é: " + subtracao(a,b));
                break;

            case 3:
                System.out.println("O resultado da multiplicação é: " + multiplicacao(a,b));
                break;

            case 4:
                if (b != 0) {
                    System.out.println("O resultado da divisão é: " + divisao(a,b));
                    
                } else {
                    System.out.println("Impossível realizar uma divisão por 0! Insira apenas valores válidos");
                }
                break;
        
            default:
                System.out.println("Insira uma operação válida!");
                break;
        }

        scanner.close();
    }
}
