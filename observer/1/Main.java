public class Main {
    public static void main(String[] args) {
        StudentProgress benji = new StudentProgress("Benji");
        benji.completeActivity(3);
    }
} // As more systems (parent portal, gamification, badges) subscribe to progress updates, decoupling is needed to avoid hard dependencies.
