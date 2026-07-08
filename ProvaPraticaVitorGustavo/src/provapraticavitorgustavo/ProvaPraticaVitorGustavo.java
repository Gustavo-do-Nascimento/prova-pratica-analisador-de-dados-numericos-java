// DUPLA: Gustavo Lange do Nascimento e Vitor Gabriel Kreutzfled de Andrade
package provapraticavitorgustavo;

import java.util.Scanner;

public class ProvaPraticaVitorGustavo {

    public static void main(String[] args) {
    
         Scanner scanner = new Scanner(System.in);

        // Vetor para armazenar os números
        int[] numeros = new int[100];
        int quantidade = 0;

        // Entrada dos números
        while (quantidade < 100) {

            System.out.print("Digite um número positivo (ou um negativo para encerrar): ");
            int numero = scanner.nextInt();

            if (numero < 0) {
                break;
            }

            if (numero > 0) {
                numeros[quantidade] = numero;
                quantidade++;
                
            }
        }

        // Lista Vazia
        if (quantidade == 0) {
            System.out.println("\nNenhum dado foi processado.");
            return;
        }

        // Lista dos Completa dos Números
        int soma = 0;
        int maior = numeros[0];
        int menor = numeros[0];

        System.out.println("\n===== LISTA COMPLETA =====");

        for (int i = 0; i < quantidade; i++) {

            System.out.print(numeros[i] + " ");

            soma += numeros[i];

            if (numeros[i] > maior) {
                maior = numeros[i];
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("\n\n===== ESTATÍSTICAS GERAIS =====");
        System.out.println("\nQuantidade: " + quantidade);
        System.out.println("Média: " + (double) soma / quantidade);
        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);

        // Análise individual
        System.out.println("\n===== ANÁLISE INDIVIADUAL DETALHADA =====");

        int quantidadePrimos = 0;
        int maiorPrimo = 0;
        int menorPrimo = 0;

        for (int i = 0; i < quantidade; i++) {

            int numero = numeros[i];

            System.out.println("\nNúmero: " + numero);

            // Par ou ímpar
            if (numero % 2 == 0) {
                System.out.println("Par");
            } else {
                System.out.println("Ímpar");
            }

            // Múltiplo de 3
            if (numero % 3 == 0) {
                System.out.println("É Múltiplo de 3");
            } else {
                System.out.println("Não é múltiplo de 3");
            }

            // Intervalo
            if (numero >= 100 && numero <= 200) {
                System.out.println("Está entre o intervalo de 100 e 200");
            } else {
                System.out.println("Fora do intervalo de 100 e 200");
            }

            // Primo
            int divisores = 0;

            for (int j = 1; j <= numero; j++) {
                if (numero % j == 0) {
                    divisores++;
                }
            }

            if (divisores == 2) {

                System.out.println("Número primo \n--------------------");

                quantidadePrimos++;

                if (quantidadePrimos == 1) {
                    maiorPrimo = numero;
                    menorPrimo = numero;
                }

                if (numero > maiorPrimo) {
                    maiorPrimo = numero;
                }

                if (numero < menorPrimo) {
                    menorPrimo = numero;
                }

            } else {

                System.out.print("Não é primo. Divisores: ");

                for (int j = 1; j <= numero; j++) {
                    if (numero % j == 0) {
                        System.out.print(j + " ");
                    }
                }
                System.out.println("\n--------------------");
            }
        }

        // Números Primos
        System.out.println("\n===== ANÁLISE DE PRIMOS =====");

        if (quantidadePrimos == 0) {

            System.out.println("Nenhum número primo encontrado.");

        } else {

            System.out.println("Quantidade de primos: " + quantidadePrimos);
            System.out.println("Maior primo: " + maiorPrimo);
            System.out.println("Menor primo: " + menorPrimo);

        }

        // Moda
        int maiorFrequencia = 0;

        for (int i = 0; i < quantidade; i++) {

            int frequencia = 0;

            for (int j = 0; j < quantidade; j++) {
                if (numeros[i] == numeros[j]) {
                    frequencia++;
                }
            }

            if (frequencia > maiorFrequencia) {
                maiorFrequencia = frequencia;
            }

        }

        System.out.print("\n ===== ANÁLISE DE FREQUÊNCIA =====");
        System.out.print("\nModa: ");

        for (int i = 0; i < quantidade; i++) {

            boolean repetido = false;

            for (int k = 0; k < i; k++) {
                if (numeros[i] == numeros[k]) {
                    repetido = true;
                }
            }

            if (!repetido) {

                int frequencia = 0;

                for (int j = 0; j < quantidade; j++) {
                    if (numeros[i] == numeros[j]) {
                        frequencia++;
                    }
                }

                if (frequencia == maiorFrequencia) {
                    System.out.print(numeros[i] + ", ");
                }

            }

        }

        System.out.println("\nQuantidade de repetições: " + maiorFrequencia);

        // Mediana
        System.out.print("\n ===== ANÁLISE DE POSIÇÃO =====");
        if (quantidade % 2 == 1) {

            System.out.println("\nMediana: " + numeros[quantidade / 2]);

        } else {

            double mediana = (numeros[(quantidade / 2) - 1] + numeros[quantidade / 2]) / 2.0;
            System.out.println("\nMediana: " + mediana);
        }

        // Fatorial
        System.out.print("\n ===== ANÁLISE DE FATORIAL =====");
        if (menor <= 20) {

            long fatorial = 1;

            for (int i = 1; i <= menor; i++) {
                fatorial = fatorial * i;
            }

            System.out.println("\nFatorial do menor número: " + fatorial);

        } else {

            System.out.println("\nFatorial não calculado. Menor número maior que 20.");

        }
    }
}
