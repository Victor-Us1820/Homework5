public class Main {
    public static void main(String[] args) {
       // Задача 1
        byte integerValue1 = -121;
       short integerValue2 = 28456;
       int integerValue3 = 1678453251;
       long integerValue4 = -874551738;
       float fractionalValue1 = 3.27f;
       double fractionalValue2 = -1.684F;
        System.out.println("Значение переменной integerValue1 с типом byte = " + integerValue1);
        System.out.println("Значение переменной integerValue2 с типом short = " + integerValue2);
        System.out.println("Значение переменной integerValue3 с типом int = " + integerValue3);
        System.out.println("Значение переменной integerValue4 с типом long = " + integerValue4);
        System.out.println("Значение переменной fractionalValue1 с типом float = " + fractionalValue1);
        System.out.println("Значение переменной fractionalValue2 с типом double = " + fractionalValue2);
        // Задача 2
        float a = 27.12f;
        long b = 987678965549L;
        float c = 2.786f;
        short d = 569;
        short e = -159;
        short f = 27897;
        byte g = 67;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(g);
        // Задача 3
        byte firstClass = 23;
        byte secondClass = 27;
        byte thirdGrade = 30;
        short totalSheets = 480;
        int totalStudents  = firstClass + secondClass + thirdGrade; // Находим общее количество учениковю
        int sheetsPerOne = totalSheets / totalStudents; // Вычисляем сколько листов бумаги рассчитано на каждого ученикаб
        System.out.println("На каждого ученика рассчитано " + sheetsPerOne + " листов бумаги.");
        // Задача 4
        byte productivityInMinutes2 = 16;
        byte productivityInMinutes1 = 16 / 2; // Вычисляем производительность в минуту.
        int productivityInMinutes20 = productivityInMinutes1 * 20; // Вычисляем производительность за 20 минут.
        byte minutesPerHour = 60; // Количество минут в одном часе.
        byte hoursPerDay = 24; // Количество часов в одних сутках.
        int minutesPerDay = minutesPerHour * hoursPerDay; // Вычисляем количество минут в сутках.
        int productivityPerDay = productivityInMinutes1 * minutesPerDay; // Вычисляем производительность за сутки.
        int hoursInThreeDays = hoursPerDay * 3; // Вычисляем количество часов в трех днях.
        int minutesInThreeDays = minutesPerHour * hoursInThreeDays; // Вычисляем количество минут в трех днях.
        int productivityInThreeDays = productivityInMinutes1 * minutesInThreeDays; // Вычисляем производительность за три дня.
        byte daysPerMonth = 30; // Количество дней в месяце.
        int hoursPerMonth = hoursPerDay * daysPerMonth; // Выичисляем количество часов в месяце.
        int minutesPerMonth = minutesPerHour * hoursPerMonth; // Вычисляем количество минут в месяце.
        int monthlyProductivity = productivityInMinutes1 * minutesPerMonth; // Вычисляем производительность за меесяц.
        System.out.println("За 20 минут машина произвела - " + productivityInMinutes20 + " штук бутылок");
        System.out.println("За сутки машина произвела - " + productivityPerDay + " штук бутылок");
        System.out.println("За 3 дня машина произвела - " + productivityInThreeDays + " штук бутылок");
        System.out.println("За 1 месяц машина произвела - " + monthlyProductivity + " штук бутылок");
        // Задача 5
        int whitePaintPerClass = 2; // Нужно белой краси на 1 класс.
        int brownPaintPerClass = 4; // Нужно коричневой краски на 1 класс.
        int totalPaint = 120; // Всего краски нужно на ремонт школы.
        int totalPaintPerClass = whitePaintPerClass + brownPaintPerClass; // Вычисляем количество краски необходимой на 1 класс.
        int numberOfClasses = totalPaint / totalPaintPerClass; // Вычисляем количество классов.
        int totalWhitePaint = numberOfClasses * whitePaintPerClass; // Вычисляем количество белой краски необходимой для всех классов.
        int totalBrownPaint = numberOfClasses * brownPaintPerClass; // Вычисляем количество коричневой краски необходимой для всех классов.
        System.out.println("В школе, где " + numberOfClasses + " классов, нужно " + totalWhitePaint + " банок белой краски и " + totalBrownPaint + " банок коричневой краски.");
        // Задача 6
        byte bananasCount = 5; // Количество бананов.
        byte bananaWeight = 80; // Вес одного банана в граммах.
        short milkVolume = 200; // Объем молока в мл.
        byte milkWeightPer100ml = 105; // Вес молока на 100 мл в граммах.
        byte iceCreamCount = 2; // Количество порций мороженого.
        byte iceCreamWeight = 100; // Вес одной порции мороженого в граммах.
        byte eggsCount = 4; // Количество яиц.
        byte eggWeight = 70; // Вес одного яйца в граммах.
        // Вычисляем общий вес в граммах.
        int totalWeight = (bananasCount * bananaWeight) + (milkVolume * milkWeightPer100ml / 100) + (iceCreamCount * iceCreamWeight) + (eggsCount * eggWeight);
        double totalWeightInKg = totalWeight / 1000.0; // Переводим общий вес в килограммы.
        System.out.println("Общий вес спортзавтрака = " + totalWeight + " граммов");
        System.out.println("Общий вес спортзавтрака = " + totalWeightInKg + " килограмм");
        // Задача 7
        byte needToResetKg = 7; // Нужно сбросить в килограммах.
        int needToResetGr = needToResetKg * 1000; // Нужно сбросить в граммах.
        short lossesPerDayFrom = 250; // Потеря от 250 грамм в день .
        short lossesPerDayUpTo = 500; // Потеря до 500 грамм в день.
        int daysMinimumGr = needToResetGr / lossesPerDayFrom; // Вычисляем сколько длней потребуется при потери 250 грамм в день.
        int daysMaximumGr = needToResetGr / lossesPerDayUpTo; // Вычисляем сколько длней потребуется при потери 500 грамм в день.
        int averageDays = (daysMinimumGr + daysMaximumGr) / 2; // Вычисляем среднее количество дней.
        System.out.println("Количество дней для похудения на 7 кг при потере 250 г в день: " + daysMinimumGr + " дней");
        System.out.println("Количество дней для похудения на 7 кг при потере 500 г в день: " + daysMaximumGr + " дней");
        System.out.println("Среднее количество дней для достижения результата похудения: " + averageDays + " день");
        // Задача 8
        //Зарплаты сотрудников до повышения.
        int SalaryMasha = 67760;
        int SalaryDenis = 83690;
        int SalaryKristina = 76230;
        int procent = 10; // Процент повышения к зарплате.
        // Расчитываем новую зарплату: до повышения + 10%.
        int newSalaryMasha = SalaryMasha + SalaryMasha * procent / 100;
        int newSalaryDenis = SalaryDenis + SalaryDenis * procent / 100;
        int newSalaryKristina = SalaryKristina + SalaryKristina * procent / 100;
        // Расчитываем годовой доход до и после повышения, а также разницу между ними.
        // Маша
        int annualBeforeMasha = SalaryMasha * 12; // До повышения.
        int annualAfterMasha = newSalaryMasha * 12; // После повышения.
        int incomeDifferenceMasha = annualAfterMasha - annualBeforeMasha; // Разница между доходами.
        // Денис
        int annualBeforeDenis = SalaryDenis * 12; // До повышения.
        int annualAfterDenis = newSalaryDenis * 12; // После повышения.
        int incomeDifferenceDenis = annualAfterDenis - annualBeforeDenis; // Разница между доходами.
        // Кристина
        int annualBeforeKristina = SalaryKristina * 12; // До повышения.
        int annualAfterKristina = newSalaryKristina * 12; // После повышения.
        int incomeDifferenceKristina = annualAfterKristina - annualBeforeKristina; // Разница между доходами.
        System.out.println("Маша теперь получает " + newSalaryMasha + " рублей. Годовой доход вырос на " + incomeDifferenceMasha + " рублей.");
        System.out.println("Денис теперь получает " + newSalaryDenis + " рублей. Годовой доход вырос на " + incomeDifferenceDenis + " рублей.");
        System.out.println("Кристина теперь получает " + newSalaryKristina + " рублей. Годовой доход вырос на " + incomeDifferenceKristina + " рублей.");
    }
}