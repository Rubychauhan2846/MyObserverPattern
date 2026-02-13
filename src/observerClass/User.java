package observerClass;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import Interface.Observer;
import Interface.Subject;
import util.Post;

public class User implements Subject,Observer{
    private String username;
    private Set<User> followers;
    private Set<User> following;
    private List<Post> posts;
    private List<String> notifications;
    private List<Observer> observers;
    
    public User(String username) {
        this.username = username;
        this.followers = new HashSet<>();
        this.following = new HashSet<>();
        this.posts = new ArrayList<>();
        this.notifications = new ArrayList<>();
        this.observers = new ArrayList<>();
    }
    
    public String getUsername() {
        return username;
    }
    
    public void follow(User user) {
        if (!following.contains(user)) {
            following.add(user);
            user.addFollower(this);
        }
    }
    
    public void unfollow(User user) {
        if (following.contains(user)) {
            following.remove(user);
            user.removeFollower(this);
        }
    }
    
    private void addFollower(User user) {
        followers.add(user);
        addObserver(user);
    }
    
    private void removeFollower(User user) {
        followers.remove(user);
        removeObserver(user);
    }
    
    public void createPost(String content) {
        Post post = new Post(this, content);
        posts.add(post);
        notifyObservers(username + " posted: " + post.getContent());
    }
    
    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    
    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    
    @Override
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
    
    public List<Post> getNewsFeed() {
        List<Post> feed = new ArrayList<>();
        for (User user : following) {
            feed.addAll(user.posts);
        }
        feed.sort((a, b) -> b.getTimestamp().compareTo(a.getTimestamp())); // Sort by latest post
        return feed;
    }
    
    public List<String> getNotifications() {
        return notifications;
    }

    @Override
    public void update(String message) {
        notifications.add("[User Notification] " + message);
        System.out.println("[" + username + "] received notification: " + message);
    }
}
