import java.util.ArrayList;
import java.util.List;

public class User {
    private final int id;
    private final String name;
    private final List<User> followers;
    private final List<User> following;
    private final List<Post> posts;
    private final List<Message> messages;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.followers = new ArrayList<>();
        this.following = new ArrayList<>();
        this.posts = new ArrayList<>();
        this.messages = new ArrayList<>();
    }

    public void follow(User user) {
        if(user == null || user == this) return;

        this.following.add(user);
        user.followers.add(this);
    }

    public void unFollow(User user) {
        if(user == null || user == this) return;

        this.following.remove(user);
        user.followers.remove(this);
    }

    public Post addPost(String content) {
        Post post = new Post(this, content);
        posts.add(post);
        notifyFollowers(post);
        return post;
    }

    public void notifyFollowers(Post post) {
        System.out.println("---------------------Post received by all the followers-----------------------------");
        for(User follower : followers) {
            System.out.println(follower.getName() + " has received the post: " + post.getContent());
        }
    }

    public void sendMessage(User receiver, String content) {
        Message message = new Message(this, receiver, content);
        receiver.receiveMessage(message);
    }

    public void receiveMessage(Message message) {
        System.out.println("-----------------------One - to - One messaging---------------------------");
        System.out.println(message.getSender().getName() + " has sent the message " +
                message.getReceiver().getName() + " has received the message\n" + message.getContent());
        messages.add(message);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<User> getFollowers() {
        return followers;
    }

    public List<User> getFollowing() {
        return following;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public List<Message> getMessages() {
        return messages;
    }
}
