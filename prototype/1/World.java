public class World {
    private Map<Position, Block> placed = new HashMap<>();

    public void placeBlock(BlockType type, int x, int y, int z) {
        Block block;
        switch(type) {
            case STONE:
                block = new StoneBlock();
                break;
            case DIRT:
                block = new DirtBlock();
                break;
            case BRICK:
                block = new BrickBlock();
                break;
            default:
                throw new IllegalArgumentException("Tipo de bloque desconocido");
        }
        block.renderAt(x, y, z);
        placed.put(new Position(x, y, z), block);
    }
} // Performance may suffer as more block types are added with costly mesh/texture loading; cloning existing prototypes would improve efficiency.
