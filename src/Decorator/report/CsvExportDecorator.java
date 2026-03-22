package Decorator.report;

import Decorator.report.SalesReport.Sale;
import Decorator.report.UserReport.User;

public class CsvExportDecorator extends ReportDecorator {
    public CsvExportDecorator(IReport report) {
        super(report);
    }

    @Override
    public String generate() {
        String content = wrappedReport.generate();

        if (wrappedReport instanceof SalesReport) {
            SalesReport salesReport = (SalesReport) wrappedReport;
            StringBuilder csv = new StringBuilder("Дата,Товар,Сумма\n");
            for (Sale sale : salesReport.getSales()) {
                csv.append(sale.getDate()).append(",")
                        .append(sale.getProduct()).append(",")
                        .append(sale.getAmount()).append("\n");
            }
            return "=== CSV Экспорт ===\n" + csv.toString();

        } else if (wrappedReport instanceof UserReport) {
            UserReport userReport = (UserReport) wrappedReport;
            StringBuilder csv = new StringBuilder("Имя,Email,Дата регистрации\n");
            for (User user : userReport.getUsers()) {
                csv.append(user.getName()).append(",")
                        .append(user.getEmail()).append(",")
                        .append(user.getRegistrationDate()).append("\n");
            }
            return "=== CSV Экспорт ===\n" + csv.toString();
        }

        return content;
    }
}