package collections.arraylist;
import java.util.*;
public class secondLargest {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(8, 5, 19, 12, 7));

        int largest =Integer.MIN_VALUE;

        int secondlargest = Integer.MIN_VALUE;

        for(int num: list){

            if(num>largest){
                secondlargest =largest;
                largest =num;
            }
            else if (num>secondlargest&&num!=largest) {
                secondlargest = num;

            }
        }
        System.out.println(secondlargest);
    }
}
