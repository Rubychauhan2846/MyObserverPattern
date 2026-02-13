import observerClass.User;
import util.Post;
import observerClass.LoggingService;
import observerClass.NotificationService;

public class App {
    public static void main(String[] args) throws Exception {
        User alice = new User("Alice");
        User bob = new User("Bob");
        User charlie = new User("Charlie");
        
        NotificationService notificationService = new NotificationService();
        LoggingService loggingService = new LoggingService();
        
        alice.addObserver(notificationService);
        alice.addObserver(loggingService);
        
        // Following users
        bob.follow(alice);
        charlie.follow(alice);
        
        // Alice posts something
        alice.createPost("Hello, world!");
        
        // Checking notifications
        System.out.println("Bob's Notifications: " + bob.getNotifications());
        System.out.println("Charlie's Notifications: " + charlie.getNotifications());
        
        // Checking Bob's newsfeed
        System.out.println("Bob's NewsFeed:");
        for (Post post : bob.getNewsFeed()) {
            System.out.println(post.getContent());
        }
        
        // Checking Notification Service logs
        System.out.println("System Notifications: " + notificationService.getAllNotifications());
    }
}
