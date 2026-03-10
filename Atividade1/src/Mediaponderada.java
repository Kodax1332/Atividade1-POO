import java.util.Scanner;

public class Mediaponderada{

    public void  executar(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a primeira nota");
        double nota = scanner.nextDouble();

        System.out.println("Digite o peso da primera nota");
        double peso1 = scanner.nextDouble();

        System.out.println("Digite o valor da segunda nota");
        double nota2 = scanner.nextDouble();

        System.out.println("Digite o peso da segunda nota");
        double peso2 = scanner.nextDouble();

        System.out.println("Digite o valo da terceira nota");
        double nota3 = scanner.nextDouble();

        System.out.println("Digite o peso da terceira nota");
        double peso3 = scanner.nextDouble();

        double soma1 = ( nota * peso1) + (nota2 * peso2) + (nota3 * peso3);
        double soma2 = peso1 + peso2 + peso3;
        double resultado = soma1 / soma2;


        System.out.println("Resultado da mediapondera eh:" + resultado);

    }



}
