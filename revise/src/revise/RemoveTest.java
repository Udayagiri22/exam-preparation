package revise;
import java.util.ArrayList; 

 

public class RemoveTest { 

    public static void main(String[] args) { 

        ArrayList<String> list = new ArrayList<>(); 

        list.add("A"); 

        list.add("B"); 

        list.add("C"); 

         

        for (int i = list.size()-1;i >= 0;  i--) { 

            list.remove(i); 

        } 

         

        System.out.println(list); 

    } 

} 