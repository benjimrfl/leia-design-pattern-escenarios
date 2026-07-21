public class CommentThread {
    private final List<Object> elements = new ArrayList<>();

    public void add(Object element) {
        elements.add(element);
    }

    public void display(int indentLevel) {
        for (Object element : elements) {
            if (element instanceof Comment) {
                ((Comment) element).show(indentLevel);
            } else if (element instanceof CommentThread) {
                ((CommentThread) element).display(indentLevel + 1);
            }
        }
    }

    public int countAllMessages() {
        int total = 0;
        for (Object element : elements) {
            if (element instanceof Comment) {
                total += ((Comment) element).countMessages();
            } else if (element instanceof CommentThread) {
                total += ((CommentThread) element).countAllMessages();
            }
        }
        return total;
    }
} // Future enhancements may allow users to create deeply nested discussion threads with consistent traversal and rendering.
