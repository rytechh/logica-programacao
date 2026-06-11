package contabancaria;

public class Agencia {
    public static void main(String[] args) {

        ContaBancaria minhaConta = new ContaBancaria("Angelica", 500);

        minhaConta.setTitular("Angelica Weiler");
        minhaConta.setSaldo(minhaConta.getSaldo() + 500);

        String titularConta = minhaConta.getTitular();
        double saldoFinal = minhaConta.getSaldo();

        System.out.println("Titular: " + titularConta + "\n Saldo: " + saldoFinal);

        ContaBancaria contaMinhaMae = new ContaBancaria("Maria");

        contaMinhaMae.getTitular();
        contaMinhaMae.getSaldo();

        System.out.println("Titular: " + contaMinhaMae.getTitular() + "\n Saldo: " + contaMinhaMae.getSaldo());




    }
}
