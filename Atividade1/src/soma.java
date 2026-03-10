import java.util.Scanner;


 class Soma {

    public void executar() {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro numero");
        double num1 = scanner.nextDouble();

        System.out.println("Digite o segundo numero");
        double num2 = scanner.nextDouble();

        System.out.println("Digite o terceira numero");
        double num3 = scanner.nextDouble();

        System.out.println("Digite o quarto numero");
        double num4 = scanner.nextDouble();


        double resultado = num1 + num2 + num3 + num4;

        System.out.println("O resultado da soma eh:" + resultado);
    }



}



