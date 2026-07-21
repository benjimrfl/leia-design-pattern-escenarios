public class Main {
    public static void main(String[] args) {
        MeetingRoom room = new MeetingRoom();
        room.viewStatus();
        room.enterRoom();
        room.book();
        room.viewStatus();
        room.enterRoom();
        room.viewStatus();
        room.book();
        room.leaveRoom();
        room.viewStatus();
        room.cancelBooking();
    }
} // New room states (cleaning, maintenance, reserved) may be added in the future, making state-dependent logic harder to maintain with conditionals.
