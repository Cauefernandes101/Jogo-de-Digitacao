/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.fei.model;

/**
 *
 * @author feispcaquino
 */
public class Frase {
    private String frase;

    public Frase(String frase) {
        this.frase = frase;
    }
    //espero que perdoe esse getFrase 
    //foi a melhor forma que achei de retirar a string do objeto frase
    public String getFrase() {
        return this.frase; 
    }
    public boolean compara(String digitado){
    return digitado.equals(frase);
    }
}
