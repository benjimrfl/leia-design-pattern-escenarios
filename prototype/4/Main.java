public class Main {
    public static void main(String[] args) {
        ContractTemplate ndaTemplate = new ContractTemplate("NDA-STANDARD", "Spain");
        ndaTemplate.customizeForClient("Client A");

        ContractTemplate secondNda = new ContractTemplate("NDA-STANDARD", "Spain");
        secondNda.customizeForClient("Client B");
    }
} // Every new client contract re-runs the same slow legal database query to rebuild an identical set of clauses, even when only the client name and a couple of fields actually change.
