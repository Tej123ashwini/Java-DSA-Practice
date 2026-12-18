
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class nextgreaterelement2 {

    public static int[] greaterElement(int[] nums) {

        int n= nums.length;
        int[] res = new int[n];
        Arrays.fill(res,-1);
        Stack<Integer> st = new Stack<>();

        for(int i=0;i < 2*n;i++) {
            int index = i % n;
            while(!st.isEmpty() && nums[st.peek()] < nums[index]) {
                int prev = st.pop();
                res[prev] = nums[index];
            }
            if(i < n){
                st.push(index);
            }
        }
        return res;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the size of the array :");
        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.println("enter the array :");
        for(int i=0;i<n;i++) {
            nums[i] = sc.nextInt();
        }
        
        int[] result = greaterElement(nums);

        System.out.println("Final result: " + Arrays.toString(result));


    }
}
