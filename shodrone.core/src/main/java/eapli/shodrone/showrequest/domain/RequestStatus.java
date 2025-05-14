package eapli.shodrone.showrequest.domain;

/**
 * Represents the status of a ShowRequest.
 */
public enum RequestStatus {
    /**
     * The request has been created but not yet submitted for evaluation.
     */
    PENDING,

    /**
     * The request has been cancelled by the customer or CRM collaborator.
     */
    CANCELLED,

    /**
     * A proposal has been created based on this request.
     */
    PROPOSAL_CREATED,

    /**
     * The request was rejected (e.g., impossible to fulfill).
     */
    REJECTED
}