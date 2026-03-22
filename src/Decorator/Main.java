package Decorator;

import Decorator.client.ReportClient;
import Decorator.report.IReport;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        System.out.println("========== Тест 1: Отчет по продажам с фильтром по датам ==========");
        Map<String, Object> options1 = new HashMap<>();
        options1.put("dateFrom", "2025-03-21");
        options1.put("dateTo", "2025-03-23");

        IReport report1 = ReportClient.buildReportWithDecorators("sales", options1);
        System.out.println(report1.generate());

        System.out.println("\n========== Тест 2: Отчет по продажам с сортировкой по сумме ==========");
        Map<String, Object> options2 = new HashMap<>();
        options2.put("sortBy", "amount");

        IReport report2 = ReportClient.buildReportWithDecorators("sales", options2);
        System.out.println(report2.generate());

        System.out.println("\n========== Тест 3: Отчет по продажам с фильтром по сумме ==========");
        Map<String, Object> options3 = new HashMap<>();
        options3.put("minAmount", 2000.0);

        IReport report3 = ReportClient.buildReportWithDecorators("sales", options3);
        System.out.println(report3.generate());

        System.out.println("\n========== Тест 4: Отчет по пользователям с экспортом в CSV ==========");
        Map<String, Object> options4 = new HashMap<>();
        options4.put("exportCsv", true);

        IReport report4 = ReportClient.buildReportWithDecorators("users", options4);
        System.out.println(report4.generate());

        System.out.println("\n========== Тест 5: Комбинация декораторов (фильтр по датам + сортировка + PDF) ==========");
        Map<String, Object> options5 = new HashMap<>();
        options5.put("dateFrom", "2025-03-20");
        options5.put("dateTo", "2025-03-24");
        options5.put("sortBy", "amount");
        options5.put("exportPdf", true);

        IReport report5 = ReportClient.buildReportWithDecorators("sales", options5);
        System.out.println(report5.generate());

        System.out.println("\n========== Тест 6: Все декораторы вместе ==========");
        Map<String, Object> options6 = new HashMap<>();
        options6.put("dateFrom", "2025-03-21");
        options6.put("dateTo", "2025-03-24");
        options6.put("sortBy", "date");
        options6.put("minAmount", 1000.0);
        options6.put("exportCsv", true);
        options6.put("exportPdf", true);

        IReport report6 = ReportClient.buildReportWithDecorators("sales", options6);
        System.out.println(report6.generate());
    }
}