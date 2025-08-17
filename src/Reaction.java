public class Reaction {
    private final User user;
    private final ReactionType type;

    public Reaction(User user, ReactionType type) {
        this.user = user;
        this.type = type;
    }

    public User getUser() {
        return user;
    }

    public ReactionType getType() {
        return type;
    }
}
