package ru.axel;

import static ru.axel.DigitStylizer.calculateAge;
import static ru.axel.DigitStylizer.getDayOfWeek;
import static ru.axel.DigitStylizer.isLeapYear;
import static ru.axel.DigitStylizer.printDateIn7Segment;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Программа стилистического преобразования чисел ===");
            System.out.println();
            System.out.print("Введите день рождения (1-31): ");
            int day = scanner.nextInt();

            System.out.print("Введите месяц рождения (1-12): ");
            int month = scanner.nextInt();

            System.out.print("Введите год рождения: ");
            int year = scanner.nextInt();

            LocalDate date = LocalDate.of(year, month, day);

            System.out.println();
            System.out.println("=".repeat(50));
            System.out.println("РЕЗУЛЬТАТЫ:");
            System.out.println("=".repeat(50));

            String weekday = getDayOfWeek(date);
            System.out.println("День недели вашего рождения: " + weekday);

            if (isLeapYear(year)) {
                System.out.println(year + " год был високосным");
            } else {
                System.out.println(year + " год не был високосным");
            }

            int age = calculateAge(date);
            if (age >= 0) {
                System.out.println("Ваш возраст: " + age + " лет");
            } else {
                System.out.println("Не удалось вычислить возраст");
            }

            System.out.println();
            System.out.println("=".repeat(50));
            System.out.println("Дата рождения в стилистическом формате:");
            System.out.println("=".repeat(50));
            printDateIn7Segment(day, month, year);

        } catch (java.time.DateTimeException e) {
            System.out.println("Ошибка: Введена некорректная дата!");
        } catch (java.util.InputMismatchException e) {
            System.out.println("Ошибка: Пожалуйста, введите корректные числовые значения!");
        } catch (Exception e) {
            System.out.println("Произошла ошибка: " + e.getMessage());
        }
    }

}
