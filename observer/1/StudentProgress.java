public class StudentProgress {
    private String studentName;

    public StudentProgress(String studentName) {
        this.studentName = studentName;
    }

    public void completeActivity(int points) {
        System.out.println(studentName + " completed an activity and earned " + points + " points.");
        GlobalRanking.updatePoints(studentName, points);
        PersonalReport.addEntry(studentName, points);
        TeacherAlert.checkAndNotify(studentName, points);
    }
}
