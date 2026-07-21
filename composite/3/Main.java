public class Main {
    public static void main(String[] args) {
        DirectoryNode root = new DirectoryNode("project");
        FileNode readme = new FileNode("README.md", 1200);
        DirectoryNode src = new DirectoryNode("src");
        src.add(new FileNode("Main.java", 3400));
        src.add(new FileNode("Utils.java", 1800));
        root.add(readme);
        root.add(src);

        root.print("");
        System.out.println("Total size: " + root.getSize() + " bytes");
    }
} // The file explorer needs to support arbitrarily nested folders and treat files and folders the same way when computing sizes or rendering the tree.
