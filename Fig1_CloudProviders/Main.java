public class Main {
    public static void main(String[] args) {
        System.out.println("--- Fig1: Cloud Providers Demo ---");
        Amazon amazon = new Amazon();
        String server = amazon.createServer("us-east-1");
        System.out.println("Created server: " + server);
        amazon.storeFile("hello.txt", "Hello Amazon".getBytes());
        System.out.println("Stored file 'hello.txt' on Amazon, CDN: " + amazon.getCDNAddress());

        Dropbox dropbox = new Dropbox();
        dropbox.storeFile("notes.txt", "Notes from Dropbox".getBytes());
        System.out.println("Stored file 'notes.txt' on Dropbox, retrieved: " + new String(dropbox.getFile("notes.txt")));
    }
}
