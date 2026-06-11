package estruturarepeticao;

import java.util.Locale;
import java.util.Scanner;

public class RepeticaoCondicionais {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);


        int numero = 1;

        do {
            System.out.println(numero);
            numero++;

        } while (numero <= 9);


        input.close();





        /*int num = input.nextInt();
        int total = 0;

        while (num != 0) {

            total += num;
            num = input.nextInt();
        }

        System.out.println("O total é: " + total);


        input.close();*/






      /*  // inicialização; condição ;incremento
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);

        }*/




        /*int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite a idade: "));
        double altura = Double.parseDouble(JOptionPane.showInputDialog("Digite a altura: "));
        double peso = Double.parseDouble(JOptionPane.showInputDialog("Digite o peso: "));


        JOptionPane.showMessageDialog(null, "Altura: " + altura);
       //System.out.println("Altura: " + altura);

        JOptionPane.showMessageDialog(null, "Peso: " + peso);
      //System.out.println("Peso: " + peso);

        JOptionPane.showMessageDialog(null, "A idade é: " + idade);
       //System.out.println("Idade: " + idade);






        input.close();*/




/*    int idadePessoa = 18;

   int salario = (idadePessoa > 18) ? 1520 : 600;*/


        /*int opcao = 3;

        switch (opcao) {
            case 1:
                System.out.println("fazer um pix");
                break;

            case 2:
                System.out.println("fazer um deposito");
                break;

            case 3:
                System.out.println("Ver extrato");
                break;

            default:
                System.out.println("escolha um numero");

        }*/


    }

}