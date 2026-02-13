package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner month = new Scanner(System.in);
        String[] months = {
                "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
        };
        int[] temp2023 = new int[12];
        int[] temp2024 = new int[12];

        // User Input
        System.out.println("Enter temperatures of 2023:");
        for (int i = 0; i < 12; i++) {
            System.out.println(months[i] + ": ");
            temp2023[i] = month.nextInt();
        }
        System.out.println("Enter temperatures of 2024:");
        for (int i = 0; i < 12; i++) {
            System.out.println(months[i] + ": ");
            temp2024[i] = month.nextInt();
        }
        //Data display

        System.out.println("\nTemperature Data:");

        for (int i = 0; i < 12; i++) {
            System.out.println(months[i] + "- 2023:" + temp2023[i] + "| 2024: " + temp2024[i]);
        }
        //Linear search
        month.nextLine();
        System.out.println("\n Enter the month: ");
        String searchMonth = month.nextLine();
        for (int i = 0; i < 12; i++) {
            if (months[i].equals(searchMonth)) {
                System.out.println("\nTemperature of " + months[i] + ":");
                System.out.println("2023: " + temp2023[i] + "°C");
                System.out.println("2024: " + temp2024[i] + "°C");


            }
        }
        //Average temperature calculation
        int sum2023 = 0;
        int sum2024 = 0;

        for (int i = 0; i < months.length; i++) {
            sum2023 += temp2023[i];
            sum2024 += temp2024[i];
        }
        //for calculating the average temperature
        double avg2023 = sum2023 / 12.0;
        double avg2024 = sum2024 / 12.0;

        System.out.println("\nAverage temperature of 2023:" + avg2023 + "°C");
        System.out.println("\nAverage temperature of 2024:" + avg2024 + "°C");
        //Clone month for each year//
        String[] months2023 = months.clone();
        String[] months2024 = months.clone();


        //--Bubble sort--
        for (int i = 0; i < temp2023.length - 1; i++) {
            for (int j = 0; j < temp2023.length - i - 1; j++) {
                if (temp2023[j] > temp2023[j + 1]) {
                    //swap temp//
                    int temp = temp2023[j];
                    temp2023[j] = temp2023[j + 1];
                    temp2023[j + 1] = temp;
                    //swap month//
                    String m = months2023[j];
                    months2023[j] = months2023[j + 1];
                    months2023[j + 1] = m;

                }
            }

        }
        System.out.println("Sorted 2023 temperature (Ascending order):");

        for (int i = 0; i < temp2023.length; i++) {
            System.out.println(months[i] + ":" + temp2023[i]);
        }
        //--Bubble sort--
        for (int i = 0; i < temp2024.length - 1; i++) {
            for (int j = 0; j < temp2024.length - i - 1; j++) {
                if (temp2024[j] > temp2024[j + 1]) {
                    //swap temp
                    int temp = temp2024[j];
                    temp2024[j] = temp2024[j + 1];
                    temp2024[j + 1] = temp;
                    //swap month
                    String m = months2024[j];
                    months2024[j] = months2024[j + 1];
                    months2024[j + 1] = m;

                }
            }

        }
        System.out.println("Sorted 2024 temperature (Ascending order):");

        for (int i = 0; i < temp2024.length; i++) {
            System.out.println(months[i] + ":" + temp2024[i]);
        }

    }
}

