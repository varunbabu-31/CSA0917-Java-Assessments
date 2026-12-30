public class Q5_TokenGenerator {
    private static int nextToken = 1;
    private static int totalRegistered = 0;

    public static synchronized int allocateToken() {
        totalRegistered++;
        return nextToken++;
    }

    public static int getTotalRegistered() { return totalRegistered; }

    public static void main(String[] args) {
        System.out.println("Token 1: " + allocateToken());
        System.out.println("Token 2: " + allocateToken());
        System.out.println("Total Registered: " + getTotalRegistered());
    }
}
