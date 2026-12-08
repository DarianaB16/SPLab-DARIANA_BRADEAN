package ro.info.uvt.tripplanner.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ro.info.uvt.tripplanner.model.Day;
import ro.info.uvt.tripplanner.model.Stop;
import ro.info.uvt.tripplanner.model.Trip;
import ro.info.uvt.tripplanner.service.TripService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    // --- Endpoints Trip ---

    @GetMapping("/trips")
    public List<Trip> getAllTrips() {
        return tripService.getAllTrips();
    }

    @GetMapping("/trips/{tripId}")
    public Trip getTripById(@PathVariable Long tripId) {
        return tripService.getTripById(tripId);
    }

    @PostMapping("/trips")
    @ResponseStatus(HttpStatus.CREATED)
    public Trip createTrip(@RequestBody Trip trip) {
        return tripService.createTrip(trip);
    }

    @PutMapping("/trips/{tripId}")
    public Trip updateTrip(@PathVariable Long tripId, @RequestBody Trip trip) {
        return tripService.updateTrip(tripId, trip);
    }

    @DeleteMapping("/trips/{tripId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTrip(@PathVariable Long tripId) {
        tripService.deleteTrip(tripId);
    }

    @GetMapping("/trips/{tripId}/budget")
    public Map<String, Object> getTripBudget(@PathVariable Long tripId) {
        return tripService.getTripBudgetSummary(tripId);
    }

    // --- Endpoints Day ---

    @GetMapping("/trips/{tripId}/days")
    public List<Day> getDaysByTrip(@PathVariable Long tripId) {
        return tripService.getDaysByTrip(tripId);
    }

    @PostMapping("/trips/{tripId}/days")
    @ResponseStatus(HttpStatus.CREATED)
    public Day addDayToTrip(@PathVariable Long tripId, @RequestBody Day day) {
        return tripService.addDayToTrip(tripId, day);
    }

    @DeleteMapping("/days/{dayId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDay(@PathVariable Long dayId) {
        tripService.deleteDay(dayId);
    }

    // --- Endpoints Stop ---

    @GetMapping("/days/{dayId}/stops")
    public List<Stop> getStopsByDay(@PathVariable Long dayId) {
        return tripService.getStopsByDay(dayId);
    }

    @PostMapping("/days/{dayId}/stops")
    @ResponseStatus(HttpStatus.CREATED)
    public Stop addStopToDay(@PathVariable Long dayId, @RequestBody Stop stop) {
        return tripService.addStopToDay(dayId, stop);
    }

    @PutMapping("/stops/{stopId}")
    public Stop updateStop(@PathVariable Long stopId, @RequestBody Stop stop) {
        return tripService.updateStop(stopId, stop);
    }

    @DeleteMapping("/stops/{stopId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStop(@PathVariable Long stopId) {
        tripService.deleteStop(stopId);
    }

    @GetMapping("/stops/search")
    public List<Stop> searchStopsByCategory(@RequestParam String category) {
        return tripService.getStopsByCategory(category);
    }
}