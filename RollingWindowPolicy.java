import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class RollingWindowPolicy implements ThrottlePolicy {

    private final int requestCap;
    private final long windowMillis;
    private final Map<String, Deque<Long>> historyByClient;

    public RollingWindowPolicy(int requestCap, long windowMillis) {
        this.requestCap = requestCap;
        this.windowMillis = windowMillis;
        this.historyByClient = new ConcurrentHashMap<>();
    }

    @Override
    public boolean isPermitted(IncomingRequest incoming) {
        final String client = incoming.getClientId();
        final long arrival = incoming.getRequestedAt();

        Deque<Long> history = this.historyByClient.computeIfAbsent(
                client, key -> new ArrayDeque<>()
        );

        synchronized (history) {
            evictExpired(history, arrival);

            if (history.size() >= this.requestCap) {
                return false;
            }

            history.offerLast(arrival);
            return true;
        }
    }

    private void evictExpired(Deque<Long> history, long currentMoment) {
        long cutoff = currentMoment - this.windowMillis;
        while (!history.isEmpty() && history.peekFirst() <= cutoff) {
            history.pollFirst();
        }
    }
}
