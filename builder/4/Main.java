public class Main {
    public static void main(String[] args) {
        ComputerConfiguration gamingPc = new ComputerConfiguration("Intel i9", "RTX 4090", 32, 2000, "Liquid Cooling", "1000W");
        gamingPc.printSpecs();

        ComputerConfiguration officePc = new ComputerConfiguration("Intel i3", "Integrated", 8, 256, "Air Cooling", "400W");
        officePc.printSpecs();
    }
} // The store wants to let customers optionally add RGB lighting, extra fans, a second storage drive and a custom case window, all independently of each other.
