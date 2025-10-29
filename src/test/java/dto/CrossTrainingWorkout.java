package dto;

public class CrossTrainingWorkout {

    String type;
    String date;
    String time;
    String name;
    String description;
    String distance;
    String unit;
    String duration;
    boolean checked;
    String place;
    String age;
    String mood;
    String effort;
    String minRate;
    String avgRate;
    String maxRate;
    String calories;

    public CrossTrainingWorkout(String type, String date, String time, String name, String description, String distance, String unit, String duration, boolean checked, String place, String age, String mood, String effort, String minRate, String avgRate, String maxRate, String calories) {
        this.type = type;
        this.date = date;
        this.time = time;
        this.name = name;
        this.description = description;
        this.distance = distance;
        this.unit = unit;
        this.duration = duration;
        this.checked = checked;
        this.place = place;
        this.age = age;
        this.mood = mood;
        this.effort = effort;
        this.minRate = minRate;
        this.avgRate = avgRate;
        this.maxRate = maxRate;
        this.calories = calories;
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

    public String getDistance() {
        return distance;
    }

    public String getUnit() {
        return unit;
    }

    public String getDuration() {
        return duration;
    }

    public boolean isChecked() {
        return checked;
    }

    public String getPlace() {
        return place;
    }

    public String getAge() {
        return age;
    }

    public String getMood() {
        return mood;
    }

    public String getEffort() {
        return effort;
    }

    public String getMinRate() {
        return minRate;
    }

    public String getAvgRate() {
        return avgRate;
    }

    public String getMaxRate() {
        return maxRate;
    }

    public String getCalories() {
        return calories;
    }
}
