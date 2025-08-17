import java.util.ArrayList;
import java.util.List;

public class Post {
    private final User author;
    private final String content;
    private final List<Reaction> reactions;

    public Post(User author, String content) {
        this.author = author;
        this.content = content;
        this.reactions = new ArrayList<>();
    }

    public void addReaction(User user, ReactionType type) {
        reactions.add(new Reaction(user, type));
    }

    public User getAuthor() {
        return author;
    }

    public String getContent() {
        return content;
    }

    public List<Reaction> getReactions() {
        return reactions;
    }
}
