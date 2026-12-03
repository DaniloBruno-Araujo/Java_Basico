/*
Exercício 09 - Casting
Crie a classe Exercicio09. Converta explicitamente o double 9.8 para int. Explique em comentário o que
aconteceu com a parte decimal.
*/

public class Exercicio09 {
    public static void main(String[] args) {
        double valorDecimal = 9.8;
        int valorInteiro = (int) valorDecimal;
        // A parte decimal (.8) foi descartada (truncada), sem arredondamento, resultando em 9.

        System.out.println(valorInteiro);
    }
}
