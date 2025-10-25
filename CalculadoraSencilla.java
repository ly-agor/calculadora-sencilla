package com.mycompany.calculadorasencilla;

import java.util.Scanner;

public class CalculadoraSencilla {

    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("CALCULADORA BÁSICA");
        
        //Pedimos al usuario que introduzca el primer número para la operación
        System.out.println("Introduce el primer número: ");
        double num1 = entrada.nextDouble();
        
        //Pedimos al usuario que introduzca el segundo número
        System.out.println("Introduce el segundo número: ");
        double num2 = entrada.nextDouble();
        
        //Le indicamos que elija la operación que quiere realizar
        System.out.println("¿Elige la operación: +, -, *, /");
        String operacion=entrada.next();
        double resultado=0;
        
        //Abrimos un switch
        switch(operacion){
            case "+":
                resultado=num1+num2;
                break;
            case "-":
                resultado=num1-num2;
                break;
            case "*":
                resultado=num1*num2;
                break;
            case "/":
                if (num2!=0){
                    resultado=num1/num2;
                }
                else{
                    System.out.println("Error: división entre 0");
                }
                break;
            default:
                System.out.println("Operación no válida");
        }
        
        //Imprimimos el resultado
        System.out.println("El resultado de la operación es: " + resultado);
        
        
    }
}
