package org.example;

import java.util.Scanner;

public class App {
  public static int getInput(int lowerBound, int upperBound, String prompt, String errorMessage) {
    Scanner scanner = new Scanner(System.in);
    int value;

    while (true) {
      System.out.println(prompt);

      if (scanner.hasNextInt()) {
        value = scanner.nextInt();

        if (value >= lowerBound && value <= upperBound) {
          return value;
        } else {
          System.out.println(errorMessage);
        }
      } else {
        System.out.println(errorMessage);
        scanner.next();
      }
    }
  }

  public static void main(String[] args) {
    int chosenValue = getInput(10, 100, "Please enter a value between 10 and 100:", "Your value is invalid");
    System.out.println("The value chosen by the user is " + chosenValue);

    int chosenValue2 = getInput(-5, 5, "Please enter a value between -5 and 5:", "Invalid! Try again.");
    System.out.println("The value chosen by the user is " + chosenValue2);

    int chosenValue3 = getInput(1, 3, "Pick a number between 1 and 3:", "Nope, that's not allowed.");
    System.out.println("The value chosen by the user is " + chosenValue3);
  }
}
