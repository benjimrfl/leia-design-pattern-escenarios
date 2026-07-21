public class InsurancePolicy {
    private final String policyHolder;
    private final String coverageType;
    private final double deductible;
    private final boolean hasRoadsideAssistance;
    private final boolean hasLegalCover;
    private final String beneficiary;

    public InsurancePolicy(String policyHolder, String coverageType, double deductible) {
        this(policyHolder, coverageType, deductible, false, false, null);
    }

    public InsurancePolicy(String policyHolder, String coverageType, double deductible, boolean hasRoadsideAssistance) {
        this(policyHolder, coverageType, deductible, hasRoadsideAssistance, false, null);
    }

    public InsurancePolicy(String policyHolder, String coverageType, double deductible, boolean hasRoadsideAssistance, boolean hasLegalCover, String beneficiary) {
        this.policyHolder = policyHolder;
        this.coverageType = coverageType;
        this.deductible = deductible;
        this.hasRoadsideAssistance = hasRoadsideAssistance;
        this.hasLegalCover = hasLegalCover;
        this.beneficiary = beneficiary;
    }

    public void printSummary() {
        System.out.println(policyHolder + " - " + coverageType + " - deductible: " + deductible + ", roadside: " + hasRoadsideAssistance + ", legal: " + hasLegalCover + ", beneficiary: " + beneficiary);
    }
}
