public class Exam {
    private String[] correctAnswers;
    private String[] studentAnswers;

    public Exam(String[] correct, String[] student) {
        this.correctAnswers = correct;
        this.studentAnswers = student;
    }

    public int calculateScore(MultipleChoiceGrader mc, ShortAnswerGrader shortG, OpenQuestionGrader open) {
        if (mc != null) {
            return mc.autoGrade(correctAnswers, studentAnswers);
        } else if (shortG != null) {
            return shortG.grade(correctAnswers, studentAnswers);
        } else if (open != null) {
            return open.manualReview(correctAnswers, studentAnswers);
        }
        throw new IllegalArgumentException("No grading strategy provided");
    }
} // Different grading algorithms (AI-assisted, percentile-based, rubric-driven) may be introduced without altering the core exam logic.
