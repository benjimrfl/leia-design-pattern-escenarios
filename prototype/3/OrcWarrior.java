public class OrcWarrior extends EnemyUnit {
    public OrcWarrior() {
        this.name = "Orc Warrior";
        this.health = 120;
        this.behaviorTree = loadBehaviorTreeFromDisk("orc_warrior.bt");
        this.animationSet = loadAnimationsFromDisk("orc_warrior_anims");
    }

    private String loadBehaviorTreeFromDisk(String file) {
        System.out.println("Loading behavior tree from " + file + " (expensive)");
        return "orc-behavior";
    }

    private String loadAnimationsFromDisk(String folder) {
        System.out.println("Loading animations from " + folder + " (expensive)");
        return "orc-anims";
    }

    public EnemyUnit copy() {
        OrcWarrior clone = new OrcWarrior();
        clone.health = this.health;
        return clone;
    }
}
