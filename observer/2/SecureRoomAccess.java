public class SecureRoomAccess {
    private String roomName;

    public SecureRoomAccess(String roomName) {
        this.roomName = roomName;
    }

    public void personEnters(String personName, int hour) {
        System.out.println(personName + " entered room: " + roomName + " at hour " + hour);
        AccessLog.recordEntry(personName, roomName, hour);
        AccessRestrictionChecker.check(personName);
        SecurityNotifier.notifyIfUnusual(personName, hour);
    }
}
