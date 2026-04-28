//Nome: Marcos Schuart Nobre de Lima Palhares
//Matrícula: 1261931350

public class Exercicio04 {
    
    public static int contarPares(int[] numeros) {
        int contador = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) { 
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {
        int[] entrada1 = {1, 2, 3, 4, 5, 6};
        int[] entrada2 = {10, 20, 30};
        int[] entrada3 = {1, 3, 5, 7};

        System.out.println("Quantidade de pares: " + contarPares(entrada1));
        System.out.println("Quantidade de pares: " + contarPares(entrada2));
        System.out.println("Quantidade de pares: " + contarPares(entrada3));
    }
}
