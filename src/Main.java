public class Main {
    public static void main(String[] args) {
        // Тесты
        System.out.println(replacing_numbers("1234", "598"));   // 9534
        System.out.println(replacing_numbers("9876", "123"));   // 9876
        System.out.println(replacing_numbers("1111", "9"));     // 9111
        System.out.println(replacing_numbers("1234", "55"));    // 5234
        System.out.println(replacing_numbers("123", "999"));    // 993
        System.out.println(replacing_numbers("9895486", "999")); // 9999986
        System.out.println(replacing_numbers("111111111111", "1234567990")); // 997654321111
    }
/*
Алгоритм максимизации числа A с использованием цифр из B
Работа алгоритма:
1. Считаем, сколько каждой цифры (0-9) есть в B.
2. Проходим по цифрам A слева направо.
3. Для каждой цифры A[i] ищем наибольшую цифру из B, которая больше A[i].
   - Если такая есть, заменяем A[i] на неё и уменьшаем количество этой цифры в B.
4. Возвращаем новое число A как строку.
Временная сложность: O(n + m)
- n = длина A
- m = длина B
- Счётчик цифр B создаётся за O(m)
- Замена цифр A делается за O(n * 10) = O(n) (константа 10 – это количество возможных цифр)
*/
    public static String replacing_numbers(String A, String B) {
        int[] countB = new int[10];
        // массив для подсчёта каждой цифры B
        for (char c : B.toCharArray()) {
            countB[c - '0']++;
        }

        char[] aChars = A.toCharArray();
        for (int i = 0; i < aChars.length; i++) {
            // ищем наибольшую цифру из B, которая больше текущей цифры A[i]
            for (int d = 9; d > aChars[i] - '0'; d--) {
                if (countB[d] > 0) {
                    aChars[i] = (char) (d + '0');
                    countB[d]--;
                    break;
                    // замену сделали, идём к следующей цифре
                }
            }
        }

        return new String(aChars);
    }
}