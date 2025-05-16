package eapli.shodrone.infrastructure.persistence;


import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventConsumptionRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventRecordRepository;
import eapli.shodrone.customer.repositories.CustomerRepositoryInterface;
import eapli.shodrone.customer.repositories.CustomerRepresentativeRepositoryInterface;

import eapli.shodrone.figure.repositories.FigureRepository;
import eapli.shodrone.figurecategory.repositories.FigureCategoryRepository;
import eapli.shodrone.shodroneusermanagement.repositories.ShodroneUserRepository;
import eapli.shodrone.shodroneusermanagement.repositories.SignupRequestRepository;
import eapli.shodrone.showProposal.repositories.ShowProposalRepository;
import eapli.shodrone.showrequest.repositories.ShowRequestRepository;

/**
 * The interface for the repository factory of eCafeteria.
 * <p>
 * This is the Abstract Factory in the Abstract Factory (GoF) pattern. Each of
 * the return types is an Abstract Product. For instance,
 * {@link eapli.ecafeteria.integration.dishes.import_.repositories.DishImporterPluginRepository.DishRepository
 * DishRepository} is an Abstract Product while
 * {@link eapli.ecafeteria.persistence.impl.jpa.JpaDishRepository
 * JpaDishRepository} is a Concrete Product.
 * </p>
 *
 * @author Paulo Gandra Sousa
 */
public interface RepositoryFactory {

	/**
	 * Factory method to create a transactional context to use in the repositories
	 *
	 * @return
	 */
	TransactionalContext newTransactionalContext();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	UserRepository users(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	UserRepository users();


	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	ShodroneUserRepository shodroneUsers(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	ShodroneUserRepository shodroneUsers();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	SignupRequestRepository signupRequests(TransactionalContext autoTx);

    /**
     * repository for Customers
     *
     * @param autoTx the transactional context to enrol
     * @return CustomerRepositoryInterface
     */
    CustomerRepositoryInterface customers(TransactionalContext autoTx);

    /**
     * repository for Customers
     * @return CustomerRepositoryInterface
     */
    CustomerRepositoryInterface customers();

     /**
     * repository for CustomerRepresentatives
     *
     * @param autoTx the transactional context to enrol
     * @return CustomerRepresentativeRepositoryInterface
     */
    CustomerRepresentativeRepositoryInterface customerRepresentatives(TransactionalContext autoTx);

    /**
     * repository for CustomerRepresentatives
     * @return CustomerRepresentativeRepositoryInterface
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
	 * @return
	 */
	SignupRequestRepository signupRequests();

	EventConsumptionRepository eventConsumption();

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
	 * @return FigureRepository instance
	 */
	FigureRepository figures(TransactionalContext autoTx);

	/**
	 * Repository for Figures (auto-transaction mode).
	 *
	 * @return FigureRepository instance
	 */
	FigureRepository figures();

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

}
