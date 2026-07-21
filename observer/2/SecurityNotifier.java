public class SecurityNotifier {
    public static void notifyIfUnusual(String person, int hour) {
        if (hour < 6 || hour > 22) {
            System.out.println("Security notice: " + person + " accessed at unusual time: " + hour + ":00.");
        }
    }
}
