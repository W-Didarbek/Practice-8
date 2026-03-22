package Decorator.client;

import Decorator.report.*;

import java.util.*;

public class ReportClient {

    public static IReport buildReportWithDecorators(String reportType, Map<String, Object> options) {
        IReport report;

        // Базовый отчет
        if ("sales".equalsIgnoreCase(reportType)) {
            report = new SalesReport();
        } else if ("users".equalsIgnoreCase(reportType)) {
            report = new UserReport();
        } else {
            throw new IllegalArgumentException("Неизвестный тип отчета: " + reportType);
        }

        // Применяем декораторы в зависимости от опций
        if (options.containsKey("dateFrom") && options.containsKey("dateTo")) {
            report = new DateFilterDecorator(report,
                    (String) options.get("dateFrom"),
                    (String) options.get("dateTo"));
        }

        if (options.containsKey("sortBy")) {
            report = new SortingDecorator(report, (String) options.get("sortBy"));
        }

        if (options.containsKey("minAmount")) {
            report = new AmountFilterDecorator(report, (double) options.get("minAmount"));
        }

        if (options.containsKey("exportCsv") && (boolean) options.get("exportCsv")) {
            report = new CsvExportDecorator(report);
        }

        if (options.containsKey("exportPdf") && (boolean) options.get("exportPdf")) {
            report = new PdfExportDecorator(report);
        }

        return report;
    }
}