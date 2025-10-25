public class VetorExemplo {
    
    public static void main(String[] args) {
        // Criando um array de frutas (String)
        String[] frutas = new String[4];
        
//Atribuindo valores para as posições específicas (oindicies começam em 0)

        frutas[0] = "Maçã";
        frutas[1] = "Banana";
        frutas[2] = "Laranja";
        frutas[3] = "Manga";
        
// Imprimindo a fruta na posição 2

        System.out.println("A fruta respectiva do índice 2 é: " + frutas[2]);

//Cuidado ao tentar pegr um elemento do vetor com indice maior que o tamnho do mesmo
// System.out.println(frutas[4]); // Isso causará um erro de tempo de        

        
//imprimindo todas as frutas

        System.out.println("\nTodas as frutas:");
        for (int i = 0; i < frutas.length; i++) {
            System.out.println("frutas[" + i + "] = " + frutas[i]);
        }
    }
}
