package logicasequencialcondicional;

public class Casting {
    public static void main(String[] args) {


//        int contadorDoWhile = 0;
//
//        do {
//            System.out.println("contador do while " + contadorDoWhile);
//            contadorDoWhile++;
//        } while (contadorDoWhile < 5);


//        int contador = 0;
//
//        while (contador <= 9) {
//            System.out.println(contador);
//            contador++;
//        }


//        int x = 10;
//        int y = 2;
//        int resultado = x / y;
//        System.out.println("Resultado: " + resultado);

        // Exemplo de Operador ternário. Expressão ternaria.
//        int idade = 17;
//
//       String mensagem = (idade >= 18) ? "Você já pode votar! " : "você não pode votar! ";
//       System.out.println(mensagem);


        //Casting começa aqui. A conversão de tipos.
//        double numero = 12.5;
//        int numeroInt = (int) numero;

        // Conversão simples, do menor (int) para o maior (double)
//        int i = 10;
//        double d = i;
//
//        String numeroString2 = "123456";



        Integer numeroInteger = 10;
        String numeroString = numeroInteger.toString();
        System.out.println(numeroString + " " + numeroInteger);

        String nome = "1234567";
        Integer nomeInteger = Integer.parseInt(nome);
        System.out.println(nomeInteger);

        Long numeroLong = 23L;
        String numeroLongString = numeroLong.toString();
        System.out.println(numeroLongString);

        String numeroString2 = "50";
        Long numeroLong2 = Long.parseLong(numeroString2);
        System.out.println(numeroLong2);




// convertendo de String para Integer
//        Integer numeroConvertido = Integer.parseInt(numeroString2);


    }








}
