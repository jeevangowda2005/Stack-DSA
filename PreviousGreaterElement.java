import java.util.*;
public class PreviousGreaterElement {
    public static void pgl(int arr[]){
        int ans[]=new int[arr.length];
        Stack<Integer> s = new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!s.isEmpty() && s.peek()<=arr[i]){
                s.pop();
            }
            if (s.isEmpty()){
                ans[i]=-1;
            }else{
                ans[i]=s.peek();
            }
            s.push(arr[i]);
        }
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[]={10, 4, 2, 20, 40, 12, 30};
        pgl(arr);
    }
}