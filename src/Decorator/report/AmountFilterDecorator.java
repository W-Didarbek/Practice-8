package Decorator.report;

import Decorator.report.SalesReport.Sale;
import java.util.List;
import java.util.stream.Collectors;

public class AmountFilterDecorator extends ReportDecorator {
    private double minAmount;

    public AmountFilterDecorator(IReport report, double minAmount) {
        super(report);
        this.minAmount = minAmount;
    }

    @Override
    public String generate() {
        if (wrappedReport instanceof SalesReport) {
            SalesReport salesReport = (SalesReport) wrappedReport;
            List<Sale> filtered = salesReport.getSales().stream()
                    .filter(sale -> sale.getAmount() >= minAmount)
                    .collect(Collectors.toList());

            StringBuilder sb = new StringBuilder("=== Отчет по продажам (фильтр по сумме ≥ "
                    + minAmount + " руб.) ===\n");
            for (Sale sale : filtered) {
                sb.append(sale.toString()).append("\n");
            }
            sb.append("==========================================\n");
            return sb.toString();
        }

        return wrappedReport.generate();
    }
}