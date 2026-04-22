package com.matpleb.githubtracker.controller;

import com.matpleb.githubtracker.service.GithubersService;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@RequestScoped
public class TrackController {

    private String login;

    @Inject
    private GithubersService githubersService;

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String track() {
        githubersService.track(login);

        if (githubersService.getGithuber(login) != null) {
            return "githubers?faces-redirect=true";
        }

        FacesContext.getCurrentInstance()
                .addMessage(null, new FacesMessage("Utilisateur GitHub introuvable : " + login));
        return null;
    }
}