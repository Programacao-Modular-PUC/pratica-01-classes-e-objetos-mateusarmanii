package aula2;

import java.util.Scanner;

public static void main(String[] args) {

    Scanner input = new Scanner(System.in); //DECLARANDO TECLADO;

    System.out.println();

}


public class Pessoa {

    String nome, sobrenome;
    double altura, peso, imc = 0, idade;

    public Pessoa(String nome, String sobrenome, double idade, double altura, double peso, double imc) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
        this.imc = imc;
    }


    public void CalcularIMC() {
        this.imc = this.peso / Math.pow(this.altura, 2);

    } //MÉTODO PARA CALCULAR IMC;

    public String getNome() {
        return nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public double getIdade() {
        return idade;
    }

    public float getImc() {
        return imc;
    }

    public float getAltura() {
        return altura;
    }

    public float getPeso() {
        return peso;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public void setIdade(double idade) {
        this.idade = idade;
    }

    public void setImc(float imc) {
        this.imc = imc;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }
}

