package lt.viko.eif.imran.Task3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The main entry point for the Spring Boot application.
 * Using @SpringBootApplication annotation indicates a configuration class that declares one or more
 * @Bean methods and also triggers auto-configuration and component scanning.
 */
@SpringBootApplication
public class Task3Application {

    /**
     * The main method which starts the Spring Boot application.
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        java.util.Locale.setDefault(java.util.Locale.ENGLISH);
        SpringApplication.run(Task3Application.class, args);
    }
}
