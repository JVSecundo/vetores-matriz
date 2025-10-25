package atividade;

import java.util.Random;

public class atv1e2 {
    
    public static void main(String[] args) {
        
// ATIVIDADE 1: Vetor com 10 posições

        System.out.println("=== ATIVIDADE 1 ===");
        int[] numeros = new int[10];
        Random random = new Random();
        
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(101);
        }
        
        System.out.println("Valores gerados:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posição " + i + ": " + numeros[i]);
        }
        
//Eencontrando o maior valor 
        int maior = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }
        
        System.out.println("\nO maior valor gerado é: " + maior);
        
        
// ATIVIDADE 2: Matriz 4x4

        System.out.println("\n=== ATIVIDADE 2 ===");
        int[][] matriz = criarMatriz();
        imprimirMatriz(matriz);
        int soma = somarMatriz(matriz);
        System.out.println("\nA soma de todos os valores da matriz é: " + soma);
    }
    
//esse método cria e preenche a matriz 4x4 com números aleatórios de 0 a 50

    public static int[][] criarMatriz() {
        int[][] matriz = new int[4][4];
        Random random = new Random();
        
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                matriz[linha][coluna] = random.nextInt(51);
            }
        }
        
        return matriz;
    }
    
//imprimindo a matriz
    public static void imprimirMatriz(int[][] matriz) {
        System.out.println("Matriz 4x4 gerada:");
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                System.out.print(matriz[linha][coluna] + "\t");
            }
            System.out.println();
        }
    }
    
//soma todos os valores da matriz
    public static int somarMatriz(int[][] matriz) {
        int soma = 0;
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                soma += matriz[linha][coluna];
            }
        }
        return soma;
    }
}
