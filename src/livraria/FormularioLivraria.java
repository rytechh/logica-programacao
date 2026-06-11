package livraria;

public class FormularioLivraria {
    public static void main(String[] args) {

        Livraria alugarLivro = new Livraria("Raian Oliveira", "raianros09@gmail.com", "074.860.895-80",
                0210,
                9812028);


        alugarLivro.setNome("Rytechh");
        alugarLivro.setEmail("rytech21@gmail.com");

        String aluguelLivro = alugarLivro.getNome();
        String aluguel = alugarLivro.getEmail();

        System.out.println("Nome: " + alugarLivro.getNome() + "\n Email: " + alugarLivro.getEmail());


        Livraria estudanteAlugando = new Livraria("Lore", "leuraloura1410@gmail.com", "242452",
                0325, 7598232);

         estudanteAlugando.setEmail("leuraloura2109@");
         String estudanteLore = estudanteAlugando.getEmail();


        System.out.println("Nome: " + estudanteAlugando.getNome() + "\n Email: " + estudanteLore);


    }
}


