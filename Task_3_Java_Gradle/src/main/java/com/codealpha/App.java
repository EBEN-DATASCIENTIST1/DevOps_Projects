
package com.codealpha;

public class App {

    public static String getMessage() {
        return "Hello from CodeAlpha Java Gradle Project!";
    }

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       CODEALPHA DEVOPS PROJECT       ");
        System.out.println("======================================");

        System.out.println("Application: GradleDevOpsApp");
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("Build Tool: Gradle");

        System.out.println("--------------------------------------");
        System.out.println(getMessage());
        System.out.println("Application executed successfully!");
        System.out.println("======================================");
    }
}
