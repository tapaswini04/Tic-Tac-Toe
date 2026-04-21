package org.example;

import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {
        // Calls the method and captures the returned value
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
    }

    /**
     * Reads an integer slot value from the user.
     * Input: Scanner object
     * Output: Slot number (1-9)
     */
    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");

        // Directly reading the integer as per instructions
        int slot = scanner.nextInt();

        return slot;
    }
}
