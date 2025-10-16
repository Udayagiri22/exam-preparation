package snippets;

import java.util.ArrayList; 

import java.util.Collections; 

 

public class searchlist { 

    public static void main(String[] args) { 

        ArrayList<Integer> list = new ArrayList<>(); 

        list.add(30); 

        list.add(10); 

        list.add(20); 

        Collections.sort(list);

        int index = Collections.binarySearch(list, 20); 

        System.out.println(index); 

    } 

} 