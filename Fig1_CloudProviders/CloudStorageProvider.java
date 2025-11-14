public interface CloudStorageProvider {
    void storeFile(String name, byte[] content);
    byte[] getFile(String name);
}
