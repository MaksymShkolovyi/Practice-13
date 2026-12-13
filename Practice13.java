package semester1.practice12;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class Practice12 {

    public static void main(String[] args) {
        task1();  task2();  task3();  task4();  task5();  task6();  task7();  task8();  task9();  task10();
        task11(); task12(); task13(); task14(); task15(); task16(); task17(); task18(); task19(); task20();
        task21(); task22(); task23(); task24(); task25(); task26(); task27(); task28(); task29(); task30();
    }

    static void task1() {
        System.out.println("Завдання 1");
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "+380501112233");
        phoneBook.put("Анна", "+380672223344");
        phoneBook.put("Максим", "+380933334455");
        phoneBook.put("Ірина", "+380634445566");
        System.out.println("Номер Анни: " + phoneBook.get("Анна"));
        System.out.println("Номер Тараса: " + phoneBook.get("Тарас"));
        System.out.println("Тараса немає в книзі: " + (phoneBook.get("Тарас") == null));
        String oldNumber = phoneBook.put("Олег", "+380509998877");
        System.out.println("Старий номер Олега: " + oldNumber);
        String removed = phoneBook.remove("Максим");
        System.out.println("Видалено контакт Максима з номером: " + removed);
        System.out.println("Розмір мапи: " + phoneBook.size());
        System.out.println("Вміст: " + phoneBook);
    }

    static void task2() {
        System.out.println("Завдання 2");
        HashMap<String, Double> currencyRates = new HashMap<>();
        currencyRates.put("USD", 41.2);
        currencyRates.put("EUR", 44.8);
        currencyRates.put("GBP", 52.1);
        System.out.printf(Locale.US, "100 USD = %.2f грн%n", convertToUah(currencyRates, "USD", 100));
        System.out.printf(Locale.US, "50 EUR = %.2f грн%n", convertToUah(currencyRates, "EUR", 50));
        System.out.printf(Locale.US, "200 PLN = %.2f грн%n", convertToUah(currencyRates, "PLN", 200));
        System.out.println("getOrDefault(\"PLN\", 0.0) = " + currencyRates.getOrDefault("PLN", 0.0));
        System.out.println("containsValue(44.8) = " + currencyRates.containsValue(44.8));
    }

    public static double convertToUah(HashMap<String, Double> rates, String currency, double amount) {
        if (!rates.containsKey(currency)) {
            System.out.println("Попередження: валюти " + currency + " немає в довіднику");
            return 0.0;
        }
        return amount * rates.get(currency);
    }

    static void task3() {
        System.out.println("Завдання 3");
        HashMap<String, String> settings = new HashMap<>();
        settings.put("theme", "dark");
        settings.put("lang", "uk");
        System.out.println("Початково: " + settings);
        String first = settings.putIfAbsent("theme", "light");
        System.out.println("putIfAbsent(theme, light) -> " + first + ", мапа: " + settings);
        String second = settings.putIfAbsent("fontSize", "14");
        System.out.println("putIfAbsent(fontSize, 14) -> " + second + ", мапа: " + settings);
        String third = settings.replace("lang", "en");
        System.out.println("replace(lang, en) -> " + third + ", мапа: " + settings);
        String fourth = settings.replace("missingKey", "123");
        System.out.println("replace(missingKey, 123) -> " + fourth + ", мапа: " + settings);
        System.out.println("Ключ missingKey доданий: " + settings.containsKey("missingKey"));
    }

    static void task4() {
        System.out.println("Завдання 4");
        HashMap<String, String> dict = new HashMap<>();
        dict.put("apple", "яблуко");
        dict.put("book", "книга");
        dict.put("house", "будинок");
        dict.put("water", "вода");
        dict.put("cat", "кіт");
        dict.put("sun", "сонце");
        String[] words = {"Apple", " BOOK ", "unknown", null};
        for (int i = 0; i < words.length; i++) {
            System.out.println("[" + words[i] + "] -> " + translate(dict, words[i]));
        }
    }

    public static String translate(HashMap<String, String> dict, String word) {
        if (word == null) {
            return "Невідомо";
        }
        String normalized = word.trim().toLowerCase();
        return dict.getOrDefault(normalized, "Переклад не знайдено");
    }

    static void task5() {
        System.out.println("Завдання 5");
        HashMap<String, String> credentials = new HashMap<>();
        credentials.put("alex", "1234");
        credentials.put("maria", "qwerty");
        credentials.put("bohdan", "pass2024");
        credentials.put("olena", "secret");
        System.out.println("alex / 1234: " + login(credentials, "alex", "1234"));
        System.out.println("maria / 0000: " + login(credentials, "maria", "0000"));
        System.out.println("ghost / 1111: " + login(credentials, "ghost", "1111"));
    }

    public static String login(HashMap<String, String> db, String user, String pass) {
        if (!db.containsKey(user)) {
            return "Користувача не знайдено";
        }
        if (db.get(user).equals(pass)) {
            return "Вхід успішний";
        }
        return "Невірний пароль";
    }

    static void task6() {
        System.out.println("Завдання 6");
        HashMap<String, Integer> bonuses = new HashMap<>();
        addPoints(bonuses, "Оксана", 50);
        System.out.println("Нове нарахування Оксані: " + bonuses);
        addPoints(bonuses, "Оксана", 30);
        System.out.println("Повторне нарахування Оксані: " + bonuses);
        addPoints(bonuses, "Богдан", 20);
        addPoints(bonuses, "Богдан", -10);
        addPoints(bonuses, "Богдан", 0);
        System.out.println("Богдан (некоректні нарахування ігноруються): " + bonuses);
        System.out.println("Оксана списує 100: " + spendPoints(bonuses, "Оксана", 100));
        System.out.println("Оксана списує 60: " + spendPoints(bonuses, "Оксана", 60));
        System.out.println("Невідомий клієнт списує 5: " + spendPoints(bonuses, "Тарас", 5));
        System.out.println("Підсумок: " + bonuses);
    }

    public static void addPoints(HashMap<String, Integer> map, String client, int points) {
        if (points > 0) {
            map.put(client, map.getOrDefault(client, 0) + points);
        }
    }

    public static boolean spendPoints(HashMap<String, Integer> map, String client, int cost) {
        if (cost <= 0) {
            return false;
        }
        int balance = map.getOrDefault(client, 0);
        if (balance < cost) {
            return false;
        }
        map.put(client, balance - cost);
        return true;
    }

    static void task7() {
        System.out.println("Завдання 7");
        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Java", 95);
        grades.put("Math", 88);
        grades.put("SQL", 92);
        grades.put("Git", 100);
        grades.put("English", 76);
        System.out.println("Предмети (keySet):");
        Iterator<String> keyIt = grades.keySet().iterator();
        while (keyIt.hasNext()) {
            System.out.println("- " + keyIt.next());
        }
        int sum = 0;
        Iterator<Integer> valueIt = grades.values().iterator();
        while (valueIt.hasNext()) {
            sum += valueIt.next();
        }
        System.out.println("Сума оцінок (values): " + sum);
        System.out.printf(Locale.US, "Середній бал: %.2f%n", (double) sum / grades.size());
        System.out.println("Таблиця (entrySet):");
        Iterator<Map.Entry<String, Integer>> entryIt = grades.entrySet().iterator();
        while (entryIt.hasNext()) {
            Map.Entry<String, Integer> entry = entryIt.next();
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    static void task8() {
        System.out.println("Завдання 8");
        HashMap<String, Double> menu = new HashMap<>();
        menu.put("Борщ", 120.0);
        menu.put("Піца", 220.0);
        menu.put("Салат", 95.5);
        menu.put("Стейк", 450.0);
        menu.put("Локшина", 110.0);
        menu.put("Чизкейк", 130.0);
        String maxName = "";
        String minName = "";
        double maxPrice = -1;
        double minPrice = Double.MAX_VALUE;
        double sum = 0;
        Iterator<Map.Entry<String, Double>> it = menu.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Double> entry = it.next();
            double price = entry.getValue();
            if (price > maxPrice) {
                maxPrice = price;
                maxName = entry.getKey();
            }
            if (price < minPrice) {
                minPrice = price;
                minName = entry.getKey();
            }
            sum += price;
        }
        System.out.println("Найдорожча страва: " + maxName + " - " + maxPrice + " грн");
        System.out.println("Найдешевша страва: " + minName + " - " + minPrice + " грн");
        System.out.printf(Locale.US, "Середня ціна по меню: %.2f грн%n", sum / menu.size());
    }

    static void task9() {
        System.out.println("Завдання 9");
        HashMap<String, Double> prices = new HashMap<>();
        prices.put("Ноутбук", 30000.0);
        prices.put("Миша", 500.0);
        prices.put("Клавіатура", 1200.0);
        prices.put("Монітор", 8000.0);
        prices.put("Навушники", 2500.0);
        System.out.println("Початкові ціни:");
        printPrices(prices);
        applyPercentChange(prices, 10);
        System.out.println("Після підвищення на 10%:");
        printPrices(prices);
        applyPercentChange(prices, -5);
        System.out.println("Після зниження на 5%:");
        printPrices(prices);
    }

    public static void applyPercentChange(HashMap<String, Double> prices, double percent) {
        Iterator<Map.Entry<String, Double>> it = prices.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Double> entry = it.next();
            double oldPrice = entry.getValue();
            entry.setValue(oldPrice * (1 + percent / 100.0));
        }
    }

    static void printPrices(HashMap<String, Double> prices) {
        Iterator<Map.Entry<String, Double>> it = prices.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Double> entry = it.next();
            System.out.printf(Locale.US, "%s: %.2f грн%n", entry.getKey(), entry.getValue());
        }
    }

    static void task10() {
        System.out.println("Завдання 10");
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Яблука", 15);
        stock.put("Груші", 0);
        stock.put("Банани", 8);
        stock.put("Ківі", 0);
        stock.put("Манго", 4);
        stock.put("Ананаси", 12);
        System.out.println("Склад: " + stock);
        HashMap<String, Integer> stockCopy = new HashMap<>(stock);
        try {
            for (String k : stockCopy.keySet()) {
                if (stockCopy.get(k) <= 0) {
                    stockCopy.remove(k);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Спіймано ConcurrentModificationException: мапу змінили напряму під час for-each");
        }
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                System.out.println("Видалено позицію: " + entry.getKey());
                it.remove();
            }
        }
        System.out.println("Склад після очищення: " + stock);
    }

    static void task11() {
        System.out.println("Завдання 11");
        HashMap<String, Integer> results = new HashMap<>();
        results.put("Іваненко", 78);
        results.put("Петренко", 55);
        results.put("Сидоренко", 91);
        results.put("Коваленко", 60);
        results.put("Бондаренко", 42);
        results.put("Мельник", 85);
        results.put("Шевченко", 59);
        HashMap<String, Integer> passed = filterPassed(results, 60);
        System.out.println("Розмір вихідної мапи: " + results.size());
        System.out.println("Склали іспит (" + passed.size() + "): " + passed);
    }

    public static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore) {
        HashMap<String, Integer> result = new HashMap<>();
        Iterator<Map.Entry<String, Integer>> it = all.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() >= minScore) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }

    static void task12() {
        System.out.println("Завдання 12");
        HashMap<String, String> countryByCity = new HashMap<>();
        countryByCity.put("Київ", "Україна");
        countryByCity.put("Львів", "Україна");
        countryByCity.put("Варшава", "Польща");
        countryByCity.put("Краків", "Польща");
        countryByCity.put("Берлін", "Німеччина");
        System.out.println("Міста України: " + findCitiesByCountry(countryByCity, "Україна"));
        System.out.println("Міста Польщі: " + findCitiesByCountry(countryByCity, "Польща"));
        System.out.println("Міста Франції: " + findCitiesByCountry(countryByCity, "Франція"));
    }

    public static ArrayList<String> findCitiesByCountry(HashMap<String, String> map, String targetCountry) {
        ArrayList<String> cities = new ArrayList<>();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> entry = it.next();
            if (entry.getValue().equals(targetCountry)) {
                cities.add(entry.getKey());
            }
        }
        return cities;
    }

    static void task13() {
        System.out.println("Завдання 13");
        String text = "Java це мова і Java це інструмент і Java це круто";
        String[] words = text.toLowerCase().split(" ");
        HashMap<String, Integer> frequency = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            frequency.put(words[i], frequency.getOrDefault(words[i], 0) + 1);
        }
        String topWord = "";
        int topCount = 0;
        System.out.println("Таблиця частот:");
        Iterator<Map.Entry<String, Integer>> it = frequency.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            System.out.println(entry.getKey() + ": " + entry.getValue());
            if (entry.getValue() > topCount || (entry.getValue() == topCount && entry.getKey().compareTo(topWord) < 0)) {
                topCount = entry.getValue();
                topWord = entry.getKey();
            }
        }
        System.out.println("Найчастіше слово: " + topWord + " (" + topCount + " разів)");
    }

    static void task14() {
        System.out.println("Завдання 14");
        System.out.println("Літери \"Java\": " + countChars("Java"));
        String[][] pairs = {{"listen", "silent"}, {"Java", "avaj"}, {"hello", "world"}};
        for (int i = 0; i < pairs.length; i++) {
            System.out.println(pairs[i][0] + " і " + pairs[i][1] + " анаграми: " + areAnagrams(pairs[i][0], pairs[i][1]));
        }
    }

    public static HashMap<Character, Integer> countChars(String text) {
        HashMap<Character, Integer> counts = new HashMap<>();
        String lower = text.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if (c != ' ') {
                counts.put(c, counts.getOrDefault(c, 0) + 1);
            }
        }
        return counts;
    }

    public static boolean areAnagrams(String a, String b) {
        return countChars(a).equals(countChars(b));
    }

    static void task15() {
        System.out.println("Завдання 15");
        ArrayList<String> ballots = new ArrayList<>();
        String[] votes = {"Марія", "Іван", "Олена", "Марія", "Олена", "Марія", "Іван", "Марія", "Олена", "Іван", "Марія", "Олена"};
        for (int i = 0; i < votes.length; i++) {
            ballots.add(votes[i]);
        }
        HashMap<String, Integer> tally = new HashMap<>();
        for (int i = 0; i < ballots.size(); i++) {
            String candidate = ballots.get(i);
            tally.put(candidate, tally.getOrDefault(candidate, 0) + 1);
        }
        String winner = "";
        int winnerVotes = 0;
        Iterator<Map.Entry<String, Integer>> it = tally.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            double percent = entry.getValue() * 100.0 / ballots.size();
            System.out.printf(Locale.US, "%s: %d голосів (%.1f%%)%n", entry.getKey(), entry.getValue(), percent);
            if (entry.getValue() > winnerVotes) {
                winnerVotes = entry.getValue();
                winner = entry.getKey();
            }
        }
        System.out.println("Старостою обрано: " + winner);
    }

    static void task16() {
        System.out.println("Завдання 16");
        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};
        HashMap<String, Double> totalByCategory = new HashMap<>();
        for (int i = 0; i < categories.length; i++) {
            totalByCategory.put(categories[i], totalByCategory.getOrDefault(categories[i], 0.0) + amounts[i]);
        }
        String topCategory = "";
        double topSum = -1;
        Iterator<Map.Entry<String, Double>> it = totalByCategory.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Double> entry = it.next();
            System.out.printf(Locale.US, "%s: %.2f грн%n", entry.getKey(), entry.getValue());
            if (entry.getValue() > topSum) {
                topSum = entry.getValue();
                topCategory = entry.getKey();
            }
        }
        System.out.printf(Locale.US, "Найбільші витрати: %s (%.2f грн)%n", topCategory, topSum);
    }

    static void task17() {
        System.out.println("Завдання 17");
        HashMap<String, Integer> warehouseA = new HashMap<>();
        warehouseA.put("Яблука", 50);
        warehouseA.put("Груші", 30);
        warehouseA.put("Банани", 20);
        HashMap<String, Integer> warehouseB = new HashMap<>();
        warehouseB.put("Груші", 15);
        warehouseB.put("Банани", 40);
        warehouseB.put("Ківі", 25);
        HashMap<String, Integer> merged = mergeStocks(warehouseA, warehouseB);
        System.out.println("Склад A: " + warehouseA);
        System.out.println("Склад B: " + warehouseB);
        System.out.println("Об'єднаний склад: " + merged);
    }

    public static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b) {
        HashMap<String, Integer> result = new HashMap<>(a);
        Iterator<Map.Entry<String, Integer>> it = b.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            result.put(entry.getKey(), result.getOrDefault(entry.getKey(), 0) + entry.getValue());
        }
        return result;
    }

    static void task18() {
        System.out.println("Завдання 18");
        HashMap<String, Integer> warehouse = new HashMap<>();
        warehouse.put("Ноутбук", 5);
        warehouse.put("Миша", 10);
        warehouse.put("Клавіатура", 3);
        HashMap<String, Integer> firstOrder = new HashMap<>();
        firstOrder.put("Ноутбук", 2);
        firstOrder.put("Миша", 4);
        HashMap<String, Integer> secondOrder = new HashMap<>();
        secondOrder.put("Клавіатура", 5);
        secondOrder.put("Ноутбук", 1);
        secondOrder.put("Монітор", 1);
        System.out.println("Склад: " + warehouse);
        System.out.println("Замовлення 1 " + firstOrder + ": " + canFulfillOrder(warehouse, firstOrder));
        System.out.println("Склад після замовлення 1: " + warehouse);
        System.out.println("Замовлення 2 " + secondOrder + ": " + canFulfillOrder(warehouse, secondOrder));
        System.out.println("Склад після замовлення 2: " + warehouse);
    }

    public static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        ArrayList<String> missing = new ArrayList<>();
        Iterator<Map.Entry<String, Integer>> it = order.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            int needed = entry.getValue();
            int available = warehouse.getOrDefault(entry.getKey(), 0);
            if (available < needed) {
                missing.add(entry.getKey() + " (потрібно " + needed + ", є " + available + ")");
            }
        }
        if (!missing.isEmpty()) {
            System.out.println("Не вистачає: " + missing);
            return false;
        }
        it = order.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            warehouse.put(entry.getKey(), warehouse.get(entry.getKey()) - entry.getValue());
        }
        return true;
    }

    static void task19() {
        System.out.println("Завдання 19");
        HashMap<String, Student> registry = new HashMap<>();
        Student[] students = {
                new Student("ST-101", "Олена Шевченко", 88.5),
                new Student("ST-102", "Іван Мельник", 55.0),
                new Student("ST-103", "Марія Коваль", 41.2),
                new Student("ST-104", "Тарас Бондар", 59.9)
        };
        for (int i = 0; i < students.length; i++) {
            registry.put(students[i].getId(), students[i]);
        }
        Student found = registry.get("ST-102");
        System.out.println("Знайдено за ST-102: " + found);
        found.setGpa(63.0);
        System.out.println("Після оновлення gpa: " + registry.get("ST-102"));
        Iterator<Map.Entry<String, Student>> it = registry.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Student> entry = it.next();
            if (entry.getValue().getGpa() < 60.0) {
                System.out.println("Відраховано: " + entry.getValue());
                it.remove();
            }
        }
        System.out.println("Залишилось студентів: " + registry.size());
        it = registry.entrySet().iterator();
        while (it.hasNext()) {
            System.out.println(it.next().getValue());
        }
    }

    static void task20() {
        System.out.println("Завдання 20");
        HashMap<Point2D, String> mapCells = new HashMap<>();
        mapCells.put(new Point2D(0, 0), "Ліс");
        mapCells.put(new Point2D(1, 5), "Річка");
        mapCells.put(new Point2D(2, 3), "Місто");
        mapCells.put(new Point2D(4, 4), "Ліс");
        System.out.println("Клітинка (2; 3): " + mapCells.get(new Point2D(2, 3)));
        System.out.println("Клітинка (1; 5): " + mapCells.get(new Point2D(1, 5)));
        System.out.println("Клітинка (9; 9): " + mapCells.get(new Point2D(9, 9)));
        System.out.println("Містить ключ (4; 4): " + mapCells.containsKey(new Point2D(4, 4)));
        System.out.println("Розмір карти: " + mapCells.size());
    }

    static void task21() {
        System.out.println("Завдання 21");
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("host", "localhost");
        cfg.setParam("port", "8080");
        cfg.setParam("mode", "debug");
        cfg.setParam(null, "ignored");
        cfg.setParam("   ", "ignored");
        System.out.println("Параметрів у конфігурації: " + cfg.size());
        System.out.println("host = " + cfg.getParam("host", "unknown"));
        System.out.println("timeout = " + cfg.getParam("timeout", "30"));
        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();
        System.out.println("Розмір копії після clear(): " + copy.size());
        System.out.println("Параметрів у конфігурації після clear() копії: " + cfg.size());
        System.out.println("port = " + cfg.getParam("port", "unknown"));
    }

    static void task22() {
        System.out.println("Завдання 22");
        StoreCatalog catalog = new StoreCatalog();
        System.out.println("SKU-101: " + catalog.addProduct(new Product("SKU-101", "Ноутбук", 32000.0)));
        System.out.println("SKU-102: " + catalog.addProduct(new Product("SKU-102", "Миша", 450.0)));
        System.out.println("SKU-103: " + catalog.addProduct(new Product("SKU-103", "Монітор", 9500.0)));
        System.out.println("SKU-104: " + catalog.addProduct(new Product("SKU-104", "Кабель", 120.0)));
        System.out.println("SKU-102 (дублікат): " + catalog.addProduct(new Product("SKU-102", "Інша миша", 999.0)));
        System.out.println("Товарів у каталозі: " + catalog.size());
        System.out.println("Пошук SKU-103: " + catalog.findBySku("SKU-103"));
        System.out.println("Пошук SKU-999: " + catalog.findBySku("SKU-999"));
        System.out.printf(Locale.US, "Середня ціна: %.2f грн%n", catalog.getAveragePrice());
        int removed = catalog.removeExpensive(10000.0);
        System.out.println("Видалено товарів дорожчих за 10000: " + removed);
        System.out.println("Товарів у каталозі: " + catalog.size());
        System.out.printf(Locale.US, "Середня ціна після видалення: %.2f грн%n", catalog.getAveragePrice());
    }

    static void task23() {
        System.out.println("Завдання 23");
        HashMap<String, Shape> canvas = new HashMap<>();
        canvas.put("C-1", new Circle("C-1", 2.0));
        canvas.put("C-2", new Circle("C-2", 3.0));
        canvas.put("R-1", new Rectangle("R-1", 2.0, 3.0));
        canvas.put("R-2", new Rectangle("R-2", 5.0, 4.0));
        Shape found = canvas.get("C-1");
        System.out.println("Знайдено за ключем C-1: " + found);
        double totalArea = 0;
        Iterator<Shape> valueIt = canvas.values().iterator();
        while (valueIt.hasNext()) {
            totalArea += valueIt.next().getArea();
        }
        System.out.printf(Locale.US, "Сумарна площа всіх фігур: %.2f%n", totalArea);
        Iterator<Map.Entry<String, Shape>> it = canvas.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Shape> entry = it.next();
            if (entry.getValue().getArea() < 15.0) {
                System.out.println("Видалено (площа < 15): " + entry.getValue());
                it.remove();
            }
        }
        System.out.println("Фігур на полотні: " + canvas.size());
        it = canvas.entrySet().iterator();
        while (it.hasNext()) {
            System.out.println(it.next().getValue());
        }
    }

    static void task24() {
        System.out.println("Завдання 24");
        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand());
        commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());
        String[] input = {"/help", "/status", "/unknown", "/version"};
        for (int i = 0; i < input.length; i++) {
            System.out.println("> " + input[i]);
            Command cmd = commands.get(input[i]);
            if (cmd != null) {
                cmd.execute();
            } else {
                System.out.println("Невідома команда: " + input[i]);
            }
        }
    }

    static void task25() {
        System.out.println("Завдання 25");
        HashMap<String, ArrayList<String>> groups = new HashMap<>();
        addStudentToGroup(groups, "КН-11", "Олена");
        addStudentToGroup(groups, "КН-12", "Іван");
        addStudentToGroup(groups, "КН-11", "Марія");
        addStudentToGroup(groups, "ІПЗ-11", "Тарас");
        addStudentToGroup(groups, "КН-12", "Софія");
        addStudentToGroup(groups, "ІПЗ-11", "Богдан");
        Iterator<Map.Entry<String, ArrayList<String>>> it = groups.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, ArrayList<String>> entry = it.next();
            System.out.println(entry.getKey() + " (" + entry.getValue().size() + "): " + entry.getValue());
        }
    }

    public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups, String groupName, String studentName) {
        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }
        groups.get(groupName).add(studentName);
    }

    static void task26() {
        System.out.println("Завдання 26");
        HashMap<String, HashSet<String>> eventVisitors = new HashMap<>();
        String[] meetup = {"Олена", "Іван", "Марія", "Олена", "Петро", "Іван"};
        String[] hackathon = {"Іван", "Тарас", "Марія", "Софія", "Тарас"};
        for (int i = 0; i < meetup.length; i++) {
            boolean isNew = registerVisitor(eventVisitors, "Java Meetup", meetup[i]);
            System.out.println("Java Meetup, " + meetup[i] + ": " + (isNew ? "зареєстровано" : "вже був у списку"));
        }
        for (int i = 0; i < hackathon.length; i++) {
            boolean isNew = registerVisitor(eventVisitors, "Hackathon", hackathon[i]);
            System.out.println("Hackathon, " + hackathon[i] + ": " + (isNew ? "зареєстровано" : "вже був у списку"));
        }
        System.out.println("Java Meetup: " + eventVisitors.get("Java Meetup").size() + " унікальних " + eventVisitors.get("Java Meetup"));
        System.out.println("Hackathon: " + eventVisitors.get("Hackathon").size() + " унікальних " + eventVisitors.get("Hackathon"));
        HashSet<String> common = new HashSet<>(eventVisitors.get("Java Meetup"));
        common.retainAll(eventVisitors.get("Hackathon"));
        System.out.println("Відвідали обидві події: " + common);
    }

    public static boolean registerVisitor(HashMap<String, HashSet<String>> map, String event, String visitor) {
        if (!map.containsKey(event)) {
            map.put(event, new HashSet<>());
        }
        return map.get(event).add(visitor);
    }

    static void task27() {
        System.out.println("Завдання 27");
        HashMap<String, Vector2D> vectors = new HashMap<>();
        vectors.put("v1", new Vector2D(3, 4));
        vectors.put("v2", new Vector2D(1, 1));
        vectors.put("v3", new Vector2D(-6, 8));
        vectors.put("v4", new Vector2D(0, -2));
        vectors.put("v5", new Vector2D(5, 12));
        String longestName = "";
        double longestLength = -1;
        HashMap<String, Double> lengths = new HashMap<>();
        Iterator<Map.Entry<String, Vector2D>> it = vectors.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Vector2D> entry = it.next();
            double length = entry.getValue().length();
            lengths.put(entry.getKey(), length);
            if (length > longestLength) {
                longestLength = length;
                longestName = entry.getKey();
            }
        }
        System.out.println("Найдовший вектор: " + longestName + " " + vectors.get(longestName));
        System.out.println("Довжини векторів:");
        Iterator<Map.Entry<String, Double>> lengthIt = lengths.entrySet().iterator();
        while (lengthIt.hasNext()) {
            Map.Entry<String, Double> entry = lengthIt.next();
            System.out.printf(Locale.US, "%s: %.3f%n", entry.getKey(), entry.getValue());
        }
    }

    static void task28() {
        System.out.println("Завдання 28");
        ArrayList<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("Олена", 1000.0));
        transactions.add(new Transaction("Іван", 500.0));
        transactions.add(new Transaction("Олена", -200.0));
        transactions.add(new Transaction("Марія", 1500.0));
        transactions.add(new Transaction("Іван", -300.0));
        transactions.add(new Transaction("Олена", 250.0));
        transactions.add(new Transaction("Марія", -700.0));
        transactions.add(new Transaction("Іван", 100.0));
        HashMap<String, Double> finalBalances = new HashMap<>();
        HashMap<String, Integer> txCounts = new HashMap<>();
        for (int i = 0; i < transactions.size(); i++) {
            Transaction tx = transactions.get(i);
            finalBalances.put(tx.getClient(), finalBalances.getOrDefault(tx.getClient(), 0.0) + tx.getAmount());
            txCounts.put(tx.getClient(), txCounts.getOrDefault(tx.getClient(), 0) + 1);
        }
        String richest = "";
        double maxBalance = -Double.MAX_VALUE;
        Iterator<Map.Entry<String, Double>> it = finalBalances.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Double> entry = it.next();
            System.out.printf(Locale.US, "%s: баланс %.2f грн, операцій: %d%n",
                    entry.getKey(), entry.getValue(), txCounts.get(entry.getKey()));
            if (entry.getValue() > maxBalance) {
                maxBalance = entry.getValue();
                richest = entry.getKey();
            }
        }
        System.out.printf(Locale.US, "Найбільший баланс у клієнта %s: %.2f грн%n", richest, maxBalance);
    }

    static void task29() {
        System.out.println("Завдання 29");
        HashMap<String, Integer> inventory = new HashMap<>();
        inventory.put("Wood", 5);
        inventory.put("Iron", 3);
        inventory.put("Coal", 2);
        HashMap<String, Integer> swordRecipe = new HashMap<>();
        swordRecipe.put("Iron", 2);
        swordRecipe.put("Wood", 1);
        HashMap<String, Integer> torchRecipe = new HashMap<>();
        torchRecipe.put("Coal", 2);
        torchRecipe.put("Wood", 1);
        System.out.println("Інвентар: " + inventory);
        System.out.println("Крафт меча №1: " + craftItem(inventory, swordRecipe));
        System.out.println("Інвентар: " + inventory);
        System.out.println("Крафт меча №2: " + craftItem(inventory, swordRecipe));
        System.out.println("Інвентар: " + inventory);
        System.out.println("Крафт факела: " + craftItem(inventory, torchRecipe));
        System.out.println("Інвентар (Coal закінчився і видалений): " + inventory);
    }

    public static boolean craftItem(HashMap<String, Integer> inv, HashMap<String, Integer> recipe) {
        Iterator<Map.Entry<String, Integer>> recipeIt = recipe.entrySet().iterator();
        while (recipeIt.hasNext()) {
            Map.Entry<String, Integer> need = recipeIt.next();
            if (inv.getOrDefault(need.getKey(), 0) < need.getValue()) {
                return false;
            }
        }
        recipeIt = recipe.entrySet().iterator();
        while (recipeIt.hasNext()) {
            Map.Entry<String, Integer> need = recipeIt.next();
            inv.put(need.getKey(), inv.get(need.getKey()) - need.getValue());
        }
        Iterator<Map.Entry<String, Integer>> invIt = inv.entrySet().iterator();
        while (invIt.hasNext()) {
            if (invIt.next().getValue() == 0) {
                invIt.remove();
            }
        }
        return true;
    }

    static void task30() {
        System.out.println("Завдання 30");
        runFinalSummary();
        System.out.println("Усі класи практичної №12 компілюються та виводять результат.");
        System.out.println("Далі виконайте у терміналі в корені проєкту:");
        System.out.println("mvn clean test-compile");
        System.out.println("git status");
        System.out.println("git add src/main/java/semester1/practice12/");
        System.out.println("git commit -m \"feat(practice12): complete 30 HashMap and OOP tasks\"");
        System.out.println("git push origin main");
    }

    static void runFinalSummary() {
        System.out.println("==============================================");
        System.out.println("   Підсумок: HashMap + Iterator + ООП");
        System.out.println("==============================================");
        System.out.println("[1] Індексація об'єктів та лічильник");
        HashMap<String, Product> products = new HashMap<>();
        products.put("SKU-1", new Product("SKU-1", "Кава", 65.0));
        products.put("SKU-2", new Product("SKU-2", "Чай", 45.0));
        products.put("SKU-3", new Product("SKU-3", "Круасан", 80.0));
        System.out.println("Товар за ключем SKU-3: " + products.get("SKU-3"));
        String[] purchases = {"SKU-1", "SKU-3", "SKU-1", "SKU-2", "SKU-1", "SKU-3"};
        HashMap<String, Integer> sales = new HashMap<>();
        for (int i = 0; i < purchases.length; i++) {
            sales.put(purchases[i], sales.getOrDefault(purchases[i], 0) + 1);
        }
        System.out.println("Кількість продажів: " + sales);
        System.out.println("[2] Обхід через entrySet() і безпечне видалення");
        Iterator<Map.Entry<String, Product>> it = products.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Product> entry = it.next();
            if (entry.getValue().getPrice() < 50.0) {
                System.out.println("Видалено дешевий товар: " + entry.getValue());
                it.remove();
            }
        }
        Iterator<Map.Entry<String, Integer>> salesIt = sales.entrySet().iterator();
        while (salesIt.hasNext()) {
            Map.Entry<String, Integer> entry = salesIt.next();
            if (!products.containsKey(entry.getKey())) {
                salesIt.remove();
            }
        }
        System.out.println("Товари: " + products.keySet());
        System.out.println("Продажі залишились тільки для наявних товарів: " + sales);
        System.out.println("[3] Інкапсуляція із захисною копією");
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("currency", "UAH");
        cfg.setParam("vat", "20");
        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();
        System.out.println("Після copy.clear() у конфігурації параметрів: " + cfg.size());
        System.out.println("[4] Поліморфізм у HashMap");
        HashMap<String, Shape> shapes = new HashMap<>();
        shapes.put("C-1", new Circle("C-1", 1.0));
        shapes.put("R-1", new Rectangle("R-1", 2.0, 5.0));
        double totalArea = 0;
        Iterator<Shape> shapeIt = shapes.values().iterator();
        while (shapeIt.hasNext()) {
            totalArea += shapeIt.next().getArea();
        }
        System.out.printf(Locale.US, "Сумарна площа фігур: %.2f%n", totalArea);
        System.out.println("==============================================");
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(String id, double radius) {
        super(id);
        this.radius = radius > 0 ? radius : 1.0;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

interface Command {
    void execute();
}

class ConfigManager {
    private HashMap<String, String> params = new HashMap<>();

    public void setParam(String key, String value) {
        if (key == null || key.isBlank()) {
            return;
        }
        this.params.put(key, value);
    }

    public String getParam(String key, String defaultValue) {
        return this.params.getOrDefault(key, defaultValue);
    }

    public HashMap<String, String> getAllParamsCopy() {
        return new HashMap<>(this.params);
    }

    public int size() {
        return this.params.size();
    }
}

class HelpCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Доступні команди: /help, /status, /version");
    }
}

class Point2D {
    private final int x;
    private final int y;

    public Point2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Point2D other)) {
            return false;
        }
        return this.x == other.x && this.y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}

class Product {
    private String sku;
    private String name;
    private double price;

    public Product(String sku, String name, double price) {
        this.sku = sku;
        this.name = name;
        this.price = Math.max(0.0, price);
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Product{%s, %s, %.2f грн}", sku, name, price);
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String id, double width, double height) {
        super(id);
        this.width = width > 0 ? width : 1.0;
        this.height = height > 0 ? height : 1.0;
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

abstract class Shape {
    private String id;

    public Shape(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public abstract double getArea();

    @Override
    public String toString() {
        return String.format(Locale.US, "%s{%s, площа=%.2f}", getClass().getSimpleName(), id, getArea());
    }
}

class StatusCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Система працює нормально");
    }
}

class StoreCatalog {
    private HashMap<String, Product> productsBySku = new HashMap<>();

    public boolean addProduct(Product p) {
        if (p == null || this.productsBySku.containsKey(p.getSku())) {
            return false;
        }
        this.productsBySku.put(p.getSku(), p);
        return true;
    }

    public Product findBySku(String sku) {
        return this.productsBySku.get(sku);
    }

    public int removeExpensive(double maxPrice) {
        int removedCount = 0;
        Iterator<Map.Entry<String, Product>> it = this.productsBySku.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Product> entry = it.next();
            if (entry.getValue().getPrice() > maxPrice) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }

    public double getAveragePrice() {
        if (this.productsBySku.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        Iterator<Product> it = this.productsBySku.values().iterator();
        while (it.hasNext()) {
            sum += it.next().getPrice();
        }
        return sum / this.productsBySku.size();
    }

    public int size() {
        return this.productsBySku.size();
    }
}

class Student {
    private String id;
    private String fullName;
    private double gpa;

    public Student(String id, String fullName, double gpa) {
        this.id = id;
        this.fullName = fullName;
        this.gpa = Math.max(0.0, Math.min(100.0, gpa));
    }

    public String getId() {
        return id;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = Math.max(0.0, Math.min(100.0, gpa));
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Student{%s, %s, gpa=%.1f}", id, fullName, gpa);
    }
}

class Transaction {
    private String client;
    private double amount;

    public Transaction(String client, double amount) {
        this.client = client;
        this.amount = amount;
    }

    public String getClient() {
        return client;
    }

    public double getAmount() {
        return amount;
    }
}

class Vector2D {
    private double x;
    private double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}

class VersionCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Версія 1.0.0");
    }
}
