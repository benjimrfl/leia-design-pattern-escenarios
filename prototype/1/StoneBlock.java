public class StoneBlock implements Block {
    private Mesh mesh;
    private Texture texture;
    private PhysicsShape collisionShape;

    public StoneBlock() {
        this.mesh = ModelLoader.loadMesh("stone.obj");
        this.texture = TextureLoader.load("stone.png");
        this.collisionShape = PhysicsEngine.createShape(mesh);
    }

    @Override
    public void renderAt(int x, int y, int z) {
        Graphics.draw(mesh, texture, x, y, z);
    }
}
