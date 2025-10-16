//- List → Like a row of students in roll number order. You can call roll number 3 directly.
//- Set → Like a guest list for a wedding. No duplicate names allowed.
//- Queue → Like a line at the ATM. First person goes first.
//- Map → Like a phonebook. You search by name (key) to get the number (value).


//group of objects ni handle cheyadaniki java lo vunna frame works 
//similR TO ARRAYS
//but size cannot be fix

import java.util.ArrayList;
import java.util.List;

//list array list,linkedlist   duplicates allow
//set  hashset tree set   no duplicates allow
//queue   fifo  priority queue array deueue
//map     keyvalues pairs store   hashmap, tree map
class collections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("red");
        colors.add("Yellow");
        System.out.println("Before removal: " + colors.size());
        System.out.println(colors.add("oo"));
System.out.println(colors.get(2));
System.out.println(colors.contains("red"));
System.out.println(colors.remove(3));
colors.clear();
System.out.println(colors);

	}

}
