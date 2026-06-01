/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.fei.controller;

import br.edu.fei.model.Frase;
import br.edu.fei.view.TelaDigitacao;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;


/**
 * 
 * @author feispcaquino
 */
public class Controller {
    private TelaDigitacao view;
    private ArrayList<Frase> frases;
    private static int i;
    private static int a;
    
    public Controller(TelaDigitacao view) {
        this.view = view;
        
        ArrayList<Frase> frases = new ArrayList<>();
        try { 
            BufferedReader br = new BufferedReader(new FileReader("frases.txt")); 
            
            String linha;
            while ((linha = br.readLine()) != null){
            Frase frase= new Frase(linha);
            frases.add(frase);
            }
            }
         catch (IOException e) {
                System.out.println("Erro de Leitura");
            }
        
        this.frases=frases;
        this.i=0;
        this.a=0;
    }
    public static void contador(){
    i++;
    }
    public static void contadorAcertos(){
    a++;
    }
    public void frase() throws IOException {
        if (i >= frases.size()) {
            end();
            return;
        }
        view.getFraseLabel().setText(frases.get(i).getFrase());
        
    }
        
    public void comparaFrase(String digitado) throws IOException {
        System.out.println("Frase correta: [" + frases.get(i).getFrase() + "]");
        System.out.println("Digitado: [" + digitado + "]");
        if (frases.get(i).compara(digitado)){
        contadorAcertos();
        JOptionPane.showMessageDialog(this.view, "Frase Correta!");
        }else {JOptionPane.showMessageDialog(this.view, "Frase Incorreta!");}
        contador();
        frase();
        view.getTextoDigitadoArea().setText("");
        view.getTextoDigitadoArea().requestFocus();
    }
    public void end(){
        int MaxP=0; 
        try { 
                BufferedReader br = new BufferedReader(new FileReader("score.txt")); 

                String linha;
                linha = br.readLine();
                if (linha != null){
                    MaxP=Integer.parseInt(linha.trim());
                    
                }else{MaxP=0;}
                }
             catch (IOException e) {
                    System.out.println("Erro de Leitura");
                }
        
        JOptionPane.showMessageDialog(
             null,
            "Pontuação: " + a +
            "\nRecorde: " + MaxP
            );

            view.dispose();
        if (MaxP<a){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("score.txt"))) {
            if (MaxP<a){MaxP=a;}
                bw.write(Integer.toString(a));
                System.out.println("recorde registrado!");
            } catch (IOException e) {
                System.err.println("Erro ao escrever: " + e.getMessage());
            }
        }
        
        }
        
}
