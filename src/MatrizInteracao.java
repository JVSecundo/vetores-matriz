public class MatrizInteracao {
    
    public static void main(String[] args) {
        
// Matriz 3x3

        int[][] tabela = new int[3][3];
        
        for (int linha = 0; linha < tabela.length; linha++) {
            for (int coluna = 0; coluna < tabela[linha].length; coluna++) {
                tabela[linha][coluna] = (linha * 3) + (coluna + 1);
            }
        }
        
//Exibindo os valores da matriz

        System.out.println("Matriz 3x3:");
        for (int linha = 0; linha < tabela.length; linha++) {
            for (int coluna = 0; coluna < tabela[linha].length; coluna++) {
                System.out.print(tabela[linha][coluna] + "\t");
            }
            System.out.println();
        }
    }
}