package exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        boolean opcao;

        do {
            System.out.print("Digite seu peso: ");
            double peso = sc.nextDouble();
            System.out.print("Digite seu altura: ");
            double altura = sc.nextDouble();

            double imc = calcularIMC(peso,altura);
            verificarFaixa(imc);
            opcao = verificarOpcao(sc);
        }while(opcao);

        sc.close();
    }

    public static boolean verificarOpcao(Scanner sc){
        System.out.println("Deseja realizar uma nova operação? (S ou N) ");
        return !sc.next().toUpperCase(Locale.ROOT).equals("N");
    }

    public static double calcularIMC(double peso, double altura){
        return peso / Math.pow(altura,2);
    }

    public static void verificarFaixa(double imc){
        if (imc >= 18.5 && imc <=24.9){
            System.out.printf("Você está dentro do peso ideal (18.5 - 24.9) : %.2f%n", imc);
        }else {
            System.out.printf("Você está fora do peso ideal (18.5 - 24.9) seu peso: %.2f%n ", imc);
        }
    }
}