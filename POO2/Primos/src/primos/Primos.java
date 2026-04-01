package primos;

import java.util.ArrayList;
import java.util.List;

public class Primos {

    // Versão ingênua
    static boolean isPrimeNaive(Long n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Versão otimizada
    static boolean isPrimeOptimized(Long n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    // Função para medir tempo médio
    static double medirTempo(Runnable func, int repetitions) {
        // Warm-up (esquenta a JVM)
        for (int i = 0; i < 10_000; i++) {
            func.run();
        }

        // Medição real
        long start = System.nanoTime();
        for (int i = 0; i < repetitions; i++) {
            func.run();
        }
        long end = System.nanoTime();

        return (end - start) / (double) repetitions; // média em ns
    }

    public static void main(String[] args) {
        List<Long> numbers = new ArrayList<>();

        for (int i = 1; i < 1000000000; i += 100000000) {
            long value = (long) Math.pow(2, i);
            numbers.add(value);
        }

        int repetitions = 1000; // repetições para cada número

        System.out.printf("%10s | %15s | %15s\n", "Número", "Ingênuo (ns)", "Otimizado (ns)");
        System.out.println("-----------------------------------------------------------");

        for (Long n : numbers) {
            final Long num = n;
            boolean[] dummy = new boolean[1]; // pra evitar otimização

            double naiveTime = medirTempo(() -> dummy[0] = isPrimeNaive(n), repetitions);
            double optTime = medirTempo(() -> dummy[0] = isPrimeOptimized(n), repetitions);

            System.out.printf("%10d | %15.2f | %15.2f\n", num, naiveTime, optTime);
        }
    }
}
