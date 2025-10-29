package dto;

public class StrengthWorkout {

    String type;
    String date;
    String time;
    String name;
    String description;
    String duration;
    String mood;
    String effort;

    public StrengthWorkout(String type, String date, String time, String name, String description, String duration, String mood, String effort) {
        this.type = type;
        this.date = date;
        this.time = time;
        this.name = name;
        this.description = description;
        this.duration = duration;
        this.mood = mood;
        this.effort = effort;
    }

    public String getType() {
        return type;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getDuration() {
        return duration;
    }

    public String getMood() {
        return mood;
    }

    public String getEffort() {
        return effort;
    }
}