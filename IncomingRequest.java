public class IncomingRequest {

    private final String clientId;
    private final String apiKey;
    private final String sourceIp;
    private final long requestedAt;

    public IncomingRequest(String clientId, String apiKey, String sourceIp, long requestedAt) {
        this.clientId = clientId;
        this.apiKey = apiKey;
        this.sourceIp = sourceIp;
        this.requestedAt = requestedAt;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getApiKey() {
        return this.apiKey;
    }

    public String getSourceIp() {
        return this.sourceIp;
    }

    public long getRequestedAt() {
        return this.requestedAt;
    }
}
