import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha o exercício:");
        System.out.println("1 - Exercício 1");
        System.out.println("2 - Exercício 2");
        System.out.print("Opção: ");

        int opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                exercicio1.MainExercicio1.main(new String[0]);
                break;
            case 2:
                exercicio2.MainExercicio2.main(new String[0]);
                break;
            default:
                System.out.println("Opção inválida.");
        }

        scanner.close();
    }

}

