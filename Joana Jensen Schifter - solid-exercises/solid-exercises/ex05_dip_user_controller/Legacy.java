// ==== Domínio / Contratos ====

class User {
    private final String email;

    public User(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}

interface UserRepository {
    void save(User u);
}

interface EmailService {
    void sendWelcome(String email);
}

// ==== Camada de Aplicação (Controller depende só de abstrações) ====

class UserController {
    private final UserRepository repo;
    private final EmailService email;

    // Injeção de dependências (pode ser manual ou via framework DI)
    public UserController(UserRepository repo, EmailService email) {
        this.repo = repo;
        this.email = email;
    }

    public void register(User u) {
        repo.save(u);
        email.sendWelcome(u.getEmail());
    }
}

// ==== Infraestrutura ====

class MySqlUserRepository implements UserRepository {
    public void save(User u) {
        // JDBC real aqui
        System.out.println("Saving user " + u.getEmail() + " to MySQL");
    }
}

class SmtpEmailService implements EmailService {
    public void sendWelcome(String email) {
        // SMTP real aqui
        System.out.println("Sending welcome to " + email);
    }
}

