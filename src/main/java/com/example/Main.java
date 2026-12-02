package com.example;

import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public final class Main {
    private static final String[] UNITS = {"cm²", "m²", "ар", "га", "акр"};
    private static final double[] SQUARE_METERS_PER_UNIT = {
            0.0001,
            1.0,
            100.0,
            10_000.0,
            4_046.8564224
    };

    private Main() {
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        input.useLocale(Locale.US);
        PrintWriter output = new PrintWriter(new OutputStreamWriter(System.out, StandardCharsets.UTF_8), true);
        run(input, output);
    }

    private static void run(Scanner input, PrintWriter output) {
        output.println("=== Конвертер площі (варіант 6) ===");
        while (true) {
            printUnits(output, "Оберіть початкову одиницю:");
            output.println("0) Вихід");
            int source = readChoice(input, output, "Вибір: ", 0, UNITS.length);
            if (source == 0) {
                output.println("Вихід. Дякуємо за використання!");
                return;
            }

            printUnits(output, "Оберіть одиницю результату:");
            int target = readChoice(input, output, "Вибір: ", 1, UNITS.length);
            double value = readArea(input, output);
            if (Double.isNaN(value)) {
                output.println("Вихід. Дякуємо за використання!");
                return;
            }

            double converted = value * SQUARE_METERS_PER_UNIT[source - 1]
                    / SQUARE_METERS_PER_UNIT[target - 1];
            output.printf(Locale.US, "%s %s = %s %s%n", format(value), UNITS[source - 1],
                    format(converted), UNITS[target - 1]);
        }
    }

    private static void printUnits(PrintWriter output, String title) {
        output.println(title);
        for (int i = 0; i < UNITS.length; i++) {
            output.printf("%d) %s%n", i + 1, UNITS[i]);
        }
    }

    private static int readChoice(Scanner input, PrintWriter output, String prompt, int min, int max) {
        while (true) {
            output.print(prompt);
            output.flush();
            if (!input.hasNext()) {
                return 0;
            }
            if (input.hasNextInt()) {
                int choice = input.nextInt();
                input.nextLine();
                if (choice >= min && choice <= max) {
                    return choice;
                }
            } else {
                input.nextLine();
            }
            output.printf("Помилка: введіть ціле число від %d до %d. Спробуйте ще раз.%n", min, max);
        }
    }

    private static double readArea(Scanner input, PrintWriter output) {
        while (true) {
            output.print("Введіть площу (0 — вихід): ");
            output.flush();
            if (!input.hasNext()) {
                return Double.NaN;
            }
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                input.nextLine();
                if (Double.isFinite(value) && value >= 0.0) {
                    if (value == 0.0) {
                        return Double.NaN;
                    }
                    return value;
                }
            } else {
                input.nextLine();
            }
            output.println("Помилка: введіть невід’ємне скінченне число. Спробуйте ще раз.");
        }
    }

    private static String format(double value) {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
    }
}
