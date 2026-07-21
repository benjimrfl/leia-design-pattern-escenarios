public class Comment implements PostElement {
    private final String content;

    public Comment(String content) {
        this.content = content;
    }

    public void show(int indentLevel) {
        System.out.println(" ".repeat(indentLevel * 2) + "- " + content);
    }

    public int countMessages() {
        return 1;
    }
}
