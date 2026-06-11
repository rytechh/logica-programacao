package logicasequencialcondicional;

import java.util.Locale;
import java.util.Scanner;

public class Media {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.println("Digite a sua primeira nota: ");
        double nota1 = sc.nextDouble();
        System.out.println("Digite a sua segunda nota: ");
        double nota2 = sc.nextDouble();
        System.out.println("Digite a sua terceira nota: ");
        double nota3 = sc.nextDouble();


        double media = (nota1 + nota2 + nota3) / 3;
        System.out.println(nota1 + nota2 + nota3);
        System.out.println(media);

        if (media >= 7.0) {
            System.out.println("Aprovado!! ");
        } else if (media >= 5.0) {
            System.out.println("Recuperação! ");
        } else {
            System.out.println("Reprovado!!! ");
        }


        sc.close();


//        double total = 0;
//      for (int i = 1; i <= nota; i++) {
//            System.out.println("As respectivas notas sao " + i + ":");
//            double media = sc.nextDouble();
//            double calculo = media / 3;
//        }


    }
}
