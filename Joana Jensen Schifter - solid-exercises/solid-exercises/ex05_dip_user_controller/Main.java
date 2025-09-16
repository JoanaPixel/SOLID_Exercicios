
public class Main {
    public static void main(String[] args) {
        UserRepository repo = new MySqlUserRepository();
        EmailService email = new SmtpEmailService();

        UserController controller = new UserController(repo, email);
        controller.register(new User("joaninha@example.com"));
    }
}