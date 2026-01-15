package com.exemplu.task_manager;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TaskManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskManagerApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(TaskRepository repository) {
        return (args) -> {
      
            if (repository.count() == 0) {
                repository.save(new Task("Ședință cu echipa", false, "Luni"));
                repository.save(new Task("Cumpărături supermarket", false, "Luni"));
                repository.save(new Task("Merg la sală", true, "Marti"));
                repository.save(new Task("Termin proiectul Java", false, "Miercuri"));
                repository.save(new Task("Ies la bere cu baieti", false, "Vineri"));
                repository.save(new Task("Curățenie generală", false, "Sambata"));
            }
        };
    }
}