public class Count {
    public static void main(String[] args) {
        int arr[] = {1,20,3,40};
        int even=0;
        int odd =0;
        for(int i=0;i<4;i++){
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("the count of even:"+even);
        System.out.println("the count of odd:"+odd);
    }
}
