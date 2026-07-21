public class FileNode extends FileSystemNode {
    private long sizeInBytes;

    public FileNode(String name, long sizeInBytes) {
        super(name);
        this.sizeInBytes = sizeInBytes;
    }

    public long getSize() {
        return sizeInBytes;
    }

    public void print(String indent) {
        System.out.println(indent + name + " (" + sizeInBytes + " bytes)");
    }
}
