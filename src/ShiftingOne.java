import java.util.Arrays;

public class ShiftingOne {
    public static void main(String[] args) {
        int arr[] = {1,0,2,0,3,0,5,0,5};
        int k=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[k]=arr[i];
                k++;
            }
        }
        while(k<arr.length){
            arr[k]=0;
            k++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
