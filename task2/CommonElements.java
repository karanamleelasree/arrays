
package Task2;

public class CommonElements {
    public static void main(String[] args) {

        int arr1[] = {10, 20, 30, 40, 50};
        int arr2[] = {20, 40, 60, 80, 10};

        System.out.println("Common elements are:");

        for (int i = 0; i < arr1.length; i++) {

            boolean found = false;

            for (int j = 0; j < arr2.length; j++) {

                if (arr1[i] == arr2[j]) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.println(arr1[i]);
            }
        }
    }
}
