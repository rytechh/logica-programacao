package etapaconstrucao;

public class PlantaCasa implements Construcao {


    public int metragem;
    public int numeroQuartos;
    public int numeroBanheiros;
    public String cor;
    public String material;


    public void construir() {
        System.out.println("A casa foi construída, as características são essas: ");
        System.out.println("Metragem: " + metragem);
        System.out.println("Número de quartos: " + numeroQuartos);
        System.out.println("Número de banheiros: " + numeroBanheiros);
        System.out.println("Material: " + material);

    }

    public void pintar() {
        System.out.println("A casa foi pintada de " + cor);
    }

    public int somarMetragem() {

        return metragem * numeroBanheiros + numeroQuartos;
    }

    public void mudarCorParede(String novaCor) {
        cor = novaCor;
        pintar();
    }

    public void alterarCaracteristicas(int metros, int quartos, int banheiros, String mat) {
        metragem = metros;
        numeroQuartos = quartos;
        numeroBanheiros = banheiros;
        material = mat;
        construir();
    }

    public static void main(String[] args) {


        PlantaCasa casa = new PlantaCasa();


        casa.numeroBanheiros = 2;
        casa.numeroQuartos = 3;
        casa.metragem = 70;
        casa.material = "Tijolo";
        casa.cor = "Cinza";

        casa.construir();

        casa.pintar();

        casa.mudarCorParede("Branco");

        casa.alterarCaracteristicas(100, 2, 2, "Madeira");

        int resultado = casa.somarMetragem();
        System.out.println(resultado);

        PlantaCasa casaVizinho = new PlantaCasa();
        casaVizinho.metragem = 200;
        casaVizinho.material = "Alvenaria";
        casaVizinho.numeroBanheiros = 1;
        casaVizinho.numeroQuartos = 1;
        casaVizinho.cor = "Amarela";

        casaVizinho.construir();
        casaVizinho.pintar();


    }

    @Override
    public void constuir() {

    }

    @Override
    public void pintar(String cor) {

        System.out.println("Pintando a Casa com a cor: " + cor);
    }

    @Override
    public int calcularCustoConstrucao(int custoPorMetro) {

        return metragem + custoPorMetro;
    }
}


