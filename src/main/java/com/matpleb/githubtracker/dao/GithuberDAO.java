package com.matpleb.githubtracker.dao;

import com.matpleb.githubtracker.model.Githuber;

import java.util.List;

public interface GithuberDAO {
    List<Githuber> getGithubers();
    void saveGithuber(Githuber githuber);
}