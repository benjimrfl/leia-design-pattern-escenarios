public class TeacherAlert {
    public static void checkAndNotify(String studentName, int points) {
        if (points < 5) {
            System.out.println("Alert: " + studentName + " scored low points.");
        }
    }
}
