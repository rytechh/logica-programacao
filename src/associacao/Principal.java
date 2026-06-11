package associacao;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Principal {
    public static void main(String[] args) {

        Carro fusca = new Carro(20);
        fusca.mostrarCilindradas();



        Funcionarios joao = new Funcionarios("João");
        Funcionarios joana = new Funcionarios("Joana");
        Funcionarios mateus = new Funcionarios("Mateus");

        List<Funcionarios> listaFuncionarios = new ArrayList<>();
        listaFuncionarios.add(joao);
        listaFuncionarios.add(joana);
        listaFuncionarios.add(mateus);

        Departamento ti = new Departamento("TI", listaFuncionarios);
        ti.mostrarFuncionarios();

        Departamento marketing = new Departamento("Marketing", Collections.emptyList());
        marketing.mostrarFuncionarios();


    }

}
