package ro.info.uvt.tripplanner.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ro.info.uvt.tripplanner.model.Day;
import ro.info.uvt.tripplanner.model.Stop;
import ro.info.uvt.tripplanner.model.Trip;
import ro.info.uvt.tripplanner.repository.DayRepository;
import ro.info.uvt.tripplanner.repository.StopRepository;
import ro.info.uvt.tripplanner.repository.TripRepository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class TripService {

    private final TripRepository tripRepository;
    private final DayRepository dayRepository;
    private final StopRepository stopRepository;

    public TripService(TripRepository tripRepository, DayRepository dayRepository, StopRepository stopRepository) {
        this.tripRepository = tripRepository;
        this.dayRepository = dayRepository;
        this.stopRepository = stopRepository;
    }

    // --- Operații Trip (Rădăcină) ---

    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }

    public Trip getTripById(Long tripId) {
        return tripRepository.findById(tripId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Călătoria nu a fost găsită: " + tripId));
    }

    public Trip createTrip(Trip trip) {
        if (trip.getDays() != null) {
            for (Day day : trip.getDays()) {
                day.setTrip(trip);
                if (day.getStops() != null) {
                    for (Stop stop : day.getStops()) {
                        stop.setDay(day);
                    }
                }
            }
        }
        return tripRepository.save(trip);
    }

    public Trip updateTrip(Long tripId, Trip updated) {
        Trip existing = getTripById(tripId);
        existing.setName(updated.getName());
        existing.setDestination(updated.getDestination());
        existing.setStartDate(updated.getStartDate());
        existing.setEndDate(updated.getEndDate());
        existing.setTotalBudget(updated.getTotalBudget());
        return tripRepository.save(existing);
    }

    public void deleteTrip(Long tripId) {
        Trip existing = getTripById(tripId);
        tripRepository.delete(existing);
    }

    // --- Operații Day (Nivel intermediar) ---

    public List<Day> getDaysByTrip(Long tripId) {
        getTripById(tripId);
        return dayRepository.findByTripIdOrderByDayNumberAsc(tripId);
    }

    public Day addDayToTrip(Long tripId, Day day) {
        Trip trip = getTripById(tripId);
        if (day.getStops() != null) {
            for (Stop stop : day.getStops()) {
                stop.setDay(day);
            }
        }
        trip.addDay(day);
        tripRepository.save(trip);
        return day;
    }

    public void deleteDay(Long dayId) {
        Day day = dayRepository.findById(dayId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ziua nu a fost găsită: " + dayId));
        Trip trip = day.getTrip();
        if (trip != null) {
            trip.removeDay(day);
        }
        dayRepository.delete(day);
    }

    // --- Operații Stop (Frunză) ---

    public List<Stop> getStopsByDay(Long dayId) {
        if (!dayRepository.existsById(dayId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ziua nu a fost găsită: " + dayId);
        }
        return stopRepository.findByDayIdOrderByTimeAsc(dayId);
    }

    public Stop addStopToDay(Long dayId, Stop stop) {
        Day day = dayRepository.findById(dayId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ziua nu a fost găsită: " + dayId));
        day.addStop(stop);
        dayRepository.save(day);
        return stop;
    }

    public Stop updateStop(Long stopId, Stop updated) {
        Stop existing = stopRepository.findById(stopId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Oprirea nu a fost găsită: " + stopId));
        existing.setName(updated.getName());
        existing.setCategory(updated.getCategory());
        existing.setTime(updated.getTime());
        existing.setEstimatedCost(updated.getEstimatedCost());
        existing.setNotes(updated.getNotes());
        return stopRepository.save(existing);
    }

    public void deleteStop(Long stopId) {
        Stop stop = stopRepository.findById(stopId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Oprirea nu a fost găsită: " + stopId));
        Day day = stop.getDay();
        if (day != null) {
            day.removeStop(stop);
        }
        stopRepository.delete(stop);
    }

    public List<Stop> getStopsByCategory(String category) {
        return stopRepository.findByCategoryIgnoreCase(category);
    }

    // --- Calcul buget & cheltuieli ---

    public Map<String, Object> getTripBudgetSummary(Long tripId) {
        Trip trip = getTripById(tripId);
        double totalSpent = 0.0;
        Map<String, Double> dailyBreakdown = new LinkedHashMap<>();

        for (Day day : trip.getDays()) {
            double dayCost = day.getStops().stream()
                    .mapToDouble(s -> s.getEstimatedCost() != null ? s.getEstimatedCost() : 0.0)
                    .sum();
            dailyBreakdown.put("Ziua " + day.getDayNumber() + " (" + day.getTitle() + ")", dayCost);
            totalSpent += dayCost;
        }

        double budget = trip.getTotalBudget() != null ? trip.getTotalBudget() : 0.0;
        double remaining = budget - totalSpent;

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("tripId", trip.getId());
        summary.put("tripName", trip.getName());
        summary.put("destination", trip.getDestination());
        summary.put("totalBudget", budget);
        summary.put("totalEstimatedCost", totalSpent);
        summary.put("remainingBudget", remaining);
        summary.put("withinBudget", remaining >= 0);
        summary.put("dailyExpenses", dailyBreakdown);
        return summary;
    }
}