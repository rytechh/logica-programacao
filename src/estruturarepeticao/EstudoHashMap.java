package estruturarepeticao;

import java.util.HashMap;
import java.util.Map;

public class EstudoHashMap {
    public static void main(String[] args) {


        HashMap<String, Double> notasAlunos = new HashMap<>();
        notasAlunos.put("Alice", 10.5);
        notasAlunos.put("Mateus", 8.0);
        notasAlunos.put("Maria", 9.9);

        // Duas formas de iterar sobre o for, sendo que apenas devemos usar aquela que melhor entendermos.
        // As duas cumprem o mesmo papel. Tanto a do KeySet quanto a do Map.Entry
        for (String nome : notasAlunos.keySet()) {
            double nota = notasAlunos.get(nome);
            System.out.println(nome + ": " + nota);
        }

        for (Map.Entry<String, Double> entry : notasAlunos.entrySet()) {
            String nome = entry.getKey();
            Double nota = entry.getValue();
            System.out.println(nome + ": " + nota);
        }

        // Diferença entre o HashMap e o TreeMap é que basicamente no tree tem como puxarmos para descobrirmos quem esta em chaves específicas
        // Exemplo disso é o first.key e o lastKey
        System.out.println("A primeira chave é: " + notasAlunos); //notasAluns.FirstKey (daria erro)

        double nota = notasAlunos.get("Alice");
        System.out.println("A nota da Alice é: " + nota);




    }
}
