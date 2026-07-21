public class Main {
    public static void main(String[] args) {
        FileCompressor compressor = new FileCompressor();
        byte[] data = "sample file content".getBytes();
        compressor.compress("zip", data);
        compressor.compress("gzip", data);
    }
} // A new Brotli algorithm and a configurable compression-level option are both being requested, and each one needs another branch wired into this same method.
