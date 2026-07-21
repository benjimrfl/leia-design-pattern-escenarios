public abstract class EnemyUnit {
    protected String name;
    protected int health;
    protected String behaviorTree;
    protected String animationSet;

    public abstract EnemyUnit copy();

    public void spawn() {
        System.out.println("Spawning " + name + " with " + health + " HP");
    }
}
