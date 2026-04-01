package taskmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import taskmanagement.auth.Account;

@Repository
public interface AccountsRepository extends JpaRepository<Account,Long> {
    Account findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
}
