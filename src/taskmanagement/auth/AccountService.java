package taskmanagement.auth;

import org.springframework.stereotype.Service;
import taskmanagement.auth.EmailAlreadyInUseException;
import taskmanagement.repositories.AccountsRepository;

@Service
public class AccountService {
    AccountsRepository accountsRepository;

    public AccountService(AccountsRepository accountsRepository) {
        this.accountsRepository = accountsRepository;
    }

    public boolean save(Account account) {
        if (!accountsRepository.existsByEmailIgnoreCase(account.getEmail())) {
            accountsRepository.saveAndFlush(account);
            return true;
        } else {
            throw new EmailAlreadyInUseException();
        }
    }

    public boolean checkEmail(String email) {
        return accountsRepository.existsByEmailIgnoreCase(email);
    }

    public TokenDTO login(String email, String password) {
        return new TokenDTO(accountsRepository.findByEmailIgnoreCase(email).getPassword());
    }
}
