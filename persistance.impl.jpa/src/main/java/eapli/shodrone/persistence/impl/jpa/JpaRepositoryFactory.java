
package eapli.shodrone.persistence.impl.jpa;


import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.infrastructure.authz.repositories.impl.jpa.JpaAutoTxUserRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventConsumptionRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventRecordRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.jpa.JpaAutoTxEventConsumptionRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.jpa.JpaAutoTxEventRecordRepository;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import eapli.shodrone.Application;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.customer.repositories.CustomerRepresentativeRepositoryInterface;
import eapli.shodrone.customer.repositories.SystemUserRepository;
import eapli.shodrone.drone.repositories.DroneInventory;
import eapli.shodrone.figure.repositories.FigureLibrary;
import eapli.shodrone.figurecategory.repositories.FigureCategoryRepository;
import eapli.shodrone.infrastructure.persistence.RepositoryFactory;
import eapli.shodrone.shodroneusermanagement.repositories.SignupRequestRepository;
import eapli.shodrone.show.repositories.ShowRepository;
import eapli.shodrone.showproposal.repositories.GeneratedProposalDocumentRepository;
import eapli.shodrone.showproposal.repositories.ShowProposalRepository;
import eapli.shodrone.showproposaltemplate.repositories.ProposalTemplateRepository;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;


/**
 * The repository factory for JPA repositories.
 * <p>
 * This is the concrete factory in the Abstract Factory (GoF) pattern
 * </p>
 */
public class JpaRepositoryFactory implements RepositoryFactory {

	@Override
	public UserRepository users(final TransactionalContext autoTx) {
		return new JpaAutoTxUserRepository(autoTx);
	}

	@Override
	public UserRepository users() {
		return new JpaAutoTxUserRepository(Application.settings().persistenceUnitName(),
				Application.settings().extendedPersistenceProperties());
	}


	@Override
	public JpaShodroneUserRepository shodroneUsers(final TransactionalContext autoTx) {
		return new JpaShodroneUserRepository(autoTx);
	}

	@Override
	public JpaShodroneUserRepository shodroneUsers() {
		return new JpaShodroneUserRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public SignupRequestRepository signupRequests(final TransactionalContext autoTx) {
		return new JpaSignupRequestRepository(autoTx);
	}

	@Override
	public SignupRequestRepository signupRequests() {
		return new JpaSignupRequestRepository(Application.settings().persistenceUnitName());
	}

	@Override
    public CustomerRepositoryInterface customers(final TransactionalContext autoTx) {
        return new JpaCustomerRepository(autoTx);
    }

    @Override
    public CustomerRepositoryInterface customers() {
        return new JpaCustomerRepository(Application.settings().persistenceUnitName());
    }

    @Override
    public CustomerRepresentativeRepositoryInterface customerRepresentatives(final TransactionalContext autoTx) {
         return new JpaCustomerRepresentativeRepository(autoTx);
    }

    @Override
    public CustomerRepresentativeRepositoryInterface customerRepresentatives() {
        return new JpaCustomerRepresentativeRepository(Application.settings().persistenceUnitName());
    }

	@Override
	public ShowRequestRepository showRequests(final TransactionalContext autoTx) {
		return new JpaShowRequestRepository(autoTx);
	}

	@Override
	public ShowRequestRepository showRequests() {
		return new JpaShowRequestRepository(Application.settings().persistenceUnitName());
	}


	@Override
	public TransactionalContext newTransactionalContext() {
		return JpaAutoTxRepository.buildTransactionalContext(Application.settings().persistenceUnitName(),
				Application.settings().extendedPersistenceProperties());
	}


	@Override
	public EventConsumptionRepository eventConsumption() {
		return new JpaAutoTxEventConsumptionRepository(Application.settings().persistenceUnitName(),
				Application.settings().extendedPersistenceProperties());
	}

	@Override
	public EventRecordRepository eventRecord() {
		return new JpaAutoTxEventRecordRepository(Application.settings().persistenceUnitName(),
				Application.settings().extendedPersistenceProperties());
	}

	@Override
	public ShowProposalRepository showProposals(TransactionalContext autoTx) {
		return new JpaShowProposalRepository(autoTx);
	}

	@Override
	public ShowProposalRepository showProposals() {
		return new JpaShowProposalRepository(Application.settings().persistenceUnitName());
	}

	// Add new methods for FigureLibrary
	@Override
	public FigureLibrary figures(final TransactionalContext autoTx) {
		return new JpaFigureLibrary(autoTx);
	}

	@Override
	public FigureLibrary figures() {
		return new JpaFigureLibrary(Application.settings().persistenceUnitName());
	}

	@Override
	public FigureCategoryRepository figureCategories(final TransactionalContext autoTx) {
		return new JpaFigureCategoryRepository(autoTx);
	}

	@Override
	public FigureCategoryRepository figureCategories() {
		return new JpaFigureCategoryRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public ProposalTemplateRepository proposalTemplates(final TransactionalContext autoTx) {
		return new JpaProposalTemplateRepositoryImpl(autoTx);
	}

	@Override
	public ProposalTemplateRepository proposalTemplates() {
		return new JpaProposalTemplateRepositoryImpl(Application.settings().persistenceUnitName());
	}

	@Override
	public ShowRepository show(final TransactionalContext autoTx) {
		return new JpaShowRepository(autoTx);
	}

	@Override
	public ShowRepository show() {
		return new JpaShowRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public DroneInventory drone(final TransactionalContext autoTx) {
		return new JpaDroneInventory(autoTx);
	}

	@Override
	public DroneInventory drone() {
		return new JpaDroneInventory(Application.settings().persistenceUnitName());
	}


	@Override
	public SystemUserRepository systemUsers(final TransactionalContext autoTx) {
		return new JpaSystemUserRepository(autoTx);
	}

	@Override
	public SystemUserRepository systemUsers() {
		return new JpaSystemUserRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public GeneratedProposalDocumentRepository generatedProposalDocuments(TransactionalContext autoTx) {
		return new JpaGeneratedProposalDocumentRepository(autoTx);
	}

	@Override
	public GeneratedProposalDocumentRepository generatedProposalDocuments() {
		return new JpaGeneratedProposalDocumentRepository(Application.settings().persistenceUnitName());
	}
}
