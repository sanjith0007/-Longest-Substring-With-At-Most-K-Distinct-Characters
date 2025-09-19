import java.util.HashMap;
import java.util.Map;

public class longestSubstringWithKCharacters {
    public static void main(String[] args) {
        String s="aaabbccd";
        int k=2;
        Map<Character,Integer>map=new HashMap<>();
        int l=0;
        int r=0;
        int maxlen=0;
        while(r<s.length()){
            char rc=s.charAt(r);
           map.put(rc,map.getOrDefault(rc,0)+1);
           if(map.size()>k){
            char lc=s.charAt(l);
            map.put(lc,map.get(lc)-1);
            if(map.get(lc)==0){
             map.remove(lc);
            }
            l++;
           }
           if(map.size()<=k){
            int len=r-l+1;
            if(len>maxlen){
                maxlen=len;
            }
           }
           r++;
       }
       System.out.println(maxlen);
    }
}
