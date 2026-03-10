package com.vk;

import java.util.*;

public class JobRecommender {

    private Map<String, User> users = new LinkedHashMap<>();
    private Map<String, Job> jobs = new LinkedHashMap<>();

    public void addUser(User user) {
        if (!users.containsKey(user.getName())) {
            users.put(user.getName(), user);
        }
    }

    public void addJob(Job job) {
        if (!jobs.containsKey(job.getTitle())) {
            jobs.put(job.getTitle(), job);
        }
    }

    public void listUsers() {
        for (User user : users.values()) {
            System.out.println(user.getName() + " " + user.skillsString() + " " + user.getExperience());
        }
    }

    public void listJobs() {
        for (Job job : jobs.values()) {
            System.out.println(job.display());
        }
    }

    public void suggest(String username) {

        User user = users.get(username);
        if (user == null) return;

        List<Match> matches = new ArrayList<>();

        for (Job job : jobs.values()) {
            int score = user.matchScore(job);
            matches.add(new Match(job, score));
        }

        matches.sort((a, b) -> b.getScore() - a.getScore());

        int printed = 0;
        for (Match match : matches) {
            if (match.getScore() > 0 && printed < 2) {
                System.out.println(match.getJob().display());
                printed++;
            }
        }
    }
}