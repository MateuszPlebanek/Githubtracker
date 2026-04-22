package com.matpleb.githubtracker.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Githuber {
	
	private final String login;
	
	@JsonCreator
	public Githuber(@JsonProperty("login") String login) {
		this.login = login;
	}
	
	public String getLogin() {
		return login;
	}	
}
