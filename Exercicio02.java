package exercicios;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        /* -- variáveis -- */
        double numberOne;
        double numberTwo;
        String operation;
        boolean confirm;

        do {
            System.out.println("Digite o valor um: ");
            numberOne = lerNumero(scanner);

            System.out.println("Digite uma operação( +, -, /, *): ");
            operation = scanner.next();

            System.out.println("Digite o valor dois: ");
            numberTwo = lerNumero(scanner);

            System.out.println("Resultado: "+calcularOperacao(numberOne,numberTwo,operation));

            confirm = verificarNovaOperacao();
        }while(confirm);
        scanner.close();
    }

    /* --- verificar erros do usuário ---  */
    public static double lerNumero(Scanner scanner){
        while (true) {

            try{
                return scanner.nextDouble();
            }catch (InputMismatchException e){
                System.out.println("Erro! Digite um número válido");
                scanner.next();
            }
        }
    }

    // metodo para verificar se quer uma nova operação, usando boolean para negar o true caso for N.
    public static boolean verificarNovaOperacao(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Deseja realizar uma nova operação? (S ou N) ");
        return !sc.nextLine().toUpperCase().equals("N");
    }

    // metodo para fazer calculos simples, usando switch-case.
    public static double calcularOperacao(double numberOne, double numberTwo, String operation) {
        double respostaCalculo = 0.0;
        switch (operation) {
            case "+":
                respostaCalculo = numberOne+numberTwo;
            break;
            case "-":
                respostaCalculo = numberOne-numberTwo;
                break;
            case "*":
                respostaCalculo = numberOne*numberTwo;
                break;
            case "/":
                if(numberTwo==0){
                    System.out.println("Erro: divisão por zero");
                }else{
                    respostaCalculo = numberOne/numberTwo;
                }
                break;
            default:
                System.out.println("Operação invalida");
                break;
            }
        return respostaCalculo;
    }
}