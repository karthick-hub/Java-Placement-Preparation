package collections.arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class removeDuplicates {
    public static void main(String[] args) {
        ArrayList<Integer> originalList = new ArrayList<>(Arrays.asList(10,20,10,30,20));
        ArrayList<Integer> uniqueList = new ArrayList<>();

        for(Integer numbers : originalList){
            if(!uniqueList.contains(numbers)){
                uniqueList.add(numbers);
            }
        }
        System.out.println(uniqueList);
    }
}
