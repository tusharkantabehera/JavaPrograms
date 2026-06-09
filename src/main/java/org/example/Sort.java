package org.example;

import java.util.Arrays;

public class Sort {
    public static void main(String[] args) {
        sortStringArray();
        sortStringArray_forLoop();      //Buble sort
        sortNumberArray_forLoop();
    }
    static void sortStringArray(){
        // Define an array of strings
        String[] words = {"banana", "apple", "cherry", "date", "elderberry"};

        // Sort the array in ascending (alphabetical) order
        Arrays.sort(words);

        // Print the sorted array
        System.out.println("Sorted Words: " + Arrays.toString(words));
        System.out.println("Sorted Words: " + words);
    }
    static void sortStringArray_forLoop(){
        // Define an array of strings
        String[] words = {"banana", "apple", "cherry", "date", "elderberry"};

       for(int i=0;i<words.length-1;i++){
           for(int j=0;j< words.length-1-i;j++){
               if(words[j].compareTo(words[j+1])>0){
                   String temp = words[j];
                   words[j] =words[j+1];
                   words[j+1] =temp;
               }
           }
       }
        for(String word:words){
            System.out.print(word+",");
        }
    }
    static void sortNumberArray_forLoop(){
        // Define an array of numbers
        int[] words = {5,3,6,12,2,7};

        for(int i=0;i<words.length-1;i++){
            for(int j=0;j< words.length-1-i;j++){
                if(words[j]>words[j+1]){
                    int temp = words[j];
                    words[j] =words[j+1];
                    words[j+1] =temp;
                }
            }
        }
        System.out.print("\n");
        for(int word:words){
            System.out.print(word+",");
        }
    }
}
