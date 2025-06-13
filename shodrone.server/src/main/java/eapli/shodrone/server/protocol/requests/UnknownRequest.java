package eapli.shodrone.server.protocol.requests;

import lombok.Getter;

@Getter
public class UnknownRequest extends ShodroneErrorRequest {

    public UnknownRequest(final String request) {
        super(request, "Unknown request type");
    }

    @Override
    protected String messageType() {
        return "UNKNOWN_REQUEST";
    }
}