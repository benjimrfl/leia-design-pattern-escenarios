public class Main {
    public static void main(String[] args) {
        Window window = new SimpleWindow();
        window = new ScrollBarDecorator(window);
        window = new BorderDecorator(window);
        window.render();
    }
} // The toolkit needs to support optional shadows, title bars and resize handles too, applied in any combination and order chosen at runtime by the developer using the toolkit.
