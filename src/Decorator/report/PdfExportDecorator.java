package Decorator.report;

public class PdfExportDecorator extends ReportDecorator {
    public PdfExportDecorator(IReport report) {
        super(report);
    }

    @Override
    public String generate() {
        String content = wrappedReport.generate();

        // Симуляция PDF экспорта
        return "[PDF документ]\n" + content + "\n[Конец PDF документа]";
    }
}