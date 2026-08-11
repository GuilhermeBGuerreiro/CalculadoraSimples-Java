//Guilherme Borges

package com.mycompany.calculadora;

import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite qual operacao fazer (somar, subtrair, multiplicar, dividir): ");
        String calculo = leitor.nextLine();

        System.out.println("Digite o primeiro numero para "+ calculo + ":");
        double a = leitor.nextInt();
        System.out.println("Digite o segundo:");
        double b = leitor.nextInt();

        double resultado = 0;
        boolean operacaoPermitida = true;

        if(calculo.equals("somar")){
            resultado = (a + b);
        }
        else if (calculo.equals("subtrair")) {
            resultado = (a - b);
        }
        else if (calculo.equals("multiplicar")){
            resultado = (a * b);
        } 
        else if (calculo.equals("dividir")) {
            resultado = (a / b);
        }
        else {
            System.out.println("A instrucao de calculo nao esta definida, portanto, nao havera operacao");
            operacaoPermitida = false;
        }
        if(operacaoPermitida){
            System.out.println("Resultado: "+resultado );
        }
    }
}