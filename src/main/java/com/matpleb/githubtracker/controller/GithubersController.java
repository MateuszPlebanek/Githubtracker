package com.matpleb.githubtracker.controller;

import com.matpleb.githubtracker.model.Githuber;
import com.matpleb.githubtracker.service.GithubersService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.List;

@Named
@RequestScoped
public class GithubersController {

    @Inject
    private GithubersService githubersService;

    public List<Githuber> getAllGithubers() {
        return githubersService.getAllGithubers();
    }
    
    public void untrack(String login) {
    	githubersService.untrack(login);
    }
}