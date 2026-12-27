import java.util.*;

public class Ques8 {
    static String removeOuter(String s) {
        StringBuilder ans = new StringBuilder();
        int count = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (count > 0) {
                    ans.append(c);
                }
                count++;
            } else {
                count--;
                if (count > 0) {
                    ans.append(c);
                }
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(removeOuter(s));
        sc.close();
    }
}
