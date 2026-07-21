public class OpenQuestionGrader {
    public int manualReview(String[] correct, String[] answers) {
        int score = 0;
        for (int i = 0; i < answers.length; i++) {
            if (!answers[i].trim().isEmpty()) {
                score += 1;
            }
        }
        return score;
    }
}
