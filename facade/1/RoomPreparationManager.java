public class RoomPreparationManager {
    private LightingSystem lighting = new LightingSystem();
    private PuzzleSystem puzzles = new PuzzleSystem();
    private AudioSystem audio = new AudioSystem();
    private SurveillanceSystem surveillance = new SurveillanceSystem();
    private ClimateControlSystem climate = new ClimateControlSystem();
    private ScentDiffuserSystem scents = new ScentDiffuserSystem();
    private LockingSystem locks = new LockingSystem();

    public void prepareRoomForSession(String roomType, String scent) {
        lighting.setMoodLighting();
        puzzles.resetPuzzles();
        audio.playIntroMusic();
        surveillance.activateCameras();
        climate.adjustTemperature(roomType);
        scents.releaseScent(scent);
        locks.lockDoors();
        System.out.println("Room is ready for a new escape session.");
    }
} 
 
 // It's likely that more systems (emergency protocols, multilingual briefings, remote checks) will be added to the preparation logic, making it harder to maintain
