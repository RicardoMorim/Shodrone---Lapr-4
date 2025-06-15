package eapli.shodrone.infrastructure.persistence;


import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventConsumptionRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventRecordRepository;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.customer.repositories.CustomerRepresentativeRepositoryInterface;
import eapli.shodrone.customer.repositories.SystemUserRepository;
import eapli.shodrone.drone.repositories.DroneInventory;
import eapli.shodrone.figure.repositories.FigureLibrary;
import eapli.shodrone.figurecategory.repositories.FigureCategoryRepository;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.shodroneusermanagement.repositories.SignupRequestRepository;
import eapli.shodrone.show.repositories.ShowRepository;
import eapli.shodrone.showproposal.repositories.GeneratedProposalDocumentRepository;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.showproposaltemplate.repositories.ProposalTemplateRepository;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;

/**
 * The interface for the repository factory of eCafeteria.
 * <p>
 * This is the Abstract Factory in the Abstract Factory (GoF) pattern. Each of
 * the return types is an Abstract Product.
 * </p>
 *
 * @author Paulo Gandra Sousa
 */
public interface RepositoryFactory {

    /**
     * Factory method to create a transactional context to use in the repositories
     *
     * @return transactional context
     */
    TransactionalContext newTransactionalContext();

    /**
     * Users user repository.
     *
     * @param autoTx the transactional context to enroll
     * @return user repository
     */
    UserRepository users(TransactionalContext autoTx);

    /**
     * repository will be created in auto transaction mode
     *
     * @return user repository
     */
    UserRepository users();


    /**
     * Shodrone users shodrone user repository.
     *
     * @param autoTx the transactional context to enroll
     * @return shodrone user repository
     */
    ShodroneUserRepository shodroneUsers(TransactionalContext autoTx);

    /**
     * repository will be created in auto transaction mode
     *
     * @return shodrone user repository
     */
    ShodroneUserRepository shodroneUsers();

    /**
     * Signup requests signup request repository.
     *
     * @param autoTx the transactional context to enroll
     * @return signup request repository
     */
    SignupRequestRepository signupRequests(TransactionalContext autoTx);

    /**
     * repository for Customers
     *
     * @param autoTx the transactional context to enrol
     * @return CustomerRepositoryInterface customer repository interface
     */
    CustomerRepositoryInterface customers(TransactionalContext autoTx);

    /**
     * repository for Customers
     *
     * @return CustomerRepositoryInterface customer repository interface
     */
    CustomerRepositoryInterface customers();

    /**
     * repository for CustomerRepresentatives
     *
     * @param autoTx the transactional context to enrol
     * @return CustomerRepresentativeRepositoryInterface customer representative repository interface
     */
    CustomerRepresentativeRepositoryInterface customerRepresentatives(TransactionalContext autoTx);

    /**
     * repository for CustomerRepresentatives
     *
     * @return CustomerRepresentativeRepositoryInterface customer representative repository interface
     */
    CustomerRepresentativeRepositoryInterface customerRepresentatives();

    /**
     * Repository for ShowRequests.
     *
     * @param autoTx the transactional context to enroll
     * @return ShowRequestRepository instance
     */
    ShowRequestRepository showRequests(TransactionalContext autoTx);

    /**
     * Repository for ShowRequests (auto-transaction mode).
     *
     * @return ShowRequestRepository instance
     */
    ShowRequestRepository showRequests();

    /**
     * repository will be created in auto transaction mode
     *
     * @return signup request repository
     */
    SignupRequestRepository signupRequests();

    /**
     * Event consumption event consumption repository.
     *
     * @return the event consumption repository
     */
    EventConsumptionRepository eventConsumption();

    /**
     * Event record event record repository.
     *
     * @return the event record repository
     */
    EventRecordRepository eventRecord();


    /**
     * Repository for ShowProposals.
     *
     * @param autoTx the transactional context to enroll
     * @return ShowProposalRepository instance
     */
    ShowProposalRepository showProposals(TransactionalContext autoTx);

    /**
     * Repository for ShowProposals (auto-transaction mode).
     *
     * @return ShowProposalRepository instance
     */
    ShowProposalRepository showProposals();

    /**
     * Repository for Figures.
     *
     * @param autoTx the transactional context to enroll
     * @return FigureLibrary instance
     */
    FigureLibrary figures(TransactionalContext autoTx);

    /**
     * Repository for Figures (auto-transaction mode).
     *
     * @return FigureLibrary instance
     */
    FigureLibrary figures();

    /**
     * Repository for Figure Categories.
     *
     * @param autoTx the transactional context to enroll
     * @return FigureCategoryRepository instance
     */
    FigureCategoryRepository figureCategories(TransactionalContext autoTx);

    /**
     * Repository for Figure Categories (auto-transaction mode).
     *
     * @return FigureCategoryRepository instance
     */
    FigureCategoryRepository figureCategories();


    /**
     * Repository for ProposalTemplates.
     *
     * @param autoTx the transactional context to enroll
     * @return ProposalTemplateRepository instance
     */
    ProposalTemplateRepository proposalTemplates(TransactionalContext autoTx);

    /**
     * Repository for ProposalTemplates (auto-transaction mode).
     *
     * @return ProposalTemplateRepository instance
     */
    ProposalTemplateRepository proposalTemplates();


    /**
     * Show show repository.
     *
     * @param autoTx the auto tx
     * @return the show repository
     */
    ShowRepository show(TransactionalContext autoTx);

    /**
     * Repository for Shows (auto-transaction mode).
     *
     * @return ShowRepository instance
     */
    ShowRepository show();


    /**
     * Drone drone inventory.
     *
     * @param autoTx the auto tx
     * @return the drone inventory
     */
    DroneInventory drone(TransactionalContext autoTx);

    /**
     * Repository for Drones (auto-transaction mode).
     *
     * @return DroneInventory instance
     */
    DroneInventory drone();

    /**
     * System users system user repository.
     *
     * @param autoTx the auto tx
     * @return the system user repository
     */
    SystemUserRepository systemUsers(TransactionalContext autoTx);

    /**
     * Repository for SystemUsers (auto-transaction mode).
     *
     * @return SystemUserRepository instance
     */
    SystemUserRepository systemUsers();


    /**
     * Repository for Generated Proposal Documents.
     *
     * @param autoTx the auto tx
     * @return the generated proposal document repository
     */
    GeneratedProposalDocumentRepository generatedProposalDocuments(TransactionalContext autoTx);

    /**
     * Generated proposal documents generated proposal document repository.
     *
     * @return the generated proposal document repository
     */
    GeneratedProposalDocumentRepository generatedProposalDocuments();
}

