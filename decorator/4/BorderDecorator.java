public class BorderDecorator implements Window {
    private Window window;

    public BorderDecorator(Window window) {
        this.window = window;
    }

    public void render() {
        window.render();
        System.out.println("Adding decorative border");
    }
}
