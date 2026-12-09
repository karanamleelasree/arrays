package Task2;

public class CountOccurences {
    public static void main(String[] args) {
        int arr[] ={10,20,10,40,10,30};
        int key = 10;
        int count =0;
        for(int i=0;i<4;i++){
            if(arr[i]==key){
                count++;
            }
        }
        System.out.println("the "+key+ "appears" +count+ "times");
    }
}
