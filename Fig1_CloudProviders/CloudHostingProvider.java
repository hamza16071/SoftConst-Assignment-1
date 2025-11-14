public interface CloudHostingProvider {
    String createServer(String region);
    String[] listServers(String region);
}
