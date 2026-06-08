package ma.enset.ilyas.ouazzanitaybi.gestioncredits.security.repositories;

import ma.enset.ilyas.ouazzanitaybi.gestioncredits.security.entities.AppRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AppRoleRepository extends JpaRepository<AppRole, Long> {

    Optional<AppRole> findByRoleName(String roleName);
}
