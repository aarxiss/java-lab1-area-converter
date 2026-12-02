# Лабораторна робота №1 — варіант 6

Консольний конвертер площі між cm², m², ар, га та акр. Перерахунок виконується через квадратний метр як базову одиницю. Введення перевіряється через Scanner.hasNextInt() і Scanner.hasNextDouble() без try-catch; консоль і вихідний код використовують UTF-8.

## Збірка й запуск

Потрібні JDK 17+ і Maven.

    mvn clean package
    java -jar target/converter.jar

Підтримуються всі напрямки конвертації. 0 у меню або при введенні площі завершує роботу.

## Файли

- src/main/java/com/example/Main.java — меню, перевірка введення та конвертація.
- pom.xml — Maven, UTF-8, Java 17 і Maven Shade Plugin.
- REPORT.md — звіт та контрольні питання.
- Звіт_ЛР1_варіант6.docx — оформлений звіт.

GitHub: https://github.com/aarxiss/java-lab1-area-converter
