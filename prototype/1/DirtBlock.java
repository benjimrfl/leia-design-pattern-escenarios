public class DirtBlock implements Block {
    private Mesh mesh;
    private Texture texture;
    private PhysicsShape collisionShape;

    public DirtBlock() {
        this.mesh = ModelLoader.loadMesh("dirt.obj");
        this.texture = TextureLoader.load("dirt.png");
        this.collisionShape = PhysicsEngine.createShape(mesh);
    }

    @Override
    public void renderAt(int x, int y, int z) {
        Graphics.draw(mesh, texture, x, y, z);
    }
}
