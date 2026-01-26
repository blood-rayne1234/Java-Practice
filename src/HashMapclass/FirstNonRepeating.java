package HashMapclass;

import java.util.HashMap;

class FirstNonRepeating {
    public String nonRepeating(String s){
        HashMap<Character,Integer> map = new HashMap<>();
        //swiss
         for(char c : s.toCharArray()){
             map.put(c,map.getOrDefault(c,0)+1);
         }

        for (char c : s.toCharArray()) {
            if (map.get(c) == 1) {
                return String.valueOf(c);
            }
        }

        return "-1 ";
    }
}
