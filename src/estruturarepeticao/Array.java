package estruturarepeticao;

import java.util.Locale;

public class Array {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        // formas de se inicializar o array
//        String[] figurasGeometricas = {"retangulo", "circulo", "quadrado", "triangulo"};
//
//        int[] numerosDaMega = {1, 2, 3, 4, 5};


        double[] mensal = new double[4];
        mensal[0] = 4.500;
        mensal[1] = 9.000;
        mensal[2] = 15.000;
        mensal[3] = 35.000;

        // exemplo com o forEach iterando sobre o array
        // aproveitei para relembrar um pouco do prinF tambem e a formatação de valores com ele
        for (double salario : mensal) {
            System.out.printf(" %.3f \n" , salario);
        }

        // exemplo de como realizar uma mudança de valor no array
//        mensal[2] = 17.000;
//        System.out.println(mensal[2]);

        // exemplo com o for iterando sobre o array
//       for(int salarios = 0; salarios < 4; salarios++){
//
//           System.out.println(mensal[salarios]);


    }

}
