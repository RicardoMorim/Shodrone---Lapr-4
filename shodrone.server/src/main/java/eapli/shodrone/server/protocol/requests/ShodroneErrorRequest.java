package eapli.shodrone.server.protocol.requests;

import lombok.Getter;

/**
 * The type Shodrone error request.
 */
@Getter
public abstract class ShodroneErrorRequest extends ShodroneProtocolRequest {

    private final String errorDescription;

    /**
     * Instantiates a new Shodrone error request.
     *
     * @param request          the request
     * @param errorDescription the error description
     */
    protected ShodroneErrorRequest(final String request, final String errorDescription) {
        super(request);
        this.errorDescription = errorDescription;
    }

    /**
     * Instantiates a new Shodrone error request.
     *
     * @param request the request
     */
    protected ShodroneErrorRequest(final String request) {
        this(request, null);
    }

    @Override
    public String execute() {
        return buildResponse();
    }

    /**
     * Build response string.
     *
     * @return the string
     */
    protected String buildResponse() {
        StringBuilder sb = new StringBuilder();
        sb.append(messageType());
        if (request != null) {
            sb.append(";request=").append(request);
        }
        if (errorDescription != null) {
            sb.append(";error=").append(errorDescription);
        }
        return sb.toString();
    }

    /**
     * Message type string.
     *
     * @return the string
     */
    protected abstract String messageType();
}