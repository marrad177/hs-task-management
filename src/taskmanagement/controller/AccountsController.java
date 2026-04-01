package taskmanagement.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import taskmanagement.auth.*;

@RestController
@Validated
public class AccountsController {
    private final taskmanagement.auth.AccountService accountService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AccountsController(AccountService accountService, PasswordEncoder passwordEncoder, JwtUtil jwtUtil, AuthenticationManager authenticationManager) {
        this.accountService = accountService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/api/accounts")
    @ResponseBody
    public ResponseEntity<String> registerAccount(@Valid @RequestBody SignupRequest signupRequest) {
        Account account = new Account();
        account.setEmail(signupRequest.getEmail());
        account.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        if(accountService.save(account)) {
            return ResponseEntity.ok().build();
        }
        throw new EmailAlreadyInUseException();
    }

    @PostMapping("/api/auth/token")
    @ResponseBody
    public ResponseEntity<TokenDTO> signup(@AuthenticationPrincipal UserDetails details) {
        return ResponseEntity.ok(new TokenDTO(jwtUtil.generateToken(details.getUsername())));
    }
}
