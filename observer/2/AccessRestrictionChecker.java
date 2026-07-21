public class AccessRestrictionChecker {
    public static void check(String person) {
        if (person.equals("Juan")) {
            System.out.println("ALERT: Restricted person " + person + " tried to access!");
        }
    }
}
