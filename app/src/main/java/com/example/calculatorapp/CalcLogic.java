package com.example.calculatorapp;

public class CalcLogic {

    public static double calculate(double a, double b, String operator) {
        switch (operator) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b != 0 ? a / b : 0;
            default: return 0;
        }
    }

    public static double sqrt(double x) {
        return Math.sqrt(x);
    }

    public static String toggleSign(String text) {
        if (text.equals("0")) return "0";

        if (text.startsWith("-"))
            return text.substring(1);
        else
            return "-" + text;
    }

    public static String backspace(String text) {
        if (text.length() == 0) return "";
        return text.substring(0, text.length() - 1);
    }
}
