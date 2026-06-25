package entity;

public class Report {

    private String reportId;
    private String reportName;
    private String generatedDate;

    public Report() {
    }

    public Report(String reportId, String reportName, String generatedDate) {
        this.reportId = reportId;
        this.reportName = reportName;
        this.generatedDate = generatedDate;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public String getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(String generatedDate) {
        this.generatedDate = generatedDate;
    }

    @Override
    public String toString() {
        return "Report ID : " + reportId +
                "\nName      : " + reportName +
                "\nDate      : " + generatedDate;
    }
}