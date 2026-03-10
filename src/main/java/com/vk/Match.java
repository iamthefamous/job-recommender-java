package com.vk;

public class Match {

    private Job job;
    private int score;

    public Match(Job job, int score) {
        this.job = job;
        this.score = score;
    }

    public Job getJob() {
        return job;
    }

    public int getScore() {
        return score;
    }
}