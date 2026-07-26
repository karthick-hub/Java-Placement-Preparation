package collections.arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class FrequencyOfElements {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 1, 3, 2, 1));

        for (int i = 0; i < list.size(); i++) {
            boolean printed = false;

            // Check if we have already seen this number before index 'i'
            for (int k = 0; k < i; k++) {
                if (list.get(k).equals(list.get(i))) {
                    printed = true;
                    break; // We found it, no need to keep checking
                }
            }

            if (printed) {
                continue; // Skip counting because we already did
            }

            int count = 0;
            // Iterate through the ENTIRE list (0 to size) to count occurrences
            for (int j = 0; j < list.size(); j++) {
                if (list.get(j).equals(list.get(i))) {
                    count++;
                }
            }

            // Print the specific element and its count
            System.out.println(list.get(i) + " -> " + count);
        }
    }
}