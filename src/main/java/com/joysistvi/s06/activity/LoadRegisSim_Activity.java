package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadRegisSim_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String ussdCode;

        System.out.println("Dial *143# to access Globe Services");

        do {
            System.out.print("Enter USSD Code: ");
            ussdCode = input.nextLine();

            if (!ussdCode.equals("*143#")) {
                System.out.println("Invalid USSD Code. Please try again.");
            }

        } while (!ussdCode.equals("*143#"));

        System.out.println("\n        * Load Registration *");
        System.out.println("    [1] Go+");
        System.out.println("    [2] Go");
        System.out.println("    [3] GoEXTRA");
        System.out.println("    [4] UNLI 5G");
        System.out.println("    [5] ALLNET");
        System.out.print("Enter a choice: ");

        int choice = input.nextInt();

        String category = "";
        String[] promos = new String[3];

        switch (choice) {

            case 1:
                category = "Go+";
                promos = new String[]{"Go+99", "Go+129", "Go+149"};
                break;

            case 2:
                category = "Go";
                promos = new String[]{"Go50", "Go90", "Go120"};
                break;

            case 3:
                category = "GoEXTRA";
                promos = new String[]{"GoEXTRA99", "GoEXTRA129", "GoEXTRA149"};
                break;

            case 4:
                category = "UNLI 5G";
                promos = new String[]{"UNLI 5G 99", "UNLI 5G 149", "UNLI 5G 199"};
                break;

            case 5:
                category = "ALLNET";
                promos = new String[]{"ALLNET99", "ALLNET149", "ALLNET199"};
                break;

            default:
                System.out.println("Invalid choice. Please restart the program.");
                input.close();
                return;
        }

        System.out.println("\n        * " + category + " Promos *");

        for (int i = 0; i < promos.length; i++) {
            System.out.println("    [" + (i + 1) + "] " + promos[i]);
        }

        System.out.print("Enter a choice: ");
        int promoChoice = input.nextInt();

        if (promoChoice < 1 || promoChoice > 3) {
            System.out.println("Invalid promo choice.");
            input.close();
            return;
        }

        String selectedPromo = promos[promoChoice - 1];

        System.out.println("\n        * " + selectedPromo + " Promo *");

        if (selectedPromo.equals("Go+99")) {
            System.out.println("-> Get 8 GB for all sites + 8GB");
        } else {
            System.out.println("-> Selected promo: " + selectedPromo);
        }

        System.out.println("    [1] Subscribe");
        System.out.println("    [2] Exit");
        System.out.print("Enter a choice: ");

        int action = input.nextInt();

        if (action == 1) {
            System.out.println("\nYou are now subscribed to " + selectedPromo);
        } else if (action == 2) {
            System.out.println("\nThank you for using Globe Services!");
        } else {
            System.out.println("\nInvalid choice. Exiting program.");
        }

        input.close();
    }
}
