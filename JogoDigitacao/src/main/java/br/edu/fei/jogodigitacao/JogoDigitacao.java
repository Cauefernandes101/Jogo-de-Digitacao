/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.edu.fei.jogodigitacao;

import br.edu.fei.model.Frase;
import br.edu.fei.view.TelaDigitacao;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


/**
 *
 * @author andrezanon
 */
public class JogoDigitacao {

    public static void main(String[] args) throws IOException {
        TelaDigitacao tela = new TelaDigitacao();
        tela.setVisible(true);
       /* try { 
            BufferedReader br = new BufferedReader(new FileReader("frases.txt")); 
            ArrayList<Frase> frases = new ArrayList<>();
            String linha;
            while ((linha = br.readLine()) != null){
            Frase frase= new Frase(linha);
            frases.add(frase);
            }
            
            
            }
         catch (IOException e) {
                System.out.println("Erro de Leitura");
            }*/
    }
}
