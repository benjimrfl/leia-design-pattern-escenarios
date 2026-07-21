public class MultipleChoiceGrader {
    public int autoGrade(String[] correct, String[] answers) {
        int score = 0;
        for (int i = 0; i < correct.length; i++) {
            if (correct[i].equals(answers[i])) {
                score += 1;
            }
        }
        return score;
    }
}
