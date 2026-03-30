package com.matpleb.githubtracker.service;

import com.matpleb.githubtracker.dao.GithuberDAO;

import com.matpleb.githubtracker.model.Githuber;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import java.util.List;

@Dependent
public class GithubersService {

    private final GithuberDAO dao;

    @Inject
    public GithubersService(GithuberDAO dao) {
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
        // TODO
    }
}