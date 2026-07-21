public class ReportService {
    public void exportReport(String format, String content) {
        DocumentExporter exporter;
        if (format.equalsIgnoreCase("pdf")) {
            exporter = new PdfExporter();
        } else if (format.equalsIgnoreCase("csv")) {
            exporter = new CsvExporter();
        } else if (format.equalsIgnoreCase("excel")) {
            exporter = new ExcelExporter();
        } else {
            throw new IllegalArgumentException("Unsupported format: " + format);
        }
        exporter.export(content);
    }
}
