package Task3;

public class Target {
    public static void main(String[] args) {
        int arr[] ={10,20,35,40,50,60};
        int target =90;
        boolean pairFound = false;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<i;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println("Pair found: " + arr[i] + "+ " + arr[j] + " = " + target);
                    pairFound = true;
                }
            }
        }
        if(!pairFound){
            System.out.println("no pair found...");
        }
    }
}
//optimized code

package Task3;

import java.util.HashSet;

public class Target {
    public static void main(String[] args) {

        int arr[] = {10, 20, 35, 40, 50, 60};
        int target = 90;

        HashSet<Integer> set = new HashSet<>();

        boolean pairFound = false;

        for (int i = 0; i < arr.length; i++) {

            int complement = target - arr[i];

            if (set.contains(complement)) {

                System.out.println("Pair found: " + complement + " + " + arr[i] + " = " + target);

                pairFound = true;
            }

            set.add(arr[i]);
        }

        if (!pairFound) {
            System.out.println("No pair found...");
        }
    }
}
