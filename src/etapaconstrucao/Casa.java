package etapaconstrucao;

import java.util.Locale;
import java.util.Scanner;

public class Casa {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int somaTotalIdade = 0;

        for (int i = 0; i < 3; i++)

            System.out.println("Digite a idade da " + (i + 1) + "ª pessoa: ");

        int idadeRecebida = Integer.parseInt(sc.nextLine());

        somaTotalIdade = somaTotalIdade + idadeRecebida;


//        System.out.println("Digite sua idade: ");
//        int idade = Integer.parseInt(sc.nextLine());
//
//        System.out.println("Digite sua altura: ");
//        double altura = Double.parseDouble(sc.nextLine());
//
//
//        System.out.println("Digite seu nome: ");
//        String nome = sc.nextLine();
//
//
//        System.out.println("Idade: " + idade);
//        System.out.println("Altura: " + altura);
//        System.out.println("Nome: " + nome);

                sc.close();


//        PlantaCasa casa = new PlantaCasa();
//
//        casa.numeroBanheiros = 2;
//        casa.numeroQuartos = 3;
//        casa.metragem = 70;
//        casa.material = "Tijolo";
//        casa.cor = "Cinza";
//
//        //Chamada da função, (métod) de ordem;
//        casa.construir();
//
//
//        casa.pintar();


    }
}
