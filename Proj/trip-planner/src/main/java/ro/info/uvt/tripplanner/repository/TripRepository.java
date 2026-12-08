package ro.info.uvt.tripplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.info.uvt.tripplanner.model.Trip;

public interface TripRepository extends JpaRepository<Trip, Long> {
}