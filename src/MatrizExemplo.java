public class MatrizExemplo {
    
    public static void main(String[] args) {
        
// Declarando e inicializando a matriz com valores
        int[][] notas = {{5,6,8,9}, {7,10,5,8}};
        
// Acessando um elemento específico
        int notasElemento = notas[1][1];
        System.out.println("Imprimindo a nota: " + notasElemento);
        
// Substituindo a nota 5 por 9
        notas[0][0] = 9;
        
// Pegar e printar a quantidade de linhas da matriz

        System.out.println("A quantidade de coluna da primeira linha da matriz é: " + notas[0 ].length);
    }
}
