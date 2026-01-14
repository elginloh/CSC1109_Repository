package main.UI;

import java.util.Scanner;

public class Menu {
        public void showDefaultMenu() {
                System.out.println("1. Account Creation\n2. Login Account\n0. Exit Application");
                Scanner input = new Scanner(System.in);
                int choice = input.nextInt();
                switch (choice) {
                        case 1:
                                System.out.println("Lead to Account Service for Creation");
                                break;
                        case 2:
                                System.out.println("Lead to Account Service for Login");
                                break;
                        case 0:
                                System.exit(0);
                                break;
                        default:
                                System.out.println("Invalid choice");
                }
        }

        public void AccountCreation() {

        }

        public void showCharacterMenu() {
                System.out.println("1. Profile\n2. etc\n0. Exit");
                Scanner input = new Scanner(System.in);
                int choice = input.nextInt();
                switch (choice) {
                        case 1:
                                System.out.println("Profile selected");
                                break;
                        case 2:
                                System.out.println("etc selected");
                                break;
                        case 0:
                                System.out.println("Exiting");
                                break;
                        default:
                                System.out.println("Invalid choice");
                }
        }

        public void showGameMenu() {
                System.out.println("1. Profile\n2. etc\n0. Exit");
                Scanner input = new Scanner(System.in);
                int choice = input.nextInt();
                switch (choice) {
                        case 1:
                                System.out.println("Profile selected");
                                break;
                        case 2:
                                System.out.println("etc selected");
                                break;
                        case 0:
                                System.out.println("Exiting");
                                break;
                        default:
                                System.out.println("Invalid choice");
                }
        }
}
