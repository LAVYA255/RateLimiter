public interface ThrottlePolicy {

    boolean isPermitted(IncomingRequest incoming);
}
