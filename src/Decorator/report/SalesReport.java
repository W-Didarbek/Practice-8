package Decorator.report;

import java.util.ArrayList;
import java.util.List;

public class SalesReport implements IReport {
    private List<Sale> sales;

    public SalesReport() {
        this.sales = generateMockSales();
    }

    private List<Sale> generateMockSales() {
        List<Sale> list = new ArrayList<>();
        list.add(new Sale("2025-03-20", 1500.0, "Товар A"));
        list.add(new Sale("2025-03-21", 2300.0, "Товар B"));
        list.add(new Sale("2025-03-22", 800.0, "Товар C"));
        list.add(new Sale("2025-03-23", 3100.0, "Товар D"));
        list.add(new Sale("2025-03-24", 1200.0, "Товар E"));
        return list;
    }

    public List<Sale> getSales() {
        return sales;
    }

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder("=== Отчет по продажам ===\n");
        for (Sale sale : sales) {
            sb.append(sale.toString()).append("\n");
        }
        sb.append("========================\n");
        return sb.toString();
    }

    // Вспомогательный класс для данных продажи
    public static class Sale {
        private String date;
        private double amount;
        private String product;

        public Sale(String date, double amount, String product) {
            this.date = date;
            this.amount = amount;
            this.product = product;
        }

        public String getDate() { return date; }
        public double getAmount() { return amount; }
        public String getProduct() { return product; }

        @Override
        public String toString() {
            return String.format("%s | %s | %.2f руб.", date, product, amount);
        }
    }
}