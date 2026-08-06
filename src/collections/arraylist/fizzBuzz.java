package collections.arraylist;

import java.util.ArrayList;

public class fizzBuzz {
    public static void main(String[] args) {
        ArrayList<String> ans = new ArrayList<>();
        int n =15;

        for(int i =1;i<=n;i++){
            ans.add(
                    (i%15==0)? "FizzBuzz":
                            (i%5==0)? "Buzz":
                                    (i%3==0)? "Fizz":String.valueOf(i)

            );
        }
        System.out.println(ans);
    }
}
