package wizard.Registration.repository;

import wizard.Registration.model.RolesMapping;
import wizard.Registration.model.RolesMappingId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolesMappingRepository extends JpaRepository<RolesMapping, RolesMappingId> {
}
