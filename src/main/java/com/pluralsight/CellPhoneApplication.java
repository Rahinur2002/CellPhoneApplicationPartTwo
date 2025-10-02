package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CellPhone myPhone1 = new CellPhone();
        CellPhone myPhone2 = new CellPhone();

        System.out.println("Enter your serial number: ");
        int serialNumbers = scanner.nextInt();
        myPhone1.setSerialNumber(serialNumbers);
        scanner.nextLine();

        System.out.println("What model is the phone?");
        String phoneModel = scanner.nextLine();
        myPhone1.setModel(phoneModel);


        System.out.println("Who is the carrier?");
        String phoneCarrier = scanner.nextLine();
        myPhone1.setCarrier(phoneCarrier);


        System.out.println("what is the phone number?");
        String phoneNumber = scanner.nextLine();
        myPhone1.setPhoneNumber(phoneNumber);


        System.out.println("Who is the owner of the phone?");
        String owner = scanner.nextLine();
        myPhone1.setOwner(owner);


        System.out.println("Enter your serial number: ");
        serialNumbers = scanner.nextInt();
        myPhone2.setSerialNumber(serialNumbers);
        scanner.nextLine();

        System.out.println("What model is the phone?");
        phoneModel = scanner.nextLine();
        myPhone2.setModel(phoneModel);


        System.out.println("Who is the carrier?");
        phoneCarrier = scanner.nextLine();
        myPhone2.setCarrier(phoneCarrier);


        System.out.println("what is the phone number?");
        phoneNumber = scanner.nextLine();
        myPhone2.setPhoneNumber(phoneNumber);


        System.out.println("Who is the owner of the phone?");
        owner = scanner.nextLine();
        myPhone2.setOwner(owner);

        scanner.close();

        display(myPhone1);
        display(myPhone2);



        myPhone1.dial(myPhone2.getPhoneNumber());
        myPhone2.dial(myPhone1.getPhoneNumber());


    }

    public static void display(CellPhone phone){
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Phone Model: " + phone.getModel());
        System.out.println("Phone Carrier: " + phone.getCarrier());
        System.out.println("Phone Number: " + phone.getPhoneNumber());
        System.out.println("Owner: " + phone.getOwner());

    }

}

