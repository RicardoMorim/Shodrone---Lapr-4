package eapli.shodrone.server.protocol.requests;

public abstract class ShodroneProtocolRequest {
    protected final String request;

    protected ShodroneProtocolRequest(String request) {
        this.request = request;
    }

    public abstract String execute();

    public boolean isGoodbye() {
        return false;
    }

    protected String buildServerError(String errorDescription) {
        return "SERVER_ERROR;" + errorDescription;
    }

    protected String buildBadRequest(String errorDescription) {
        return "BAD_REQUEST;" + errorDescription;
    }
}