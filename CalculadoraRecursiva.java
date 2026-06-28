public class CalculadoraRecursiva {

    /*
    Recursão: exponenciação a^b sem utilizar Math.pow()
    Se b == 0 --> retorna 1 (regra da matemática).
    /passo rec.: base*potencia(a, b-1)
     */

    public static double potencia(double a, int b) {
        if (b == 0) return 1;
        return a * potencia (a,b-1);

        // Uso: imc - peso / potência(altura,2)
    }

    public static void exibirSeparador() {
        System.out.println("----------------------------------------");
    }
}
