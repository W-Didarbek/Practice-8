package Decorator.report;

import Decorator.report.SalesReport.Sale;
import java.util.Comparator;
import java.util.List;

public class SortingDecorator extends ReportDecorator {
    private String criterion; // "date" или "amount"

    public SortingDecorator(IReport report, String criterion) {
        super(report);
        this.criterion = criterion;
    }

    @Override
    public String generate() {
        if (wrappedReport instanceof SalesReport) {
            SalesReport salesReport = (SalesReport) wrappedReport;
            List<Sale> sorted = salesReport.getSales();

            if ("date".equalsIgnoreCase(criterion)) {
                sorted.sort(Comparator.comparing(Sale::getDate));
            } else if ("amount".equalsIgnoreCase(criterion)) {
                sorted.sort(Comparator.comparingDouble(Sale::getAmount).reversed());
            }

            StringBuilder sb = new StringBuilder("=== Отчет по продажам (сортировка по: "
                    + criterion + ") ===\n");
            for (Sale sale : sorted) {
                sb.append(sale.toString()).append("\n");
            }
            sb.append("====================================\n");
            return sb.toString();
        }

        return wrappedReport.generate();
    }
}