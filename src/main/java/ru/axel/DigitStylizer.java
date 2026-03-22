package ru.axel;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DigitStylizer {

    public static String getDayOfWeek(LocalDate date) {
        try {
            DayOfWeek dayOfWeek = date.getDayOfWeek();

            return switch (dayOfWeek) {
                case MONDAY -> "Понедельник";
                case TUESDAY -> "Вторник";
                case WEDNESDAY -> "Среда";
                case THURSDAY -> "Четверг";
                case FRIDAY -> "Пятница";
                case SATURDAY -> "Суббота";
                case SUNDAY -> "Воскресенье";
            };
        } catch (Exception e) {
            return "Некорректная дата";
        }
    }

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static int calculateAge(LocalDate date) {
        try {
            LocalDate today = LocalDate.now();
            return (int) ChronoUnit.YEARS.between(date, today);
        } catch (Exception e) {
            return -1;
        }
    }

    private static String[] getDigitPattern(char digit) {
        String[][] patterns = {
                // 0
                {
                        " *** ",
                        "*   *",
                        "*   *",
                        "*   *",
                        " *** "
                },
                // 1
                {
                        "  *  ",
                        " **  ",
                        "  *  ",
                        "  *  ",
                        " *** "
                },
                // 2
                {
                        " *** ",
                        "    *",
                        " *** ",
                        "*    ",
                        " *** "
                },
                // 3
                {
                        " *** ",
                        "    *",
                        " *** ",
                        "    *",
                        " *** "
                },
                // 4
                {
                        "*   *",
                        "*   *",
                        " *** ",
                        "    *",
                        "    *"
                },
                // 5
                {
                        " *** ",
                        "*    ",
                        " *** ",
                        "    *",
                        " *** "
                },
                // 6
                {
                        " *** ",
                        "*    ",
                        " *** ",
                        "*   *",
                        " *** "
                },
                // 7
                {
                        " *** ",
                        "    *",
                        "    *",
                        "    *",
                        "    *"
                },
                // 8
                {
                        " *** ",
                        "*   *",
                        " *** ",
                        "*   *",
                        " *** "
                },
                // 9
                {
                        " *** ",
                        "*   *",
                        " *** ",
                        "    *",
                        " *** "
                }
        };

        if (digit >= '0' && digit <= '9') {
            return patterns[digit - '0'];
        }
        return patterns[0];
    }

    public static void printDateIn7Segment(int day, int month, int year) {
        String dayStr = String.format("%02d", day);
        String monthStr = String.format("%02d", month);
        String yearStr = String.format("%04d", year);

        String allDigits = dayStr + "  " + monthStr + "  " + yearStr;

        String[] lines = new String[5];
        for (int i = 0; i < 5; i++) {
            lines[i] = "";
        }

        for (int i = 0; i < allDigits.length(); i++) {
            char ch = allDigits.charAt(i);

            if (ch == ' ') {
                for (int j = 0; j < 5; j++) {
                    lines[j] += "     ";
                }
            } else {
                String[] digitPattern = getDigitPattern(ch);
                for (int j = 0; j < 5; j++) {
                    lines[j] += digitPattern[j] + "  ";
                }
            }
        }

        for (String line : lines) {
            System.out.println(line);
        }
    }

}
