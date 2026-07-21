public class CustomReport implements Report {
    private String content;
    private boolean header;
    private boolean pagination;
    private boolean watermark;
    private boolean digitalSignature;
    private String exportFormat;

    public CustomReport(String content, boolean header, boolean pagination, boolean watermark, boolean digitalSignature, String exportFormat) {
        this.content = content;
        this.header = header;
        this.pagination = pagination;
        this.watermark = watermark;
        this.digitalSignature = digitalSignature;
        this.exportFormat = exportFormat;
    }

    @Override
    public void generate() {
        System.out.println("Generating report:");

        if (header) {
            System.out.println("[Header: Company Logo and Info]");
        }

        System.out.println(content);

        if (pagination) {
            System.out.println("[Pagination added]");
        }

        if (watermark) {
            System.out.println("[Watermark: Confidential]");
        }

        if (digitalSignature) {
            System.out.println("[Digital Signature applied]");
        }

        System.out.println("[Exported as: " + exportFormat.toUpperCase() + "]");
    }
}
