package day2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;


public class Collection {
    public static HashMap<Integer,String> mapQ(){
        HashMap<Integer,String> hm = new HashMap<>();
        hm.put(1,"luffy");
        hm.put(2,"nami");
        hm.put(3,"sanji");

        System.out.println(hm.get(1));
        return hm;


    }

    public static void main(String[] args) {
        HashSet<String> hs = new HashSet<String>();
        hs.add("hello");
        hs.add("geeks");
        hs.add("for");
        hs.add("geeks");

        Iterator<String> itr = hs.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }

        HashMap<Integer,String> mymap = mapQ();
        for(Map.Entry<Integer,String> e : mymap.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
