package estruturarepeticao;

import java.util.ArrayList;
import java.util.List;

public class EstudoArrayList {
    public static void main(String[] args) {

        List<String> listaDeCompras = new ArrayList<>();
        listaDeCompras.add("Mamão");
        listaDeCompras.add("Sabão em Pó");
        listaDeCompras.add("Macarrão");

        // Uma forma de incluir um item na lista e em qualquer posição que quisermos, e nesse caso foi entre o mamão e o sabão
        listaDeCompras.add(1, "Banana");

        for (String item : listaDeCompras) {
            System.out.println(item);

        }

        // Uma forma de saber qual o item que está em tal posição da nossa lista
        String item = listaDeCompras.get(3);
        System.out.println("Na posição 3 temos o item: " + item);

        // Uma forma de remover um item da nossa lista e funciona tanto com o numero quanto com o nome
        listaDeCompras.remove(3);

        // Verificar se a nossa lista está vazia ou não
        boolean eVazia = listaDeCompras.isEmpty();
        // Verificar o tamanho da lista
        int tamanho = listaDeCompras.size();
        // Verificar se tem tal item na lista ou não
        boolean contem = listaDeCompras.contains("Arroz");

        System.out.println("A lista está vazia? " + eVazia + ", Qual o tamanho da lista? " + tamanho + ", Temos " +
                "Arroz na lista? " + contem);

        //forma de limpar uma lista
//        listaDeCompras.clear();
//        System.out.println("A lista de compras está vazia? " + listaDeCompras.isEmpty());

        // -> esse simbolo é uma function
        listaDeCompras.forEach(produto -> System.out.println(produto));




    }

}

