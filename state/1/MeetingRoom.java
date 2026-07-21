public class MeetingRoom {
    private String status = "available";

    public void viewStatus() {
        System.out.println("Room is currently: " + status);
    }

    public void book() {
        if (status.equals("available")) {
            System.out.println("Room has been booked.");
            status = "booked";
        } else {
            System.out.println("Cannot book the room. It is " + status + ".");
        }
    }

    public void cancelBooking() {
        if (status.equals("booked")) {
            System.out.println("Booking cancelled.");
            status = "available";
        } else {
            System.out.println("No booking to cancel.");
        }
    }

    public void enterRoom() {
        if (status.equals("booked")) {
            System.out.println("You have entered the room.");
            status = "in_use";
        } else if (status.equals("available")) {
            System.out.println("You need to book the room before entering.");
        } else {
            System.out.println("Room is already in use.");
        }
    }

    public void leaveRoom() {
        if (status.equals("in_use")) {
            System.out.println("You have left the room.");
            status = "available";
        } else {
            System.out.println("Cannot leave a room that is not in use.");
        }
    }
}
