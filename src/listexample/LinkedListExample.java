package listexample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {
    public static void main(String[] args) {

        // declaring list
        List<Integer> list1 = new LinkedList<>() {};
        // add some lines
        // add data
        list1.add(23);
        list1.add(44);
        list1.add(67);
        list1.add(89);
        list1.add(89);
        list1.add(67);
        list1.add(90);
        list1.add(44);
        list1.add(77);
        //list1.add(null);

        System.out.println("list1 is : "+list1);
        // remove data
        list1.remove(2);
        System.out.println("list1 after removing 2nd index : "+list1);
        list1.remove(3);
        System.out.println("list1 after removing 3rd index : "+list1);
        // search data
        System.out.println("3rd index element is : "+list1.get(3));
        System.out.println("6th index element is : "+list1.get(6));

        //sort in ascending
        Collections.sort(list1);
        System.out.println("list1 after sorting in ascending : "+list1);

        Collections.sort(list1, Collections.reverseOrder());
        System.out.println("list1 after sorting in descending : "+list1);

        //size
        System.out.println("list1 size is : "+list1.size());

        // traverse using foreach
        System.out.println("traverse using foreach");
        for(int l1:list1){
            System.out.println(l1);
        }
    }
}
