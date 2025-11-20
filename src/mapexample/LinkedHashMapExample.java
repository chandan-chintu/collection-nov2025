package mapexample;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {
    public static void main(String[] args) {

        Map<Integer, String> map1 = new LinkedHashMap<>();

        map1.put(105,"Guava");
        map1.put(107,"Apple");
        map1.put(110,"Grapes");
        map1.put(109, "Grapes");
        map1.put(null,"Orange");
        map1.put(103,"Pomegranate");
        map1.put(101,null);
        map1.put(110,"Pineapple");// old value gets removed and new value gets added
        map1.put(null,"Apple");// old value gets removed and new value gets added

        System.out.println("map1 is : "+map1);

        map1.remove(109);
        System.out.println("map1 is : "+map1);

        System.out.println("traverse using foreach - entryset");
        for(Map.Entry m1 : map1.entrySet()){
            System.out.println(m1.getKey()+"------"+m1.getValue());
        }
        System.out.println("traverse using foreach - keyset");
        for(Integer k1 : map1.keySet()){
            System.out.println(k1+"------"+map1.get(k1));
        }
    }
}
