package com.matpleb.githubtracker.controller;

import com.matpleb.githubtracker.dao.InMemory;
import com.matpleb.githubtracker.dao.MemoryGithuberDAO;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/track")
public class TrackServlet extends HttpServlet {

    @Inject
    @InMemory
    private MemoryGithuberDAO memoryGithuberDAO;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/track.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String login = req.getParameter("login");

        if (login != null && !login.isBlank()) {
            var githuber = memoryGithuberDAO.parseGithuber(login.trim());
            if (githuber != null) {
                memoryGithuberDAO.saveGithuber(githuber);
            }
        }

        resp.sendRedirect(req.getContextPath() + "/githubers");
    }
}