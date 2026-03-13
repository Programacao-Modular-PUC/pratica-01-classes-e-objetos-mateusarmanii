package aula2;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import javax.sound.midi.Soundbank;
import javax.swing.plaf.synth.SynthTextAreaUI;
import java.sql.SQLOutput;
import java.util.Scanner;


public class Aula2 {

    public static void main(String[] args) {

        double h, c1, c2, area;

        Scanner input = new Scanner (System.in);
        System.out.println("digite o valor do cateto 1:");
        c1 = input.nextDouble();

        System.out.println("digite o valor do cateto 2:");
        c2 = input.nextDouble();

        h = Math.sqrt(Math.pow(c1 , 2) + Math.pow(c2 , 2));

        area = (c1*c2)/2;

        System.out.println("Este é o valor da hipotenusa: " + h);
        System.out.println("Este é o valor da area: " + area);
    }
    
}
