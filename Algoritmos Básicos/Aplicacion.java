public class Aplicacion {
    public static void main(String[] args) {
        System.out.println("¿6 es par ?" + Algoritmos.esPar(6));
        System.out.println("¿7 es par ?" + Algoritmos.esPar(7));
        
        System.out.println("¿5 es primo? " + Algoritmos.esPrimo(5));
        System.out.println("¿10 es primo? " + Algoritmos.esPrimo(10));
    
        System.out.println("Reversa de 'Hola'" + Algoritmos.stringEnReversa("hola"));

        System.out.println("¿'Anita lava la tina' es palindromo? " + Algoritmos.esPalindromo("Anita lava la tina"));
        System.out.println("¿'java' es palindromo? " + Algoritmos.esPalindromo("java"));

        System.out.println("Secuencia FizzBuzz hasta  15:");
        Algoritmos.secuenciafizzBuzz(15);
    }
}
