package exercicios;

import java.util.Scanner;

public class Exercicio03 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero para verificar se é par ou impar");
        int number = sc.nextInt();

        sc.close();
    }

    public static int verificarParImpar(int number){
        if (number %2 ==0) {
            System.out.print("o número é par");
        }else{
            System.out.print("o número é impar");
        }
        return number;
    }
}
