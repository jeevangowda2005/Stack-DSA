import java.util.*;
public class DailyTemperature {
    public static void dailyTemp(int arr[]){
        int arr1[]=new int[arr.length];
        Stack<Integer> s = new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!s.isEmpty() && arr[s.peek()]<=arr[i]){
                s.pop();
            }
            if (s.isEmpty()){
                arr1[i]=0;
            }else{
                arr1[i]=s.peek()-i;
            }
            s.push(i);
        }
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[]={73,74,75,71,69,72,76,73};
        dailyTemp(arr);
    }
}