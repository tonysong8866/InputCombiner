/*
 A small Java program that reads inputs from the user (numbers and/or letters)
 and then combines them together.

 - Type entries one per line.
 - Type "done" (case-insensitive) to finish input and see the combined results.
*/
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CombineInputs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> inputs = new ArrayList<>();
        double numericSum = 0.0;
        boolean hasNumeric = false;

        System.out.println("Enter inputs (numbers or letters). Type 'done' to finish.");

        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine();
            if (line == null) break;
            line = line.trim();
            if (line.equalsIgnoreCase("done")) break;
            if (line.isEmpty()) continue;

            inputs.add(line);

            // Try parsing as a number (integer or decimal). If it parses, add to sum.
            try {
                double val = Double.parseDouble(line);
                numericSum += val;
                hasNumeric = true;
            } catch (NumberFormatException e) {
                // not a number — that's fine, we still store it as text
            }
        }

        scanner.close();

        // Combine inputs in different ways
        String concatNoSpaces = String.join("", inputs);
        String concatWithSpaces = String.join(" ", inputs);

        System.out.println("\nResults:");
        System.out.println("All inputs: " + inputs);
        System.out.println("Concatenated (no spaces): " + concatNoSpaces);
        System.out.println("Concatenated (with spaces): " + concatWithSpaces);
        if (hasNumeric) {
            System.out.println("Sum of numeric inputs: " + numericSum);
        } else {
            System.out.println("No numeric inputs were detected.");
        }
    }
}
