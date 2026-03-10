package com.vk;

import java.util.*;

public class Job {

    private String title;
    private String company;
    private List<String> tags;
    private int requiredExp;

    public Job(String title, String company, List<String> tags, int requiredExp) {
        this.title = title;
        this.company = company;

        // Удаляем дубликаты и сортируем теги
        Set<String> uniqueTags = new TreeSet<>(tags);
        this.tags = new ArrayList<>(uniqueTags);

        this.requiredExp = requiredExp;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getRequiredExp() {
        return requiredExp;
    }

    public String display() {
        return title + " at " + company;
    }
}