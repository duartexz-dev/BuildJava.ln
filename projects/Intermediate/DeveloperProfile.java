package Intermediate;

import java.util.Scanner;

import java.util.ArrayList;

public class DeveloperProfile {
    public static class developerProfile {
        // ArrayList<String> stores a resizable list of project names.
        String name;
        String FavoriteLanguage;
        ArrayList<String> projects;

        public developerProfile(String name, String favoriteLanguage) {
            this.name = name;
            // Create an empty list for the profile's projects.
            this.projects = new ArrayList<>();
            this.FavoriteLanguage = favoriteLanguage;

        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Hello, user. Enter your name:");
        String name = scanner.nextLine();

        System.out.println("Now enter your favorite programming language:");
        String favoriteLanguage = scanner.nextLine();

        System.out.println("Do you have a project? Enter true or false:");
        String hasMoreProjects = scanner.nextLine();

        developerProfile profile = new developerProfile(name, favoriteLanguage);

        // Repeat while the answer is "true", ignoring differences in letter case.
        while (hasMoreProjects.equalsIgnoreCase("true")) {
            System.out.println("Enter your project name:");
            String nameProject = scanner.nextLine();

            // add appends the new project name to the ArrayList.
            profile.projects.add(nameProject);

            System.out.println("Do you have another project? Enter true or false:");
            hasMoreProjects = scanner.nextLine();
        }
        ;
        scanner.close();

        System.out.println("\n================================");
        System.out.println("       YOUR DEVELOPER PROFILE");
        System.out.println("================================");

        System.out.printf("name:%s \n", name);
        System.out.printf("Projects[%s]:\n", profile.projects.size());

        // The enhanced for loop visits each stored project once.
        for (String project : profile.projects) {
            System.out.printf(" - %s \n", project);
        }

        System.out.printf("Favorite Language : %s \n", profile.FavoriteLanguage);
    }
}
