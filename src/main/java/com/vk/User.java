package com.vk;

import java.util.*;

public class User {

    private String name;
    private List<String> skills;
    private int experience;

    public User(String name, List<String> skills, int experience) {
        this.name = name;

        // Удаляем дубликаты и сортируем
        Set<String> uniqueSkills = new TreeSet<>(skills);
        this.skills = new ArrayList<>(uniqueSkills);

        this.experience = experience;
    }

    public String getName() {
        return name;
    }

    public int getExperience() {
        return experience;
    }

    public List<String> getSkills() {
        return skills;
    }

    // Возвращает количество совпадений с вакансией
    public int matchScore(Job job) {
        int matches = 0;

        for (String skill : skills) {
            if (job.getTags().contains(skill)) {
                matches++;
            }
        }

        if (experience < job.getRequiredExp()) {
            matches = matches / 2;
        }

        return matches;
    }

    public String skillsString() {
        return String.join(",", skills);
    }
}