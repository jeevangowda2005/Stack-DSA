import java.util.*;
public class NextGreaterElement {
    public static void nextGreater(int arr[]){
        Stack <Integer> s = new Stack<>();
        int ng[]=new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
            while(!s.isEmpty() && s.peek()<=arr[i]){
                s.pop();
            }
            if (s.isEmpty()){
                ng[i]=-1;
            }else{
                ng[i]=s.peek();
            }
            s.push(arr[i]);
        }
        for(int i=0;i<ng.length;i++){
            System.out.print(ng[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[]={6, 8, 0, 1, 3};
        nextGreater(arr);
    }
}