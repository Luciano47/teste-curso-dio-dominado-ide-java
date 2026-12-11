// Dominando a IDE Java - exercicio com arrays
// Ordenacao, maior, menor e media de um conjunto de notas.
import java.util.Arrays;

public class DominandoIde {

    static double media(double[] valores) {
        double soma = 0;
        for (double v : valores) soma += v;
        return soma / valores.length;
    }

    static double maior(double[] valores) {
        double m = valores[0];
        for (double v : valores) if (v > m) m = v;
        return m;
    }

    static double menor(double[] valores) {
        double m = valores[0];
        for (double v : valores) if (v < m) m = v;
        return m;
    }

    static int aprovados(double[] notas, double notaMinima) {
        int total = 0;
        for (double n : notas) if (n >= notaMinima) total++;
        return total;
    }

    public static void main(String[] args) {
        double[] notas = {7.5, 9.0, 5.5, 8.0, 6.0, 10.0, 4.5, 8.5};

        System.out.println("=== Dominando a IDE Java: arrays ===");
        System.out.println("Notas originais: " + Arrays.toString(notas));

        double[] ordenadas = notas.clone();
        Arrays.sort(ordenadas);
        System.out.println("Notas ordenadas: " + Arrays.toString(ordenadas));
        System.out.printf("Maior nota: %.1f%n", maior(notas));
        System.out.printf("Menor nota: %.1f%n", menor(notas));
        System.out.printf("Media da turma: %.2f%n", media(notas));
        System.out.println("Aprovados (nota >= 6): " + aprovados(notas, 6.0)
                + " de " + notas.length);

        // Teste simples das funcoes
        boolean ok = maior(notas) == 10.0 && menor(notas) == 4.5
                && Math.abs(media(notas) - 7.375) < 0.001
                && aprovados(notas, 6.0) == 6;
        System.out.println(ok ? "TESTE OK" : "TESTE FALHOU");
        if (!ok) System.exit(1);
    }
}
