public class Main {
    public static void main(String[] args) {
        Report basic = new BasicReport("Sales Data Q1");
        basic.generate();

        System.out.println();

        Report complex = new CustomReport("HR Policy Report", true, true, false, true, "pdf");
        complex.generate();

        System.out.println();

        Report encrypted = new EncryptedReport("Confidential Financial Report");
        encrypted.generate();
    }
} // Report features (headers, footers, watermarks, encryption) may evolve independently, so flexible extension without modifying base logic is needed.
