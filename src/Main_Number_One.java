import java.util.*;

public class Main_Number_One {

    public static void main(String[] args) {
        // Тестовые входные данные
        String input = """
                        4
                        1 3
                        3 1
                        4 4
                        7 1
                        """;
        System.out.println(calculate_final_volume(input)); // Ответ: 3

        String input_1 = """
                        10
                        2 1
                        22 10
                        26 17
                        29 2
                        45 20
                        47 32
                        72 12
                        75 1
                        81 31
                        97 7
                        """;
        System.out.println(calculate_final_volume(input_1)); // Ответ: 57

        String input_2 = """
                        3
                        1 8
                        10 11
                        21 5
                        """;
        System.out.println(calculate_final_volume(input_2)); // Ответ: 5
    }
/*
* Алгоритм подсчёта конечного объёма воды
*
* Работа алгоритма:
* 1. Считываем количество событий N из первой строки.
* 2. Инициализируем:
*   - start_time = 0 (начало отсчёта времени)
*   - start_v = 0 (начальный объём воды)
* 3. Проходим по каждому событию:
*   - Получаем время t_w и объём v_w для текущего события
*   - Вычисляем разницу времени difference = t_w - start_time
*   - Если есть вода в начале, уменьшаем её на difference (симуляция расхода воды по времени)
*и не даём объёму стать отрицательным
*   - Добавляем новый объём v_w
*   - Обновляем start_time = t_w
* 4. В конце возвращаем итоговый объём воды
*   - Временная сложность: O(N)
*   - N = количество событий
*   - Алгоритм проходит по каждому событию ровно один раз
*   - Все операции внутри цикла выполняются за O(1)
*/
    private static String calculate_final_volume(String inputStr){
        // Разделяем строки по переводу строки
        String [] volume_replenishment = inputStr.split("\n");
        int N = Integer.parseInt(volume_replenishment[0]);

        int start_time = 0; // Начальное время
        int start_v = 0;    // Начальный объём воды

        // Проходим по каждому событию
        for(int i = 0; i < N; i++){
            // Разделяем строку на время и объём
            String[] part = volume_replenishment[i+1].split(" ");
            int t_w = Integer.parseInt(part[0]); // Время события
            int v_w = Integer.parseInt(part[1]); // Объём пополнения воды

            int difference = t_w - start_time; // Разница во времени с предыдущим событием

            if(start_v > 0){
                start_v = Math.max(0, start_v - difference); // Расход воды за прошедшее время
            }

            start_v += v_w;     // Добавляем пополнение
            start_time = t_w;   // Обновляем текущее время
        }

        return String.valueOf(start_v); // Итоговый объём воды
    }
}

/* Временная сложность
   O(N), потому что:
   Цикл for проходит по всем событиям ровно один раз.
   Все действия внутри цикла выполняются за O(1).
   Память: O(1) (за исключением хранения строк из входных данных).
 */