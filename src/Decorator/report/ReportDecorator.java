package Decorator.report;

public abstract class ReportDecorator implements IReport {
    protected IReport wrappedReport;

    public ReportDecorator(IReport report) {
        this.wrappedReport = report;
    }

    @Override
    public String generate() {
        return wrappedReport.generate();
    }
}