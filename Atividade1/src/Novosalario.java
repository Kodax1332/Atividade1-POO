
import java.util.Scanner;

public class Novosalario {


    public void executar(){

               Scanner scanner = new Scanner(System.in);

                  System.out.println("Digite o salário do funcionario");
                  double salario = scanner.nextDouble();

                  System.out.println("Digite o percentual de aumento do novo salário");
                  double percentual  = scanner.nextDouble();


        double aumento = salario * (percentual / 100);

        double novoSalario = salario + aumento;


        System.out.println("Valor do aumento: " + aumento);
        System.out.printf("O novo salário será de: ", novoSalario);
    }


}
