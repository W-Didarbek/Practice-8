package Decorator.report;

import Decorator.report.SalesReport.Sale;
import java.util.List;
import java.util.stream.Collectors;

public class DateFilterDecorator extends ReportDecorator {
    private String startDate;
    private String endDate;

    public DateFilterDecorator(IReport report, String startDate, String endDate) {
        super(report);
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public String generate() {
        String original = wrappedReport.generate();

        // Проверяем, является ли базовый отчет SalesReport
        if (wrappedReport instanceof SalesReport) {
            SalesReport salesReport = (SalesReport) wrappedReport;
            List<Sale> filtered = salesReport.getSales().stream()
                    .filter(sale -> sale.getDate().compareTo(startDate) >= 0
                            && sale.getDate().compareTo(endDate) <= 0)
                    .collect(Collectors.toList());

            StringBuilder sb = new StringBuilder("=== Отчет по продажам (фильтр по датам: "
                    + startDate + " - " + endDate + ") ===\n");
            for (Sale sale : filtered) {
                sb.append(sale.toString()).append("\n");
            }
            sb.append("==========================================\n");
            return sb.toString();
        }

        return original;
    }
}