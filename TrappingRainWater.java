import java.util.*;
public class Main {
    public static int trap(int[] arr) {

        Stack<Integer> st = new Stack<>();
        int water = 0;

        for(int i = 0; i < arr.length; i++) {

            while(!st.isEmpty() && arr[i] > arr[st.peek()]) {

                int mid = st.pop();

                if(st.isEmpty()) {
                    break;
                }

                int left = st.peek();
                int width = i - left - 1;

                int height = Math.min(arr[i], arr[left]) - arr[mid];

                water = water + (width * height);
            }

            st.push(i);
        }

        return water;
    }

    public static void main(String[] args) {

        int arr[] = {4,2,0,6,3,2,5};

        int ans = trap(arr);

        System.out.println(ans);
    }
}