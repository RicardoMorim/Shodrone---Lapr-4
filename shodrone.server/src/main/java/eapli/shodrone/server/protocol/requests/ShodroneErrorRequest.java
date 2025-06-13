package eapli.shodrone.server.protocol.requests;

import lombok.Getter;

@Getter
public abstract class ShodroneErrorRequest extends ShodroneProtocolRequest {

    private final String errorDescription;

    protected ShodroneErrorRequest(final String request, final String errorDescription) {
        super(request);
        this.errorDescription = errorDescription;
    }

    protected ShodroneErrorRequest(final String request) {
        this(request, null);
    }

    @Override
    public String execute() {
        return buildResponse();
    }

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

    protected abstract String messageType();
}