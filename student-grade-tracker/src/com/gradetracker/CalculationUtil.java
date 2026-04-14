package com.gradetracker;

import java.util.List;

public class CalculationUtil {
    public static float calculateAverage(List<Float> grades) {
        if (grades == null || grades.isEmpty())
            throw new IllegalArgumentException("Grade list cannot be empty.");
        float sum = 0;
        for (float g : grades) sum += g;
        return sum / grades.size();
    }

    public static float findHighest(List<Float> grades) {
        if (grades == null || grades.isEmpty())
            throw new IllegalArgumentException("Grade list cannot be empty.");
        float max = grades.get(0);
        for (float g : grades) if (g > max) max = g;
        return max;
    }

    public static float findLowest(List<Float> grades) {
        if (grades == null || grades.isEmpty())
            throw new IllegalArgumentException("Grade list cannot be empty.");
        float min = grades.get(0);
        for (float g : grades) if (g < min) min = g;
        return min;
    }

    public static String classifyGrade(float grade) {
        if (grade >= 90) return "A";
        if (grade >= 80) return "B";
        if (grade >= 70) return "C";
        if (grade >= 60) return "D";
        return "F";
    }
}
