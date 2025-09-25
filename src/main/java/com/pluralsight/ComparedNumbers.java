package com.pluralsight;

public class ComparedNumbers {
    public static void main(String[] args) {
        int Number = 6;

        boolean Positve =  IsPositive(Number);
        boolean Even = IsEven(Number);
        System.out.println("Positive: " + Positve + "\nIs Even: " + Even);
    }
    public static Boolean IsEven(int Number) {
        if (Number % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
    public static Boolean IsPositive(int Number) {
        if (Number >= 0) {
            return true;
        } else {
            return false;
        }
    }
}
