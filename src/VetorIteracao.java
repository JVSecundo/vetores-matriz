//vetor com 5 idades

public class VetorIteracao {
    
    public static void main(String[] args) {
        
        int[] idades = new int[5];
        
        idades[0] = 18;
        idades[1] = 25;
        idades[2] = 30;
        idades[3] = 42;
        idades[4] = 55;
        
// Imprimindo todas as idades de forma tradicional


        System.out.println("Idades cadastradas:");
        for (int i = 0; i < idades.length; i++) {
            System.out.println("Posição " + i + ": idade " + idades[i] + " anos");
        }
        
//percorrendo o vetor utilizando for-each (não traz índice)

        System.out.println("\nPercorrendo com for-each:");
        for (int idade : idades) {
            System.out.println("Idade encontrada: " + idade + " anos");
        }
    }
}
