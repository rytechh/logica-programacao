package logicasequencialcondicional;

public class ExemploRaianElse {

    private double peso;
    private double altura;

    public ExemploRaianElse(double peso, double altura) {
        this.peso = peso;
        this.altura = altura;

    }


    public double calcularIMC() {

        return peso / (altura * altura);
    }

    public String classificarIMC() {

        double imc = calcularIMC();

        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc <= 24.9) {
            return "Peso ideal";
        } else if (imc <= 29.9) {
            return "Acima do peso";
        } else if (imc <= 34.9) {
            return "Obesidade Grau I";
        } else if (imc <= 39.9) {
            return "Obesidade Grau II";
        } else {
            return "Obesidade Grau III";
        }
    }
}