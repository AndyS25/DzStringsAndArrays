package ru.netology.javaqa.stats;

public class StatsService {

    //сумма всех продаж
    public long sumSales(long[] sales) {
        long sum = 0; // сумма всех продаж

        for (long i : sales) { //проходим по значениям массива
            sum = sum + i; //прибавляем к сумме значение ячейки i
        }

        return sum;
    }

    //средняя сумма продаж в месяц
    public long averageMonthSales(long[] sales) {
        long average = sumSales(sales) / 12; // считаем среднюю суммы продаж в месяц

        return average;
    }

    //количество месяцев, в которых продажи были ниже среднего
    public int numberMonthsSalesBelowAverage(long[] sales) {
        int count = 0; // счётчик месяцев с продажами ниже среднего

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < averageMonthSales(sales)) { // если в рассматриваемом i-м месяце продажи ниже среднего
                count++; // увеличиваем счётчик
            }
        }

        return count; // возвращаем значение счётчика
    }

    //количество месяцев, в которых продажи были выше среднего
    public int numberMonthsSalesAboveAverage(long[] sales) {
        int count = 0; // счётчик месяцев с продажами ниже среднего

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > averageMonthSales(sales)) { // если в рассматриваемом i-м месяце продажи выше среднего
                count++; // увеличиваем счётчик
            }
        }

        return count; // возвращаем значение счётчика
    }

    //номер месяца, в котором был минимум продаж, то есть осуществлены продажи на минимальную сумму
    public int minSales(long[] sales) {
        int minMonth = 0; // номер ячейки месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // если в рассматриваемом i-м месяце продаж меньше минимума
                minMonth = i; // запомним его как минимальный
            }
        }

        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    //номер месяца, в котором был максимум продаж, то есть осуществлены продажи на максимальную сумму
    public int maxSales(long[] sales) {
        int maxMonth = 0; // номер ячейки месяца с максимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) { // если в рассматриваемом i-м месяце продаж больше максимума
                maxMonth = i; // запомним его как максимальный
            }
        }

        return maxMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }
}
