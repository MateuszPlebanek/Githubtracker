package com.matpleb.githubtracker.service;

import com.matpleb.githubtracker.dao.InMemory;
import com.matpleb.githubtracker.dao.MemoryGithuberDAO;
import com.matpleb.githubtracker.model.Githuber;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import java.util.List;

@Dependent
public class GithubersService {

    private final MemoryGithuberDAO dao;

    @Inject
    public GithubersService(@InMemory MemoryGithuberDAO dao) {
        this.dao = dao;
    }

    public List<Githuber> getAllGithubers() {
        return dao.getGithubers();
    }

    public Githuber getGithuber(String login) {
        return dao.getGithubers()
                .stream()
                .filter(g -> g.getLogin().equalsIgnoreCase(login))
                .findFirst()
                .orElse(null);
    }

    public void track(String login) {
        Githuber githuber = dao.parseGithuber(login);
        if (githuber != null) {
            dao.saveGithuber(githuber);
        }
    }
    
    public void untrack(String login) {
    	dao.removeGithuber(login);
    }
}