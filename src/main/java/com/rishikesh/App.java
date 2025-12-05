package com.rishikesh;

import java.io.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalSeats = 40;
        int bookedSeats = 0;

        File seatFile = new File("seatCount.txt");
        File historyFile = new File("bookingHistory.txt");
        System.out.println("=== LPU BUS BOOKING SYSTEM STARTED ===");


        
        try {
            if (seatFile.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(seatFile));
                bookedSeats = Integer.parseInt(br.readLine());
                br.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("=== ONLINE BUS BOOKING SYSTEM ===");
        System.out.println("Currently booked seats: " + bookedSeats);


        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        System.out.println("Choose Bus Type:");
        System.out.println("1. Volvo");
        System.out.println("2. Mercedes");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        String busType = (choice == 1) ? "Volvo" : "Mercedes";
        if (bookedSeats < totalSeats) {
            bookedSeats++;
            System.out.println("\nSeat Booked Successfully!");
        } else {
            System.out.println("\nNo seats available!");
            return;
        }
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(seatFile));
            bw.write(String.valueOf(bookedSeats));
            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(historyFile, true));
            bw.write(name + ", " + from + " -> " + to + ", " + busType + ", Seat " + bookedSeats);
            bw.newLine();
            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("\n======= YOUR TICKET =======");
        System.out.println("Passenger Name: " + name);
        System.out.println("From: " + from);
        System.out.println("To: " + to);
        System.out.println("Bus Type: " + busType);
        System.out.println("Seat Number: " + bookedSeats);
        System.out.println("============================");

        sc.close();
    }
}
