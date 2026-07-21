public class Main {
    public static void main(String[] args) {
        OrcWarrior templateOrc = new OrcWarrior();
        templateOrc.spawn();

        EnemyUnit secondOrc = templateOrc.copy();
        secondOrc.spawn();

        EnemyUnit thirdOrc = new OrcWarrior();
        thirdOrc.spawn();
    }
} // The level designer wants to spawn dozens of enemies of the same type at once, and reloading the behavior tree and animation set from disk for every single one is causing noticeable lag.
