package com.example.myapplication.model;

public class Post {
    String publisher;
    String description;
    String postImage;

    public Post(String publisher
            , String description
            , String postImage) {

        this.publisher = publisher;
        this.description = description;
        this.postImage = postImage;
    }


    public Post() {
    }


    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPostImage() {
        return postImage;
    }

    public void setPostImage(String postImage) {
        this.postImage = postImage;
    }
}
