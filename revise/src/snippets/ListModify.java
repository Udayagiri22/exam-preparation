package snippets;

import java.util.ArrayList;
import java.util.Iterator; 



public class ListModify { 

    public static void main(String[] args) { 

        ArrayList<Integer> numbers = new ArrayList<>(); 

        numbers.add(2); 

        numbers.add(4); 

        numbers.add(5); 

        numbers.add(6); 

 

        //for (Integer num : numbers) { 
        Iterator<Integer> it = numbers.iterator();

        while (it.hasNext()) {
            int num = it.next();


            if (num % 2 == 0) { 

                it.remove(); 

            } 

        } 

 

        System.out.println(numbers); 

    } 

} 
