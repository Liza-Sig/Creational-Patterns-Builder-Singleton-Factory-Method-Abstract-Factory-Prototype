package ru.netology;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        Scanner scanner = new Scanner(System.in);

        logger.log("Запускаем программу");

        logger.log("Просим входные данные пользователя для\n" +
                "списка размера");
        System.out.println("Введите размер списка N: ");
        int listSize = scanner.nextInt();
        System.out.println("Введите верхние границы элементов списка M: ");
        int maxValue = scanner.nextInt();

        logger.log("Создаём и наполняем список");
        List<Integer> list = new ArrayList<>();
        Random random = new Random();

        System.out.println("Вот случайный список: " + list);
        for (int i = 0; i < listSize; i++) {
            int value = random.nextInt(maxValue);
            list.add(value);
        }

        logger.log("Просим пользователя ввести входные данные для фильтра");
        System.out.println("Введите порог для фильтра: ");
        int f = scanner.nextInt();

        Filter filter = new Filter(f);
        List<Integer> filtered = filter.filterOut(list);

        logger.log("Выводим результат на экран");
        String result = filtered.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(" "));
        System.out.println("Отфильтрованный список: " + result);

        logger.log("Завершаем программу");
        scanner.close();
    }
}

