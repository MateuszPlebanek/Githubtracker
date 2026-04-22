package com.matpleb.githubtracker.dao;

import com.matpleb.githubtracker.model.Githuber;


import jakarta.enterprise.context.Dependent;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Dependent
public class DumbGithuberDAO implements GithuberDAO {

    private final List<Githuber> githubers = Collections.unmodifiableList(Arrays.asList(
            new Githuber("octocat"),
            new Githuber("torvalds"),
            new Githuber("gaearon"),
            new Githuber("yyx990803"),
            new Githuber("pjhyett")
    ));

    @Override
    public List<Githuber> getGithubers() {
        return githubers;
    }
    
    @Override
    public void saveGithuber(Githuber githuber) {
    	throw new UnsupportedOperationException();
    }
}