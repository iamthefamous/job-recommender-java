package com.vk;

import java.util.*;

public class CLI {

    private JobRecommender system = new JobRecommender();

    public void start() {

        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {

            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split(" ");
            String command = parts[0];

            switch (command) {
                case "exit":
                    System.exit(0);
                    break;

                case "user":
                    createUser(parts);
                    break;

                case "user-list":
                    system.listUsers();
                    break;

                case "job":
                    createJob(parts);
                    break;

                case "job-list":
                    system.listJobs();
                    break;

                case "suggest":
                    if (parts.length > 1) {
                        system.suggest(parts[1]);
                    }
                    break;
            }
        }
    }

    private void createUser(String[] parts) {

        String name = parts[1];
        List<String> skills = new ArrayList<>();
        int exp = 0;

        for (String part : parts) {
            if (part.startsWith("--skills=")) {
                skills = Arrays.asList(part.substring(9).split(","));
            } else if (part.startsWith("--exp=")) {
                exp = Integer.parseInt(part.substring(6));
            }
        }

        system.addUser(new User(name, skills, exp));
    }

    private void createJob(String[] parts) {

        String title = parts[1];
        String company = "";
        List<String> tags = new ArrayList<>();
        int exp = 0;

        for (String part : parts) {
            if (part.startsWith("--company=")) {
                company = part.substring(10);
            } else if (part.startsWith("--tags=")) {
                tags = Arrays.asList(part.substring(7).split(","));
            } else if (part.startsWith("--exp=")) {
                exp = Integer.parseInt(part.substring(6));
            }
        }

        system.addJob(new Job(title, company, tags, exp));
    }
}