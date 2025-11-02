package data;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "strengthWorkoutData")
    public Object [][] strengthWorkoutData() {
        return new Object[][] {
                { dto.StrengthWorkoutFactory.getWorkout("03:15 PM", "01:10:00") },
                { dto.StrengthWorkoutFactory.getWorkout("04:00 AM", "00:40:00") },
                { dto.StrengthWorkoutFactory.getWorkout("10:45 PM", "02:35:00") }
        };
    }

    @DataProvider(name = "runWorkoutData")
    public Object [][] runWorkoutData() {
        return new Object[][] {
                { dto.RunWorkoutFactory.getWorkout("12:30 AM", "02:10:00") },
                { dto.RunWorkoutFactory.getWorkout("08:15 AM", "01:05:40") },
                { dto.RunWorkoutFactory.getWorkout("02:00 PM", "00:25:00") }
        };
    }

    @DataProvider(name = "crossWorkoutData")
    public Object [][] crossWorkoutData() {
        return new Object[][] {
                { dto.CrossWorkoutFactory.getWorkout("10:00 AM", "05:10:00") },
                { dto.CrossWorkoutFactory.getWorkout("03:25 AM", "02:50:00") },
                { dto.CrossWorkoutFactory.getWorkout("06:30 PM", "01:25:00") }
        };
    }

    @DataProvider(name = "bikeWorkoutData")
    public Object [][] bikeWorkoutData() {
        return new Object[][] {
                { dto.BikeWorkoutFactory.getWorkout("10:00 AM", "05:10:00") },
                { dto.BikeWorkoutFactory.getWorkout("03:25 AM", "02:50:00") },
                { dto.BikeWorkoutFactory.getWorkout("06:30 PM", "01:25:00") }
        };
    }
}