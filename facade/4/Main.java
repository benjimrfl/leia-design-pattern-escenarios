public class Main {
    public static void main(String[] args) {
        AvailabilityService availability = new AvailabilityService();
        PricingEngine pricing = new PricingEngine();
        InsuranceService insurance = new InsuranceService();
        ContractGenerator contracts = new ContractGenerator();
        RentalPaymentProcessor payments = new RentalPaymentProcessor();

        String customerId = "CUST-88";
        String carModel = "Sedan";

        if (availability.checkAvailability(carModel, "2026-08-01")) {
            double price = pricing.calculatePrice(carModel, 5);
            insurance.addInsurance(customerId);
            contracts.generateContract(customerId, carModel);
            payments.charge(customerId, price);
        }
    }
} // Every booking screen in the app (web, mobile, kiosk) needs to repeat this same five-step orchestration to rent a car, and each one currently wires it up independently.
