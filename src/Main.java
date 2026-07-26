import java.util.*;

public class Main {
    public static void main(String[] args) {
       ArrayList<Integer> originalList =new ArrayList<>(Arrays.asList(8,5,19,12,7));
       for(Integer num:originalList){
           if(Collections.max(originalList)>num){
               System.out.println(num);
           }
       }
    }
}