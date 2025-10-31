package com.appln;
import java.util.*;
public class FrequencyChecker {
    public static void main(String[] args) {
      Scanner scan=new Scanner(System.in);
      int n=scan.nextInt();
      String s=String.valueOf(n);
      LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
      for(int i=0;i<s.length();i++){
        if(map.containsKey(s.charAt(i))){
          Integer a=map.get(s.charAt(i));
          map.replace(s.charAt(i),a+1);
        }
        else{
          map.put(s.charAt(i),1);
        }
      }
      for(Character key:map.keySet()){
        System.out.println(key+" comes "+map.get(key)+" times");
      }
  }
}
