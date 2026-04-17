package com.akhila.studentmanagement;

public class ValidationUtil {

    public static boolean isValidName(String name) {
        return name != null && name.matches("[a-zA-Z ]{2,50}");
    }

    public static boolean isValidAge(int age) {
        return age > 0 && age < 100;
    }

    public static boolean isValidScore(double score) {
        return score >= 0 && score <= 100;
    }

    public static boolean isValidCity(String city) {
        return city != null && city.matches("[a-zA-Z ]{2,50}");
    }
}