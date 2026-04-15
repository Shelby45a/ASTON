public class Main {
    public static void main(String[] args) {
        Handler ch = new AuthHandler();
        ch.setNext(new LogHandler());

        ch.handle("log");
    }
}