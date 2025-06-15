package eapli.shodrone.server.protocol.requests;

/**
 * The type Shodrone protocol request.
 */
public abstract class ShodroneProtocolRequest {
    /**
     * The Request.
     */
    protected final String request;

    /**
     * Instantiates a new Shodrone protocol request.
     *
     * @param request the request
     */
    protected ShodroneProtocolRequest(String request) {
        this.request = request;
    }

    /**
     * Execute string.
     *
     * @return the string
     */
    public abstract String execute();

    /**
     * Is goodbye boolean.
     *
     * @return the boolean
     */
    public boolean isGoodbye() {
        return false;
    }

    /**
     * Build server error string.
     *
     * @param errorDescription the error description
     * @return the string
     */
    protected String buildServerError(String errorDescription) {
        return "SERVER_ERROR;" + errorDescription;
    }

    /**
     * Build bad request string.
     *
     * @param errorDescription the error description
     * @return the string
     */
    protected String buildBadRequest(String errorDescription) {
        return "BAD_REQUEST;" + errorDescription;
    }
}