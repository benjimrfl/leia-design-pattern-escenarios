public class ContractTemplate {
    private String templateId;
    private List<String> clauses;
    private String jurisdiction;

    public ContractTemplate(String templateId, String jurisdiction) {
        this.templateId = templateId;
        this.jurisdiction = jurisdiction;
        this.clauses = loadClausesFromLegalDatabase(templateId);
    }

    private List<String> loadClausesFromLegalDatabase(String templateId) {
        System.out.println("Querying legal database for template " + templateId + " (slow network call)");
        List<String> result = new ArrayList<>();
        result.add("Standard liability clause");
        result.add("Termination clause");
        return result;
    }

    public void customizeForClient(String clientName) {
        System.out.println("Contract " + templateId + " customized for " + clientName + " under " + jurisdiction + " law, with " + clauses.size() + " clauses");
    }
}
