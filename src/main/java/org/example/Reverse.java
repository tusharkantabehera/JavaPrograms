package org.example;

public class Reverse {
    public static void main(String[] args) {
        // System.out.println(reverseString("Hello"));
        System.out.println(reverseEachWord_02("Hello world"));
    }
    static String reverseString(String str){
        String reverse="";
        for(int i=str.length()-1;i>=0;i--){
            reverse += str.charAt(i);
        }
        return reverse;
    }
    static String reverseEachWord_01(String str){
        String[] words = str.split(" ");
        String reverse_S = "";
        for(int i=0;i<words.length;i++){
            String reverse_w = "";
            for(int j=words[i].length()-1;j>=0;j--){
                reverse_w += words[i].charAt(j);
            }
            reverse_S +=reverse_w+" ";
        }
        return reverse_S;
    }
    static String reverseEachWord_02(String str){
        String[] words = str.split(" ");
        StringBuilder rev = new StringBuilder();
        for(String word:words){
            String reverse = new StringBuilder(word).reverse().toString();
            rev.append(reverse).append(" ");
        }
        return rev.toString();
    }
}
