package snippets;
import java.util.ArrayList; 



public class indexoftest { 

    public static void main(String[] args) { 

        ArrayList<String> list = new ArrayList<>(); 

        list.add("Apple"); 

        list.add("Banana"); 

        list.add("Cherry"); 

 

        int index = list.indexOf("Banana"); 

        System.out.println(index); 

    } 

} 