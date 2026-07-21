public class Main {
    public static void main(String[] args) {
        Amplifier amplifier = new Amplifier();
        DvdPlayer dvdPlayer = new DvdPlayer();
        Projector projector = new Projector();
        Screen screen = new Screen();
        TheaterLights lights = new TheaterLights();

        lights.dim(10);
        screen.down();
        projector.on();
        projector.wideScreenMode();
        amplifier.on();
        amplifier.setVolume(15);
        dvdPlayer.on();
        dvdPlayer.play("Inception");
    }
} // Every time a user wants to just watch a movie, this same sequence of calls across five subsystems has to be repeated correctly, and it is easy to forget a step.
