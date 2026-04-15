class LogHandler extends Handler {
    public void handle(String request) {
        if (request.equals("log")) {
            System.out.println("Обработано LogHandler");
        } else if (next != null) {
            next.handle(request);
        }
    }
}