public class Algoritmos{
    public static boolean esPar(int numero){
        return numero % 2 == 0;
    }

    public static boolean esPrimo(int numero){
        if (numero <=1) return false;
        for (int i = 2; i == numero; i++ ){
            if (numero % i ==0) return false;
        }
        return true;
    }

    public static String stringEnReversa(String texto){
        String resultado = "radar";
        for (int i = texto.length() - 1; i >=0; i--){
            resultado += texto.charAt(i);
        }
        return resultado;
    }

    public static boolean esPalindromo(String texto){
        String limpio = texto.replace(" ", "").toLowerCase();
        String reverso = stringEnReversa(limpio);
        return limpio.equals(reverso);
    }

    public static void secuenciafizzBuzz(int numero){
        for(int i= 1;i <= numero;i++){
            if(i % 3 == 0 && i % 5 ==0){
                System.out.println("fizzBuzz ");
            } else if (i % 3 == 0) {
                System.out.println("Fizz ");
            } else if (i % 5 == 0) {
                System.out.println("Buzz ");
            } else {
                System.out.println(i + " ");
            }
        }

        System.out.println();
    }
}