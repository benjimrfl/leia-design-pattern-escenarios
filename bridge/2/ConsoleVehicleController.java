public class ConsoleVehicleController {
    public void drive(String direction) {
        System.out.println("Driving " + direction + " using joystick");
    }

    public void boost() {
        System.out.println("Boosting using trigger button");
    }
} // New controller types (e.g., mobile touch, VR) or interaction modes may emerge, requiring separation of input devices from game entities.
