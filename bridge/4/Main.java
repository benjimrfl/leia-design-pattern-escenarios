public class Main {
    public static void main(String[] args) {
        CircleVectorRenderer circleVector = new CircleVectorRenderer();
        circleVector.draw(5.0);

        SquareRasterRenderer squareRaster = new SquareRasterRenderer();
        squareRaster.draw(3.0);
    }
} // New shapes (triangle, polygon) and new rendering backends (GPU-accelerated, print) are both on the roadmap, which today would multiply the number of renderer classes.
