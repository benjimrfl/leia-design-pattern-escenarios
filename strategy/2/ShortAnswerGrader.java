public class ShortAnswerGrader {
    public int grade(String[] correct, String[] answers) {
        int score = 0;
        for (int i = 0; i < correct.length; i++) {
            if (correct[i].trim().equalsIgnoreCase(answers[i].trim())) {
                score += 1;
            }
        }
        return score;
    }
}
