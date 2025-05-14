package eapli.shodrone.showrequest.application;

import eapli.framework.domain.repositories.ConcurrencyException;
import eapli.framework.domain.repositories.IntegrityViolationException;
import eapli.shodrone.showrequest.domain.ShowRequest;

import java.time.LocalDateTime; // Assuming Time VO uses LocalDateTime

/**
 * Controller interface for the use case "Register Show Request".
 * Defines the contract for registering new show requests.
 */
public interface RegisterShowRequestController {

    /**
     * Registers a new show request for a given customer.
     * This method orchestrates the creation process, including validation,
     * customer lookup, aggregate creation, and persistence.
     *
     * @param customerVat The VAT number string of the customer making the request.
     * @param placeStreet Street details for the show location.
     * @param placeCity City for the show location.
     * @param placeZipCode Zip code for the show location.== Register New Show Request ==
     * Customer VAT Number:
     * PT500111222
     * -- Place Details --
     * Street:
     * Apulia
     * City:
     * Esposende
     * Zip Code:
     * 1234-111
     * Country:
     * Portugal
     * Requested Show Date and Time (YYYY-MM-DD HH:MM):
     * 2025-10-28 20:00
     * Requested Drone Count:
     * 100
     * Requested Duration (minutes):
     * 30
     * Show Description:
     * YEAHHHHHHHH
     * Exclusivity Requirements (leave blank if none):
     *
     * 15:25:39.548 [main] ERROR eapli.shodrone.showrequest.application.RegisterShowRequestControllerImpl -- Unexpected error during show request registration.
     * org.hibernate.id.IdentifierGenerationException: Null id generated for entity 'eapli.shodrone.showrequest.domain.ShowRequest'
     * 	at org.hibernate.event.internal.AbstractSaveEventListener.generateId(AbstractSaveEventListener.java:155)
     * 	at org.hibernate.event.internal.AbstractSaveEventListener.saveWithGeneratedId(AbstractSaveEventListener.java:124)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.saveTransientEntity(DefaultMergeEventListener.java:378)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.entityIsTransient(DefaultMergeEventListener.java:298)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.merge(DefaultMergeEventListener.java:211)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.doMerge(DefaultMergeEventListener.java:146)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.onMerge(DefaultMergeEventListener.java:130)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.onMerge(DefaultMergeEventListener.java:84)
     * 	at org.hibernate.event.service.internal.EventListenerGroupImpl.fireEventOnEachListener(EventListenerGroupImpl.java:127)
     * 	at org.hibernate.internal.SessionImpl.fireMerge(SessionImpl.java:847)
     * 	at org.hibernate.internal.SessionImpl.merge(SessionImpl.java:833)
     * 	at eapli.framework.infrastructure.repositories.impl.jpa.JpaBaseRepository.save(JpaBaseRepository.java:305)
     * 	at eapli.framework.infrastructure.repositories.impl.jpa.JpaTransactionalRepository.save(JpaTransactionalRepository.java:230)
     * 	at eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository.save(JpaAutoTxRepository.java:187)
     * 	at eapli.shodrone.persistence.impl.jpa.JpaShowRequestRepository.save(JpaShowRequestRepository.java:86)
     * 	at eapli.shodrone.showrequest.application.RegisterShowRequestControllerImpl.registerShowRequest(RegisterShowRequestControllerImpl.java:79)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.RegisterShowRequestUI.doShow(RegisterShowRequestUI.java:59)
     * 	at eapli.framework.presentation.console.AbstractUI.show(AbstractUI.java:69)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.RegisterShowRequestAction.execute(RegisterShowRequestAction.java:20)
     * 	at eapli.framework.actions.menu.MenuItem$ActionableMenuItem.select(MenuItem.java:65)
     * 	at eapli.framework.presentation.console.menu.MenuRenderer.render(MenuRenderer.java:61)
     * 	at eapli.framework.presentation.console.menu.MenuRenderer.doRenderSubmenu(MenuRenderer.java:75)
     * 	at java.base/java.util.Optional.map(Optional.java:260)
     * 	at eapli.framework.presentation.console.menu.MenuRenderer.render(MenuRenderer.java:59)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.presentation.MainMenu.doShow(MainMenu.java:69)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.presentation.MainMenu.show(MainMenu.java:57)
     * 	at eapli.framework.presentation.console.AbstractUI.mainLoop(AbstractUI.java:58)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.ShodroneBackoffice.doMain(ShodroneBackoffice.java:46)
     * 	at eapli.shodrone.app.common.console.ShodroneBaseApplication.run(ShodroneBaseApplication.java:37)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.ShodroneBackoffice.main(ShodroneBackoffice.java:36)
     *
     * ERROR: Operation cannot be completed - An unexpected error occurred during registration.
     * 15:25:39.552 [main] ERROR eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.RegisterShowRequestUI -- State error during show request registration UI.
     * java.lang.IllegalStateException: An unexpected error occurred during registration.
     * 	at eapli.shodrone.showrequest.application.RegisterShowRequestControllerImpl.registerShowRequest(RegisterShowRequestControllerImpl.java:95)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.RegisterShowRequestUI.doShow(RegisterShowRequestUI.java:59)
     * 	at eapli.framework.presentation.console.AbstractUI.show(AbstractUI.java:69)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.presentation.showrequest.RegisterShowRequestAction.execute(RegisterShowRequestAction.java:20)
     * 	at eapli.framework.actions.menu.MenuItem$ActionableMenuItem.select(MenuItem.java:65)
     * 	at eapli.framework.presentation.console.menu.MenuRenderer.render(MenuRenderer.java:61)
     * 	at eapli.framework.presentation.console.menu.MenuRenderer.doRenderSubmenu(MenuRenderer.java:75)
     * 	at java.base/java.util.Optional.map(Optional.java:260)
     * 	at eapli.framework.presentation.console.menu.MenuRenderer.render(MenuRenderer.java:59)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.presentation.MainMenu.doShow(MainMenu.java:69)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.presentation.MainMenu.show(MainMenu.java:57)
     * 	at eapli.framework.presentation.console.AbstractUI.mainLoop(AbstractUI.java:58)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.ShodroneBackoffice.doMain(ShodroneBackoffice.java:46)
     * 	at eapli.shodrone.app.common.console.ShodroneBaseApplication.run(ShodroneBaseApplication.java:37)
     * 	at eapli.backoffice.shodrone.app.backoffice.console.ShodroneBackoffice.main(ShodroneBackoffice.java:36)
     * Caused by: org.hibernate.id.IdentifierGenerationException: Null id generated for entity 'eapli.shodrone.showrequest.domain.ShowRequest'
     * 	at org.hibernate.event.internal.AbstractSaveEventListener.generateId(AbstractSaveEventListener.java:155)
     * 	at org.hibernate.event.internal.AbstractSaveEventListener.saveWithGeneratedId(AbstractSaveEventListener.java:124)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.saveTransientEntity(DefaultMergeEventListener.java:378)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.entityIsTransient(DefaultMergeEventListener.java:298)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.merge(DefaultMergeEventListener.java:211)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.doMerge(DefaultMergeEventListener.java:146)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.onMerge(DefaultMergeEventListener.java:130)
     * 	at org.hibernate.event.internal.DefaultMergeEventListener.onMerge(DefaultMergeEventListener.java:84)
     * 	at org.hibernate.event.service.internal.EventListenerGroupImpl.fireEventOnEachListener(EventListenerGroupImpl.java:127)
     * 	at org.hibernate.internal.SessionImpl.fireMerge(SessionImpl.java:847)
     * 	at org.hibernate.internal.SessionImpl.merge(SessionImpl.java:833)
     * 	at eapli.framework.infrastructure.repositories.impl.jpa.JpaBaseRepository.save(JpaBaseRepository.java:305)
     * 	at eapli.framework.infrastructure.repositories.impl.jpa.JpaTransactionalRepository.save(JpaTransactionalRepository.java:230)
     * 	at eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository.save(JpaAutoTxRepository.java:187)
     * 	at eapli.shodrone.persistence.impl.jpa.JpaShowRequestRepository.save(JpaShowRequestRepository.java:86)
     * 	at eapli.shodrone.showrequest.application.RegisterShowRequestControllerImpl.registerShowRequest(RegisterShowRequestControllerImpl.java:79)
     * 	... 14 common frames omitted
     * +==============================================================================+
     * @param placeCountry Country for the show location.
     * @param showDateTime The requested date and time for the show.
     * @param requestedDroneCount The number of drones requested.
     * @param durationMinutes The requested duration of the show in minutes.
     * @param showDescription A textual description of the desired show.
     * @param exclusivityRequirements Any specific exclusivity requirements.
     *
     * @return The newly created and persisted ShowRequest aggregate.
     *
     * @throws IllegalArgumentException if any input data is invalid (e.g., customer not found,
     *                                  invalid date format, negative drone count, VO validation fails).
     * @throws IntegrityViolationException if a database constraint is violated during persistence
     *                                     (e.g., unique key conflict, though unlikely for basic creation).
     * @throws ConcurrencyException if the data was modified concurrently by another operation
     *                              (relevant if using optimistic locking).
     * @throws IllegalStateException if the current user is not authorized to perform this action,
     *                               or if an unexpected application state error occurs.
     */
    ShowRequest registerShowRequest(
            String customerVat,
            String placeStreet,
            String placeCity,
            String placeZipCode,
            String placeCountry,
            LocalDateTime showDateTime, // Use specific type if Time VO uses it
            int requestedDroneCount,   // Use specific type
            int durationMinutes,       // Use specific type
            String showDescription,
            String exclusivityRequirements
    ) throws IllegalArgumentException, IntegrityViolationException, ConcurrencyException, IllegalStateException;

    // Potentially add methods later if needed for supporting UI actions, e.g.:
    // Iterable<Customer> listCustomers(); // To allow selection instead of typing VAT
}