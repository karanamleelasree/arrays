
package Task4;

public class LongestConsecutive {
    public static void main(String[] args) {

        int arr[] = {100, 4, 200, 1, 3, 2, 5};

        int maxLength = 0;
        int start = 0;

        for (int i = 0; i < arr.length; i++) {

            int current = arr[i];
            int count = 1;

            while (true) {

                boolean found = false;

                for (int j = 0; j < arr.length; j++) {

                    if (arr[j] == current + 1) {
                        current++;
                        count++;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    break;
                }
            }

            if (count > maxLength) {
                maxLength = count;
                start = arr[i];
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < maxLength; i++) {
            System.out.print(start + i);

            if (i < maxLength - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Length: " + maxLength);
    }
}
// optimized code

package Task4;

import java.util.HashSet;

public class LongestConsecutive {
    public static void main(String[] args) {

        int arr[] = {100, 4, 200, 1, 3, 2, 5};

        HashSet<Integer> set = new HashSet<>();

        for (int x : arr) {
            set.add(x);
        }

        int maxLength = 0;
        int start = 0;

        for (int x : set) {

            if (!set.contains(x - 1)) {

                int current = x;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                if (count > maxLength) {
                    maxLength = count;
                    start = x;
                }
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < maxLength; i++) {
            System.out.print(start + i);

            if (i < maxLength - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Length: " + maxLength);
    }
}
