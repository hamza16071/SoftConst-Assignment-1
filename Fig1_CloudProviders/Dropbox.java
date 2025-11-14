        import java.util.HashMap;
        import java.util.Arrays;

public class Dropbox implements CloudStorageProvider {
    private final HashMap<String, byte[]> storage = new HashMap<>();

    @Override
    public void storeFile(String name, byte[] content) {
        storage.put(name, Arrays.copyOf(content, content.length));
    }

    @Override
    public byte[] getFile(String name) {
        return storage.get(name);
    }
}
