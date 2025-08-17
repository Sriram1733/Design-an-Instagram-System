public class Main {
    public static void main(String[] args) {
        System.out.println("Design an Instagram!!");

        // Create User
        User sri = new User(1, "Sri");
        User ram = new User(2, "Ram");
        User saran = new User(3, "Saran");

        // Follow the User
        sri.follow(ram);
        sri.follow(saran);
        saran.follow(ram);

        // Add Post to get all the followers
        Post p1 = ram.addPost("This is my first post!!");

        // add reaction to the message
        p1.addReaction(sri, ReactionType.LOVE);

        // send message to the particular user one - to - one message
        ram.sendMessage(saran, "Hi!! How are you Buddy..");

        // how many people are reacted to the particular post
        System.out.println("----------------------Post Reacted-------------------------");
        for(Reaction reaction : p1.getReactions()) {
            System.out.println(reaction.getUser().getName()
                    + " has reacted the post " + reaction.getType());
        }
    }
}