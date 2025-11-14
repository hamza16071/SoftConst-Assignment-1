        import java.util.ArrayList;
        import java.util.Arrays;
        import java.util.List;
        import java.util.HashMap;

public class Amazon implements CloudHostingProvider, CDNProvider, CloudStorageProvider {

    private final HashMap<String, byte[]> storage = new HashMap<>();
    private final List<String> servers = new ArrayList<>();

    @Override
    public String createServer(String region) {
        String id = "aws-" + region + "-" + (servers.size()+1);
        servers.add(id);
        return id;
    }

    @Override
    public String[] listServers(String region) {
        // For demo return servers that contain region
        return servers.stream().filter(s -> s.contains(region)).toArray(String[]::new);
    }

    @Override
    public String getCDNAddress() {
        return "https://cdn.amazon.example/" + System.identityHashCode(this);
    }

    @Override
    public void storeFile(String name, byte[] content) {
        storage.put(name, Arrays.copyOf(content, content.length));
    }

    @Override
    public byte[] getFile(String name) {
        return storage.get(name);
    }
}
