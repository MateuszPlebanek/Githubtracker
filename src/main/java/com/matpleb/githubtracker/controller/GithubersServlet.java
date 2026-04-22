package com.matpleb.githubtracker.controller;

import com.matpleb.githubtracker.service.GithubersService;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/githubers")
public class GithubersServlet extends HttpServlet {

    @Inject
    private GithubersService githubersService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("githubers", githubersService.getAllGithubers());
        req.getRequestDispatcher("/WEB-INF/githubers.jsp").forward(req, resp);
    }
}