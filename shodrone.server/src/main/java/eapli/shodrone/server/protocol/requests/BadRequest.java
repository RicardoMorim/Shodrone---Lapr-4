package eapli.shodrone.server.protocol.requests;


/**
 * The type Bad request.
 */
public class BadRequest extends ShodroneErrorRequest {

    /**
     * Instantiates a new Bad request.
     *
     * @param request          the request
     * @param errorDescription the error description
     */
    public BadRequest(final String request, final String errorDescription) {
        super(request, errorDescription);
    }

    @Override
    protected String messageType() {
        return "ERROR_IN_REQUEST";
    }

    @Override
    public String execute() {
        return messageType() + ": " + getErrorDescription();
    }
}