public class ScrollBarDecorator implements Window {
    private Window window;

    public ScrollBarDecorator(Window window) {
        this.window = window;
    }

    public void render() {
        window.render();
        System.out.println("Adding scroll bars");
    }
}
