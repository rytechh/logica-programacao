package abstracao;

public class Principal {
    public static void main(String[] args) {


        Funcionario joaoPaulo = new Funcionario("Rua das Flores ", "São Paulo ", "27263627 ", "SP "
                , "5352626525-000 ", "João Paulo da Silva ", "352552525 ", "Vendedor ");

        Cliente joana = new Cliente("Rua das rosas ", "Rio de Janeiro ", "RJ ", "44340000 ",
                "Joana Menezes Rodrigues ", "242552525 ");

        System.out.println(joaoPaulo);
        joaoPaulo.mostrarEndereco();
        System.out.println(joana);
        joana.mostrarEndereco();



    }
}
