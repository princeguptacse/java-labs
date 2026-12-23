import java.util.*;

public class Ques5 {
    public static int calPoints(String[] ops) {
        Stack<Integer> st = new Stack<>();

        for (String s : ops) {
            if (s.equals("C")) {
                st.pop();
            } else if (s.equals("D")) {
                st.push(st.peek() * 2);
            } else if (s.equals("+")) {
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a + b);
            } else {
                st.push(Integer.parseInt(s));
            }
        }

        int sum = 0;
        while (!st.isEmpty()) {
            sum += st.pop();
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        String[] ops = new String[n];
        for (int i = 0; i < n; i++) {
            ops[i] = sc.next();
        }

        System.out.println(calPoints(ops));
        sc.close();
    }
}
