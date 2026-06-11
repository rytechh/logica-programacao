package logicasequencialcondicional;

import java.util.Scanner;

public class TrabalhandoComStrings {


    public static class StringTest {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String nome = sc.nextLine();
            System.out.println("Nome: " + nome);


            sc.close();


                    String codename = "rytechh";
                    String name = "Raian";
                    int tamanhoString = codename.length();
                    boolean nomesSaoIguais = name.equals("rytechh");


                    System.out.println(" My name is: " + name.toLowerCase() + " \nTamanhoString: " + tamanhoString + "\n Os nomes são iguais: " + nomesSaoIguais);


        }
    }
}






































