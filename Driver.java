public class Driver {

    public static void main(String[] arguments) throws InterruptedException {

        ThrottlePolicy policy = PolicyFactory.build("SLIDING_WINDOW");
        Throttler throttler = new Throttler(policy);
        ThrottleService service = new ThrottleService(throttler);
        Gateway gateway = new Gateway(service);

        final String clientId = "user1";
        final String apiKey = "api-key";
        final String sourceIp = "127.0.0.1";

        int attempt = 0;
        while (attempt < 10) {
            IncomingRequest incoming = new IncomingRequest(
                    clientId,
                    apiKey,
                    sourceIp,
                    System.currentTimeMillis()
            );

            boolean accepted = gateway.dispatch(incoming);
            System.out.println("Request " + attempt + " allowed: " + accepted);

            attempt++;
            Thread.sleep(1000L);
        }
    }
}
