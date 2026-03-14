package com.experiment.autowiring;

import com.experiment.autowiring.model.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AutowiringDemoApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(AutowiringDemoApplication.class, args);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("  Spring Container loaded successfully!");
        System.out.println("  Total beans registered: " + context.getBeanDefinitionCount());
        System.out.println("=".repeat(60) + "\n");
    }

    @Bean
    public CommandLineRunner displayStudentDetails(Student student, ApplicationContext context) {
        return args -> {
            System.out.println("\n>>> Retrieving Student bean from ApplicationContext...");
            System.out.println(">>> Bean class : " + student.getClass().getName());
            System.out.println(">>> Is singleton: " + (context.isSingleton("student")));
            System.out.println();

            student.displayDetails();

            System.out.println("\n>>> Summary:");
            System.out.println("    " + student.getFullSummary());
            System.out.println();
        };
    }
}
