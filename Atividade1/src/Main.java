import java.util.Scanner;

public class Main {




          public static void main (String [] args){
      Scanner scanner = new Scanner(System.in);

              System.out.println("========= MENU ATIVIDADE1 POO ========== ");

              System.out.println("1 -- Questão 1 (Soma)");
              System.out.println("2 -- Questão 2 (Media aritimetica)");
              System.out.println("3 -- Questão 3 (Media ponderada)");
              System.out.println("4 -- Questão 4 (Diminuirsalário)");
              System.out.println("5 -- Questão 5 (Aumentosalário)");
              System.out.println("6 -- Questão 6 (SalarioDINOVOOO)");
              System.out.println("30 -- Sair dessa budega");

              int opcao = scanner.nextInt();

              switch(opcao){

                  case 1:
                      System.out.println("Iniciando Questão 1");
                      Soma soma = new Soma();
                      soma.executar();

                      break;

                  case 2:
                       System.out.println("Iniciando Questão 2");
                       mediaaritmetica mediaaritmetica = new mediaaritmetica();
                       mediaaritmetica.executar();

                       break;

                  case 3:
                      System.out.println("Iniciando Questão 3");
                        Mediaponderada mediaponderada = new Mediaponderada();
                        mediaponderada.executar();


                      break;
                  case 4:
                      System.out.println("Iniciando Questão 4");
                      Diminuirsalário diminuirsalário = new Diminuirsalário();
                      diminuirsalário.executar();
                      break;
                  case 5:
                      System.out.println("Iniciando Questão 5");
                      Novosalario novosalario = new Novosalario();
                      novosalario.executar();

                      break;
                  case 6:
                      System.out.println("Iniciando Questão 6");
                      Salario salario = new Salario();
                      salario.executar();

                      break;
                  case 30:
                    System.out.println("========= SAINDO DO MENU =========");

                      break;

                  default :
                      System.out.println("Opção Invalida");

              }



      }



}


