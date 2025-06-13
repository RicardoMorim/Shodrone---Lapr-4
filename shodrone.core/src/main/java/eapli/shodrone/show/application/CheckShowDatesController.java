package eapli.shodrone.show.application;

import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.shodrone.customer.domain.CustomerRepresentative;
import eapli.shodrone.customer.domain.RepresentativeEmail;
import eapli.shodrone.customer.domain.VATNumber;
import eapli.shodrone.customer.repositories.CustomerRepresentativeRepositoryInterface;
import eapli.shodrone.customer.repositories.SystemUserRepository;
import eapli.shodrone.infrastructure.persistence.PersistenceContext;
import eapli.shodrone.show.domain.Show;
import eapli.shodrone.show.domain.dto.ShowDTO;
import eapli.shodrone.show.domain.dto.ShowDTOMapper;
import eapli.shodrone.show.repositories.ShowRepository;

import java.util.Collections;
import java.util.List;

public class CheckShowDatesController {
    private final ShowRepository showRepository;
    private final CustomerRepresentativeRepositoryInterface repRepository;
    private final SystemUserRepository userRepository;
    private final ShowDTOMapper mapper = new ShowDTOMapper();

    public CheckShowDatesController() {
        this.showRepository = PersistenceContext.repositories().show();
        this.repRepository = PersistenceContext.repositories().customerRepresentatives();
        this.userRepository = PersistenceContext.repositories().systemUsers();
    }

    public List<ShowDTO> checkShowDates(String customerUsername) {
        var userOpt = userRepository.findByUsername(Username.valueOf(customerUsername));
        if (userOpt.isEmpty()) return Collections.emptyList();
        SystemUser user = userOpt.get();

        var repOpt = repRepository.findByEmail(RepresentativeEmail.valueOf(user.email()));
        if (repOpt.isEmpty()) return Collections.emptyList();
        CustomerRepresentative rep = repOpt.get();

        VATNumber vatNumber = rep.getCustomer().getVatNumber();
        Iterable<Show> iterable = showRepository.findByCustomerVat(vatNumber);
        return mapper.toDTOList(iterable);
    }
}