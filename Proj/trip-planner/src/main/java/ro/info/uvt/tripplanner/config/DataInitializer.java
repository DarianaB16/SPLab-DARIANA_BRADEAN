package ro.info.uvt.tripplanner.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ro.info.uvt.tripplanner.model.Day;
import ro.info.uvt.tripplanner.model.Stop;
import ro.info.uvt.tripplanner.model.Trip;
import ro.info.uvt.tripplanner.repository.TripRepository;

import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(TripRepository tripRepository) {
        return args -> {
            if (tripRepository.count() == 0) {
                Trip romeTrip = new Trip(
                        "City Break Roma",
                        "Roma, Italia",
                        LocalDate.of(2026, 5, 10),
                        LocalDate.of(2026, 5, 12),
                        650.0
                );

                Day day1 = new Day(1, LocalDate.of(2026, 5, 10), "Roma Antică și Centrul Istoric");
                day1.addStop(new Stop("Zbor & Transfer Fiumicino", "TRANSPORT", LocalTime.of(9, 30), 120.0, "Leonardo Express spre Termini"));
                day1.addStop(new Stop("Colosseum & Forumul Roman", "SIGHTSEEING", LocalTime.of(12, 0), 24.0, "Bilet rezervat online"));
                day1.addStop(new Stop("Cină în Trastevere", "FOOD", LocalTime.of(20, 0), 45.0, "Paste Carbonara și Tiramisu"));

                Day day2 = new Day(2, LocalDate.of(2026, 5, 11), "Vatican și Piețele Celebre");
                day2.addStop(new Stop("Muzeele Vaticanului & Capela Sixtină", "SIGHTSEEING", LocalTime.of(9, 0), 30.0, "Intrare matinală"));
                day2.addStop(new Stop("Fontana di Trevi & Panteonul", "SIGHTSEEING", LocalTime.of(15, 30), 10.0, "Gelato lângă Panteon"));

                romeTrip.addDay(day1);
                romeTrip.addDay(day2);

                tripRepository.save(romeTrip);
            }
        };
    }
}