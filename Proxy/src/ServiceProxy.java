class ServiceProxy implements Service {
    private RealService realService;

    public synchronized void request() {
        if (realService == null) {
            realService = new RealService();
        }
        System.out.println("Прокси перед вызовом");
        realService.request();
    }
}