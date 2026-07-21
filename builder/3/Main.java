public class Main {
    public static void main(String[] args) {
        InsurancePolicy basicPolicy = new InsurancePolicy("Ana Ruiz", "Auto", 500.0);
        basicPolicy.printSummary();

        InsurancePolicy fullPolicy = new InsurancePolicy("Marco Diaz", "Auto", 250.0, true, true, "Laura Diaz");
        fullPolicy.printSummary();
    }
} // New optional coverage riders (pet damage, rental car reimbursement, natural disaster cover) are expected soon, and each combination currently needs its own constructor overload.
