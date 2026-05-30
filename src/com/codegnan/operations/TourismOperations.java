package com.codegnan.operations;

import java.util.Scanner;
import java.util.HashMap;
import java.util.ArrayList;
import com.codegnan.interfaces.ITourismService;
import com.codegnan.exception.InvalidBookingException;
import com.codegnan.exception.InvalidUserException;
import com.codegnan.exception.PackageNotAvailableException;
import com.codegnan.exception.InvalidPaymentException;
import com.codegnan.places.TouristPlace;
import com.codegnan.bookings.Booking;
import com.codegnan.guides.Guide;
import com.codegnan.guides.TravelGuide;
import com.codegnan.hotels.Hotel;
import com.codegnan.packages.PackageDetails;
import com.codegnan.payments.Payment;
import com.codegnan.tourists.TouristUser;
import com.codegnan.tourists.AdminUser;

public class TourismOperations {
    public static boolean SYSTEM_ON = true;
    public static HashMap<String, ITourismService> userDatabase = new HashMap<>();
    public static HashMap<String, TouristPlace> places = new HashMap<>();
    public static HashMap<String, PackageDetails> packages = new HashMap<>();
    public static HashMap<Integer, Guide> guides = new HashMap<>();
    public static HashMap<String, Hotel> hotels = new HashMap<>();
    public static HashMap<Integer, Booking> bookings = new HashMap<>();
    public static ArrayList<Payment> payments = new ArrayList<>();
    public static ArrayList<String> activities = new ArrayList<>();
    public static int bookingIdCounter = 1000;
    public static int paymentIdCounter = 5000;
    public static ITourismService currentUser;

    public static ITourismService validateCredentials(String username, int pinNumber) throws InvalidUserException {
        if (!userDatabase.containsKey(username)) {
            throw new InvalidUserException("Invalid username. User not found.");
        }
        ITourismService user = userDatabase.get(username);
        int expectedPin = 0;
        if (user instanceof TouristUser) {
            expectedPin = ((TouristUser) user).getPinNumber();
        } else if (user instanceof AdminUser) {
            expectedPin = ((AdminUser) user).getPinNumber();
        }
        if (expectedPin != pinNumber) {
            throw new InvalidUserException("Incorrect PIN number. Access Denied.");
        }
        return user;
    }

    public static void touristMode(ITourismService user) {
        TouristUser tourist = (TouristUser) user;
        Scanner scanner = new Scanner(System.in);
        boolean continueMode = true;
        while (continueMode) {
            System.out.println("TOURIST MODE: " + tourist.getUsername());
            System.out.println("=========================================");
            System.out.println("|| 1. Book Package                     ||");
            System.out.println("|| 2. Cancel Booking                   ||");
            System.out.println("|| 3. View Bookings                    ||");
            System.out.println("|| 4. View Available Places            ||");
            System.out.println("|| 5. Give Feedback                    ||");
            System.out.println("|| 6. Exit Tourist Mode                ||");
            System.out.println("=========================================");
            System.out.println("Enter Your Choice:");
            int option = scanner.nextInt();
            scanner.nextLine();
            try {
                switch (option) {
                    case 1:
                        System.out.println("Enter Package Name:");
                        String pkgName = scanner.nextLine();
                        System.out.println("Enter Number of Members:");
                        int members = scanner.nextInt();
                        System.out.println("Enter Payment Amount:");
                        double amount = scanner.nextDouble();
                        tourist.bookPackage(pkgName, members, amount);
                        break;
                    case 2:
                        System.out.println("Enter Booking ID:");
                        int bId = scanner.nextInt();
                        tourist.cancelBooking(bId);
                        break;
                    case 3:
                        tourist.viewBookings();
                        break;
                    case 4:
                        tourist.viewPlaces();
                        break;
                    case 5:
                        System.out.println("Enter Feedback:");
                        String feedback = scanner.nextLine();
                        tourist.giveFeedback(feedback);
                        break;
                    case 6:
                        continueMode = false;
                        break;
                    default:
                        System.out.println("You Have Entered A Wrong Option");
                        break;
                }
            } catch (InvalidBookingException | PackageNotAvailableException | InvalidPaymentException e) {
                System.out.println(e.getMessage());
            }
            if (continueMode && option != 6) {
                System.out.println("Do You Want To Continue? (Y/N):");
                String nextOption = scanner.next();
                if (nextOption.equalsIgnoreCase("N")) {
                    continueMode = false;
                }
            }
        }
    }

    public static void adminMode(ITourismService user) {
        AdminUser admin = (AdminUser) user;
        Scanner scanner = new Scanner(System.in);
        boolean continueMode = true;
        while (continueMode) {
            System.out.println("ADMIN MODE: " + admin.getUsername());
            System.out.println("=========================================");
            System.out.println("|| 1. Add Tourist Place                ||");
            System.out.println("|| 2. Remove Tourist Place             ||");
            System.out.println("|| 3. Add Travel Guide                 ||");
            System.out.println("|| 4. View All Bookings                ||");
            System.out.println("|| 5. View System Activities           ||");
            System.out.println("|| 6. Switch Off System                ||");
            System.out.println("|| 7. Exit Admin Mode                  ||");
            System.out.println("=========================================");
            System.out.println("Enter Your Choice:");
            int option = scanner.nextInt();
            scanner.nextLine();
            try {
                switch (option) {
                    case 1:
                        System.out.println("Enter Place Name:");
                        String pName = scanner.nextLine();
                        System.out.println("Enter Location:");
                        String loc = scanner.nextLine();
                        System.out.println("Enter Package Price per Member:");
                        double price = scanner.nextDouble();
                        System.out.println("Enter Available Seats:");
                        int seats = scanner.nextInt();
                        admin.addPlaces(new TouristPlace(pName, loc, price, seats));
                        break;
                    case 2:
                        System.out.println("Enter Place Name to Remove:");
                        String removeName = scanner.nextLine();
                        admin.removePlaces(removeName);
                        break;
                    case 3:
                        System.out.println("Enter Guide ID:");
                        int gId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Enter Guide Name:");
                        String gName = scanner.nextLine();
                        System.out.println("Enter Language:");
                        String lang = scanner.nextLine();
                        System.out.println("Enter Years of Experience:");
                        int exp = scanner.nextInt();
                        admin.addGuides(new TravelGuide(gId, gName, lang, exp));
                        break;
                    case 4:
                        admin.viewBookings();
                        break;
                    case 5:
                        admin.viewActivities();
                        break;
                    case 6:
                        SYSTEM_ON = false;
                        continueMode = false;
                        System.out.println("System is shutting down...");
                        break;
                    case 7:
                        continueMode = false;
                        break;
                    default:
                        System.out.println("You Have Entered A Wrong Option");
                        break;
                }
            } catch (InvalidBookingException e) {
                System.out.println(e.getMessage());
            }
            if (continueMode && option != 6 && option != 7) {
                System.out.println("Do You Want To Continue? (Y/N):");
                String nextOption = scanner.next();
                if (nextOption.equalsIgnoreCase("N")) {
                    continueMode = false;
                }
            }
        }
    }

    public static void main(String[] args) {
        places.put("Kerala", new TouristPlace("Kerala", "India", 1500.0, 10));
        places.put("Tokyo", new TouristPlace("Tokyo", "Japan", 2000.0, 5));
        places.put("Rome", new TouristPlace("Rome", "Italy", 1200.0, 8));

        packages.put("kerala in", new PackageDetails("kerala in", 7, 1500.0));
        packages.put("Tokyo Disc", new PackageDetails("Tokyo Disc", 5, 2000.0));
        packages.put("Rome Rom", new PackageDetails("Rome Rom", 6, 1200.0));

        guides.put(1, new TravelGuide(1, "sudha", "English", 5));
        guides.put(2, new TravelGuide(2, "Yuki Tanaka", "Japanese", 7));
        guides.put(3, new TravelGuide(3, "Marco Rossi", "Italian", 4));

        hotels.put("Grand Hotel", new Hotel("Grand Hotel", "kerala", 20, 150.0));
        hotels.put("Tokyo Inn", new Hotel("Tokyo Inn", "Tokyo", 15, 120.0));
        hotels.put("Bella Rome", new Hotel("Bella Rome", "Rome", 10, 100.0));

        userDatabase.put("john", new TouristUser("john", 1234));
        userDatabase.put("bob", new TouristUser("bob", 2222));
        userDatabase.put("admin1", new AdminUser("admin1", 9999));
        userDatabase.put("admin2", new AdminUser("admin2", 8888));

        Scanner scanner = new Scanner(System.in);
        while (SYSTEM_ON) {
            System.out.println("=========================================");
            System.out.println("Welcome to Tourist Guide Management System");
            System.out.println("=========================================");
            System.out.println("Please Enter Username:");
            String username = scanner.next();
            System.out.println("Please Enter PIN:");
            int pin = scanner.nextInt();
            try {
                currentUser = validateCredentials(username, pin);
                if (currentUser != null) {
                    activities.add("Accessed By: " + currentUser.getUsername() + " Status: Access Approved");
                    if (currentUser.getUserType().equals("admin")) {
                        adminMode(currentUser);
                    } else {
                        touristMode(currentUser);
                    }
                }
            } catch (InvalidUserException e) {
                System.out.println(e.getMessage());
                activities.add("Login attempted by: " + username + " Status: Access Denied");
            }
        }
        System.out.println("=========================================");
        System.out.println("Thanks For Using Tourist Guide System");
        System.out.println("=========================================");
    }
}
