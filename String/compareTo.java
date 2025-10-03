package String;

public class compareTo {
    public static void main(String[] args) {
        String s1 = "hardik";
        String s2 = "harshit";
        
        // Check if strings have same length
        if(s1.length() != s2.length()) {
            System.out.println("Strings are not equal (different lengths)");
            System.out.println("Length difference: " + Math.abs(s1.length() - s2.length()));
            return;
        }
        
        boolean isEqual = true;
        int difference = 0;
        int firstDifferenceIndex = -1;
        
        // Compare character by character
        for(int i = 0; i < s1.length(); i++){
            if(s1.charAt(i) != s2.charAt(i)){
                isEqual = false;
                // Calculate ASCII difference
                difference = s1.charAt(i) - s2.charAt(i);
                firstDifferenceIndex = i;
                break; // Exit on first difference found
            }
        }
        
        // Print results
        System.out.println("String 1: " + s1);
        System.out.println("String 2: " + s2);
        System.out.println("Are strings equal? " + isEqual);
        
        if(!isEqual) {
            System.out.println("First difference at index: " + firstDifferenceIndex);
            System.out.println("Character difference: '" + s1.charAt(firstDifferenceIndex) + 
                             "' vs '" + s2.charAt(firstDifferenceIndex) + "'");
            System.out.println("ASCII difference: " + difference);
            
            if(difference < 0) {
                System.out.println("String 1 comes before String 2 lexicographically");
            } else {
                System.out.println("String 1 comes after String 2 lexicographically");
            }
        }
        
        // Bonus: Using built-in compareTo method
        System.out.println("\nUsing built-in compareTo(): " + s1.compareTo(s2));
    }
}
