package semester1.practice12;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;

public class Task29 {
    public static void run(){
        PrimeNumberGenerator generator = new PrimeNumberGenerator(100);
        Set<Integer> primes = new LinkedHashSet<>();

        System.out.println("Прості числа до 100:");
        for (int prime : generator) {
            primes.add(prime);
        }
        System.out.println("  " + primes);
        System.out.println("Кількість простих чисел: " + primes.size());

        checkGoldbach(primes, 84);
    }

    static void checkGoldbach(Set<Integer> primes, int number) {
        for (int first : primes) {
            int second = number - first;
            if (primes.contains(second)) {
                System.out.println("Гіпотеза Гольдбаха для " + number + ": "
                        + first + " + " + second + " = " + number);
                return;
            }
        }
        System.out.println("Пару простих чисел для " + number + " не знайдено");
    }
}

class PrimeNumberGenerator implements Iterable<Integer> {
    private final int maxLimit;

    PrimeNumberGenerator(int maxLimit) {
        this.maxLimit = maxLimit;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            private int nextPrime = findNextPrime(2);

            @Override
            public boolean hasNext() {
                return nextPrime <= maxLimit;
            }

            @Override
            public Integer next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int result = nextPrime;
                nextPrime = findNextPrime(result + 1);
                return result;
            }
        };
    }

    private int findNextPrime(int from) {
        for (int candidate = Math.max(2, from); candidate <= maxLimit; candidate++) {
            if (isPrime(candidate)) {
                return candidate;
            }
        }
        return maxLimit + 1;
    }

    private static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
