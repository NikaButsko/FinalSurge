package dto;

public class BikeWorkout {

    String type;
    String date;
    String time;
    String name;
    String description;
    String distance;
    String unit;
    String duration;
    String gain;
    String gainUnit;
    String loss;
    String lossUnit;
    boolean checked;
    String place;
    String age;
    String mood;
    String effort;
    String avgPower;
    String maxPower;
    String avgCadence;
    String maxCadence;
    String minRate;
    String avgRate;
    String maxRate;
    String calories;

    public BikeWorkout(String type, String date, String time, String name, String description, String distance, String unit, String duration, String gain, String gainUnit, String loss, String lossUnit, boolean checked, String place, String age, String mood, String effort, String avgPower, String maxPower, String avgCadence, String maxCadence, String minRate, String avgRate, String maxRate, String calories) {
        this.type = type;
        this.date = date;
        this.time = time;
        this.name = name;
        this.description = description;
        this.distance = distance;
        this.unit = unit;
        this.duration = duration;
        this.gain = gain;
        this.gainUnit = gainUnit;
        this.loss = loss;
        this.lossUnit = lossUnit;
        this.checked = checked;
        this.place = place;
        this.age = age;
        this.mood = mood;
        this.effort = effort;
        this.avgPower = avgPower;
        this.maxPower = maxPower;
        this.avgCadence = avgCadence;
        this.maxCadence = maxCadence;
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

    public String getGain() {
        return gain;
    }

    public String getGainUnit() {
        return gainUnit;
    }

    public String getLoss() {
        return loss;
    }

    public String getLossUnit() {
        return lossUnit;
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

    public String getAvgPower() {
        return avgPower;
    }

    public String getMaxPower() {
        return maxPower;
    }

    public String getAvgCadence() {
        return avgCadence;
    }

    public String getMaxCadence() {
        return maxCadence;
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