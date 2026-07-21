public class EncryptedReport implements Report {
    private String content;

    public EncryptedReport(String content) {
        this.content = content;
    }

    @Override
    public void generate() {
        System.out.println("Generating encrypted report...");
        System.out.println("[Encrypted Content: ***PROTECTED***]");
    }
}
