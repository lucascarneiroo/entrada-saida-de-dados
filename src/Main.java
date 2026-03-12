import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Bem-vindo");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome completo: ");
        String nome = scanner.nextLine();

        System.out.println("Digite seu cpf: ");
        String cpf = scanner.nextLine();

        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.println("Digite sua peso: ");
        double peso = scanner.nextDouble();

        System.out.println("Digite sua altura: ");
        double altura = scanner.nextDouble();

        System.out.println("Digite seu estado civil: ");
        String estadoCivil = scanner.next();

        scanner.close();

        System.out.println("O seu nome é: " + nome + " - O seu cpf é: " + cpf + " - Sua idade é: " + idade + " - Seu peso é: " + peso + " - A sua altura é: " + altura + " - Seu estado civil é: " + estadoCivil);

    }

}
