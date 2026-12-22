package ch.sbb.tafy.quote.v8.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("roleRepositoryV8")
public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    List<RoleEntity> findByUsername(String username);
    Optional<RoleEntity> findByUsernameAndAuthority(String username, String authority);
    boolean existsByUsernameAndAuthority(String username, String authority);
}

