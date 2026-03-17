import java.util.Scanner;
import java.util.Stack;

public class Bai_03 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        if (input.isEmpty()){
            System.out.println("Loi: chuoi khogn duoc de trong");
            return;
        }

        Stack<Character> stack = new Stack<>();

        boolean isValid = true;

        for (char c : input.toCharArray()){
            if (c == '(' || c == '{' || c == '['){
                stack.push(c);
                // neu co ki tu ( hoac { hoac [ => push vao stack
            } else if (c == ')' || c == '}' || c == ']'){
                if (stack.isEmpty()){
                    isValid = false; // neu stack trong false
                    break;
                }
                char top = stack.pop(); // pop phan tu o tren dau stack xem co khop khong
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
                    // neu ki tu la ) va top la ( hoac ki tu la } va top la { hoac ki tu la ] va top la [
                    isValid = false; // => khong khop => false (khong hop le)
                    break;
                }
            }
        }

//        System.out.println("Stack: " + stack);

        if (!stack.isEmpty()){
            isValid = false;
        }
        if (isValid){
            // isValid = true tra ve chuoi hop le
            System.out.println("Hop le");
        } else {
            System.out.println("Khong hop le");
        }
    }
}