import java.util.LinkedList;

import addTwoNumbers.AddTwoNumbers;

public class LeetCode {
  public static void main(String[] args) {
    callAddTwoNumbers();
  }

  public static void callAddTwoNumbers() {
    LinkedList inputOne = new LinkedList<>();
    LinkedList inputTwo = new LinkedList<>();
    LinkedList output = AddTwoNumbers.addTwoNumbers(inputOne, inputTwo);
    System.out.println(String.format("Input 1: %s, Input 2: %s, Output: %s", inputOne, inputTwo, output));
  }
}
