package excecao.naoverificada;

import excecao.ConflictException;

import java.util.Scanner;

public class VerificaCPF {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite seu CPF:");

        String verificaCPF = verificaCPF(input.nextLine());
        System.out.println(verificaCPF);

        input.close();

    }

    public static String verificaCPF(String cpf) {
        try {

            if (cpf.equals("0001234000545"))
                throw new ConflictException("CPF já cadastrado no sistema! " + cpf);

            else {
                return "CPF cadastrado com sucesso! ";
            }

        } catch (ConflictException e) {
            throw new ConflictException("CPF já cadastrado no sistema! ");


        }
    }
}

