package com.example;

public class Main {
    public static double calculateTotalExpenses(double[] expenses) {
        double total = 0.0;                   // 1. start sum at zero
        for (int i = 0; i < expenses.length; i++) {  // 2–3. loop from 0 to length-1
            total += expenses[i];            // 4. add current expense
        }
        return total;                        // 5. return the running total
    }

    public static void main(String[] args) {
        double[] expenses = {12.5, 8.0, 15.75, 9.2, 11.0, 7.3, 13.6};
        double total = calculateTotalExpenses(expenses);
        System.out.println("Total expenses for the week: $" + total);
    }
}