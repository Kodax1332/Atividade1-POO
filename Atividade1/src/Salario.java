import java.util.Scanner;

public class  Salario {

    public void executar() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o salário do Funcionario:");
        double salario = scanner.nextDouble();

        double gratificacao = salario * 0.05;
        double imposto = salario * 0.07;

        double salarioReceber = salario + gratificacao - imposto;

        System.out.println("Gratificação: " + gratificacao);
        System.out.println("Imposto: " + imposto);
        System.out.println("Salário final a receber: " + salarioReceber);

    }

}