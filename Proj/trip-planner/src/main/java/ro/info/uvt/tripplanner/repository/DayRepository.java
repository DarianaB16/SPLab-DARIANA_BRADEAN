package ro.info.uvt.tripplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.info.uvt.tripplanner.model.Day;
import java.util.List;

public interface DayRepository extends JpaRepository<Day, Long> {
    List<Day> findByTripIdOrderByDayNumberAsc(Long tripId);
}