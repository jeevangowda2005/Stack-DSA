import java.util.*;
public class ReverseString {
    public static String reverse(String str){
        Stack<Character> s = new Stack<>();
        for (int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            s.push(ch);
        }
        StringBuilder sb = new StringBuilder("");
        while(!s.isEmpty()){
            sb.append(s.peek());
            s.pop();
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string:");
        String str = sc.nextLine();
        System.out.println(reverse(str));
    }
}