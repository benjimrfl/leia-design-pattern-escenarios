public class Main {
    public static void main(String[] args) {
        ReportService service = new ReportService();
        service.exportReport("pdf", "Quarterly sales report");
        service.exportReport("csv", "Raw transaction data");
    }
} // New export formats (JSON, XML, Google Sheets) are being requested by clients, and each one requires touching this same growing chain of conditionals.
