public class OddEvenCount {
    public static void main(String[] args) {
        int[] arr={2,45,3,16,8};
        int odd=0;
        int even=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even+=1;
            }else{
                odd+=1;
            }
        }
        System.out.println("odd:"+odd);
         System.out.println("even:"+even);
        
    }
}