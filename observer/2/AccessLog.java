public class AccessLog {
    public static void recordEntry(String person, String room, int hour) {
        System.out.println("Logged entry: " + person + " entered " + room + " at " + hour + ":00.");
    }
}
