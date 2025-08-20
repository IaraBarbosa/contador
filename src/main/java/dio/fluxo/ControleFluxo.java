package dio.fluxo;

import java.util.Scanner;

public class ControleFluxo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro parâmetro: ");
        int numero1 = sc.nextInt();
        System.out.print("Digite o segundo parâmetro: ");
        int numero2 = sc.nextInt();

        try {
            contar(numero1, numero2);
        } catch (ParametrosInvalidosException e) {
            System.out.println("O segundo parâmetro deve ser maior que o primeiro");
        } finally {
            sc.close();
        }
    }

    private static void contar(int numero1, int numero2) throws ParametrosInvalidosException {
        if (numero1 >= numero2) {
            throw new ParametrosInvalidosException();
        }

        int contagem = numero2 - numero1;
        for (int i = 1; i <= contagem; i++) {
            System.out.println("Imprimindo o número " + i);
        }
    }
}