import java.util.Scanner;


public class Diminuirsalário {

        public void executar(){

            Scanner scanner = new Scanner(System.in);
             System.out.println("Digite o valor do salario do funcionario ");
             double valor = scanner.nextDouble();

            double aumento  = 25.0;
            double valorAumento = valor * (aumento / 100);
            double novoSalario = valor + valorAumento;



            System.out.printf("O novo salário será: R$ %.2f\n", novoSalario);
        }




}
