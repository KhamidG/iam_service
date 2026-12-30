package uz.gaipov.iam_service.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {
    private final List<String> posts = new ArrayList<>();

    public String createPost(String postContent) {
        posts.add(postContent);
        return "Success created!";
    }

}
