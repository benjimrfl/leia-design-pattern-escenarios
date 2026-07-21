public class FileCompressor {
    public byte[] compress(String algorithm, byte[] data) {
        if (algorithm.equalsIgnoreCase("zip")) {
            System.out.println("Compressing with ZIP algorithm");
            return zipCompress(data);
        } else if (algorithm.equalsIgnoreCase("rar")) {
            System.out.println("Compressing with RAR algorithm");
            return rarCompress(data);
        } else if (algorithm.equalsIgnoreCase("gzip")) {
            System.out.println("Compressing with GZIP algorithm");
            return gzipCompress(data);
        } else {
            throw new IllegalArgumentException("Unknown algorithm: " + algorithm);
        }
    }

    private byte[] zipCompress(byte[] data) {
        return data;
    }

    private byte[] rarCompress(byte[] data) {
        return data;
    }

    private byte[] gzipCompress(byte[] data) {
        return data;
    }
}
