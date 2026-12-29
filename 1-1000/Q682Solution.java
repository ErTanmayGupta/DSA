import java.util.*;

public class Q682Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String[] operations = sc.nextLine().split(" ");
        System.out.println(calPoints(operations));
    }

    public static int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < operations.length; i++){
            String curr = operations[i];
            if(curr.equals("+")){
                int top1 = st.pop();
                int top2 = st.peek();
                int sum = top1 + top2;
                st.add(top1);
                st.add(sum);
            }
            else if(curr.equals("C")){
                st.pop();
            }
            else if(curr.equals("D")){
                int pre = st.peek();
                st.push(pre * 2);
            }
            else{
                int ele = Integer.parseInt(curr);
                st.push(ele);
            }
        }

        int FinSum = 0;
        while(!st.isEmpty()){
            FinSum += st.peek();
            st.pop();
        }

        return FinSum;
    }
}
