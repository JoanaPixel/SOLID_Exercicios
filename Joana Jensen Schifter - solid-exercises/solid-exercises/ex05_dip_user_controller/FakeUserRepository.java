class FakeUserRepository implements UserRepository {
    public void save(User u) {
        System.out.println("Fake save of " + u.getEmail());
    }
}

class FakeEmailService implements EmailService {
    public void sendWelcome(String email) {
        System.out.println("Fake welcome email to " + email);
    }
}

