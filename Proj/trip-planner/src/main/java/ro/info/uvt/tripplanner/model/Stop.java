package ro.info.uvt.tripplanner.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "stops")
public class Stop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category; // ex: SIGHTSEEING, FOOD, TRANSPORT, ACCOMMODATION
    private LocalTime time;
    private Double estimatedCost;
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "day_id")
    @JsonBackReference
    private Day day;

    public Stop() {}

    public Stop(String name, String category, LocalTime time, Double estimatedCost, String notes) {
        this.name = name;
        this.category = category;
        this.time = time;
        this.estimatedCost = estimatedCost;
        this.notes = notes;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public Double getEstimatedCost() { return estimatedCost; }
    public void setEstimatedCost(Double estimatedCost) { this.estimatedCost = estimatedCost; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Day getDay() { return day; }
    public void setDay(Day day) { this.day = day; }
}