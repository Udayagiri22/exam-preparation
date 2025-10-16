package snippets;

import java.util.ArrayList; 

import java.util.Collections; 

 

public class sortlist { 

    public static void main(String[] args) { 

        ArrayList<Integer> list = new ArrayList<>(); 

        list.add(10); 

        list.add(5); 

        list.add(20); 

 

        Collections.sort(list, Collections.reverseOrder()); 

        System.out.println(list); 

    } 

}  