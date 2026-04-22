package com.matpleb.githubtracker.dao;

import com.fasterxml.jackson.databind.ObjectMapper;


import com.matpleb.githubtracker.model.Githuber;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
@InMemory
public class MemoryGithuberDAO implements GithuberDAO {

    private final Map<String, Githuber> githubers = new HashMap<>();

    @Inject
    private ObjectMapper objectMapper;

    @Override
    public List<Githuber> getGithubers() {
        return new ArrayList<>(githubers.values());
    }

    @Override
    public void saveGithuber(Githuber githuber) {
        if (githuber != null && githuber.getLogin() != null) {
            githubers.put(githuber.getLogin(), githuber);
        }
    }
    
    public void removeGithuber(String login) {
    	if (login !=null) {
    		githubers.remove(login);
    	}
    }

    public Githuber parseGithuber(String login) {
        if (login == null || login.isBlank()) {
            return null;
        }

        try {
            URL url = new URL("https://api.github.com/users/" + login);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/vnd.github+json");

            int status = connection.getResponseCode();
            if (status != 200) {
                return null;
            }

            try (InputStream inputStream = connection.getInputStream()) {
                return objectMapper.readValue(inputStream, Githuber.class);
            }
        } catch (IOException e) {
            return null;
        }
    }

    @PostConstruct
    private void init() {
        try {
            saveGithuber(parseGithuber("octocat"));
            saveGithuber(parseGithuber("torvalds"));
            saveGithuber(parseGithuber("gaearon"));
            saveGithuber(parseGithuber("yyx990803"));
            saveGithuber(parseGithuber("pjhyett"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}