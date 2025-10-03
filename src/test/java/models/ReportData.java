package models;

public class ReportData {
    private String partialReportName;

    public ReportData() {}

    public ReportData(String partialReportName) {
        this.partialReportName = partialReportName;
    }

    public String getPartialReportName() {
        return partialReportName;
    }

    public void setPartialReportName(String partialReportName) {
        this.partialReportName = partialReportName;
    }
}
