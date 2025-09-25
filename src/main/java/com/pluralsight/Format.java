package com.pluralsight;

public class Format {
    public static void main(String[] args) {
        Name("Satoru", "Gojo");
        System.out.println(Bonus());
    }

    public static void Name(String First, String Last) {
        System.out.println(Last + ", " + First);
    }
    public static String Bonus() {
        return "Bonus Version: Satoru, Gojo";
    }
}
