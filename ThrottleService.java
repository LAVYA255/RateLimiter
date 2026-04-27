public class ThrottleService {

    private final Throttler throttler;

    public ThrottleService(Throttler throttler) {
        this.throttler = throttler;
    }

    public boolean process(IncomingRequest incoming) {
        return this.throttler.shouldAccept(incoming);
    }
}
