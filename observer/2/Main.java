public class Main {
    public static void main(String[] args) {
        SecureRoomAccess lab = new SecureRoomAccess("Server Room");
        lab.personEnters("Benji", 23);
    }
} // Future enhancements may include additional listeners (AI-based monitoring, SMS alerts), requiring a publish-subscribe mechanism.
