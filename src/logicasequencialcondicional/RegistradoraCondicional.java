package logicasequencialcondicional;

import java.util.Locale;
import java.util.Scanner;

public class RegistradoraCondicional {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.print("Quantos produtos você vai comprar? ");
        int quantidade = sc.nextInt();

        double total = 0;
        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Preço do produto " + i + ": ");
            double preco = sc.nextDouble();
            total += preco;
        }

        if (total >= 100) {
            double desconto = total * 0.10;
            double totalComDesconto = total - desconto;
            System.out.printf("Você ganhou 10%% de desconto! Valor final: R$ %.2f%n", totalComDesconto);
        } else {
            System.out.printf("Valor total da compra é de: R$ %.2f%n", total);
        }

        sc.close();
    }
}


