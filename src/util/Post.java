package util;

import java.sql.Date;

import observerClass.User;

public class Post {
    private User author;
    private String content;
    private Date timestamp;
    
    public Post(User author, String content) {
        this.author = author;
        this.content = content;
        this.timestamp = new Date(System.currentTimeMillis());
    }
    
    public String getContent() {
        return content;
    }
    
    public Date getTimestamp() {
        return timestamp;
    }
}
