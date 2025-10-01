package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Please enter your name");
        String fullName = myScanner.nextLine();

        int indexofSpace = fullName.indexOf(" ");
        int indexOfSpace = 0;
        String firstName;
        firstName = fullName.substring(0,indexOfSpace);
        String lastName = fullName.substring(indexOfSpace);

        System.out.println("What date will you be coming (MM/dd/yyyy)");
        String getDate = myScanner.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate date = LocalDate.parse(getDate, formatter);

        System.out.println("How many tickets would you like?");
        int getTickets = myScanner.nextInt();

        String ticketString = getTickets == 1 ? " ticket" : " tickets";
        String confirmationMessage = getTickets + ticketString + " reserved for " + date + " under " + lastName + ", " + firstName;
        System.out.println(confirmationMessage);

        myScanner.close();





    }
}
