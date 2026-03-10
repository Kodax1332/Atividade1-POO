


import java.util.Scanner;


 class mediaaritmetica {

    public void executar(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a primeira nota");
        double nota1 = scanner.nextDouble();

        System.out.println("Digite a segunda nota");
        double nota2 = scanner.nextDouble();

        System.out.println("Digite a terceira nota");
        double nota3 = scanner.nextDouble();


        double resultado = 3/(nota1 + nota2 + nota3);


        System.out.println("Ah média das notas eh:" + resultado);
    }





}
