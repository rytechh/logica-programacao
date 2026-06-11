package excecao.verificada;

import javax.imageio.IIOException;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class LeitorDocumentos {
    public static void main(String[] args) {

        BufferedReader bufferedReader = null;

        try {
            bufferedReader = new BufferedReader(
                    new FileReader("C:\\Users\\raian\\OneDrive\\Área de Trabalho\\Rytech\\TextoRaian.txt"));
            //Ler linha por linha
            // null == inexistente
            String linha;
            while ((linha = bufferedReader.readLine()) != null) {
                System.out.println(linha);
            }


        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo " + e.getMessage());
            throw new RuntimeException(e);
        }


    }
}
