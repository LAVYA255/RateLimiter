public class Gateway {

    private final ThrottleService service;

    public Gateway(ThrottleService service) {
        this.service = service;
    }

    public boolean dispatch(IncomingRequest incoming) {
        return this.service.process(incoming);
    }
}
