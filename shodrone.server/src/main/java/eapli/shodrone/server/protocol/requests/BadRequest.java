package eapli.shodrone.server.protocol.requests;


public class BadRequest extends ShodroneErrorRequest {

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