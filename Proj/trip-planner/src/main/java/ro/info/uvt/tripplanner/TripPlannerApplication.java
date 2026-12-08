package ro.info.uvt.tripplanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TripPlannerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TripPlannerApplication.class, args);

        System.out.println("Aplicatia ruleaza! Deschide in browser: http://localhost:8080/");
    }

}