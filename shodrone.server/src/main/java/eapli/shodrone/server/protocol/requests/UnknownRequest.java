package eapli.shodrone.server.protocol.requests;

import lombok.Getter;

/**
 * The type Unknown request.
 */
@Getter
public class UnknownRequest extends ShodroneErrorRequest {

    /**
     * Instantiates a new Unknown request.
     *
     * @param request the request
     */
    public UnknownRequest(final String request) {
        super(request, "Unknown request type");
    }

    @Override
    protected String messageType() {
        return "UNKNOWN_REQUEST";
    }
}