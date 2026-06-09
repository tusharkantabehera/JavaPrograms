package org.example;

import java.util.HashMap;
import java.util.Map;

public class StringCaseProgram {
    public static void main(String[] args) {
//        findCapitalLetters_stringArray();
        findCapitalsCount();
    }
    static void findCapitalLetters_stringArray(){
        String[] words = {"Apple", "banana", "CHerry", "dAtE"};
        int counter = 0;
        System.out.print("Capital letters are: ");
        for(String word:words){
            for (int i = 0; i < word.length(); i++) {
                if(Character.isUpperCase(word.charAt(i))){
                    System.out.print(word.charAt(i)+",");
                    counter++;
                }
            }
        }
        System.out.println("\nCapital letters counts are: "+counter);
    }

    static void findCapitalsCount(){
        String sentence = "NASA and ESA are space agencies.";
        Map<Character,Integer> count = new HashMap<>();
        for(int i=0;i<sentence.length();i++){
            if(Character.isUpperCase(sentence.charAt(i))){
                count.put(sentence.charAt(i),count.getOrDefault(sentence.charAt(i),0)+1);
            }
        }
        System.out.println(count);
    }
}
