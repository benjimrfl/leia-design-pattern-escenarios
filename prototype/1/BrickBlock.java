public class BrickBlock implements Block {
    private Mesh mesh;
    private Texture texture;
    private PhysicsShape collisionShape;

    public BrickBlock() {
        this.mesh = ModelLoader.loadMesh("brick.obj");
        this.texture = TextureLoader.load("brick.png");
        this.collisionShape = PhysicsEngine.createShape(mesh);
    }

    @Override
    public void renderAt(int x, int y, int z) {
        Graphics.draw(mesh, texture, x, y, z);
    }
}
