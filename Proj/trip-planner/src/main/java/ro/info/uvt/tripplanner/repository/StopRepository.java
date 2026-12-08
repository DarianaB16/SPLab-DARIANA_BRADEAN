package ro.info.uvt.tripplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.info.uvt.tripplanner.model.Stop;
import java.util.List;

public interface StopRepository extends JpaRepository<Stop, Long> {
    List<Stop> findByDayIdOrderByTimeAsc(Long dayId);
    List<Stop> findByCategoryIgnoreCase(String category);
}