import java.util.Scanner;
/**
* Program Description
* 1) Receive input from user
* 2) Flip word using for loop
* 3) Check if word is same when flipped
* 4) Out whether or not word is same
* 5) Restart while loop until the word is equal to quit
* 6) Ask whether or not a new loop is wanted
*
* @author Justin Quach
* @version v1.0
* @since 9/27/25
*/
public class ReverseWord { //Remove _Starter.
    public static void main (String[] args)
    {
        // Declaring variables
        String word, remaining, combined, flipped;
        char fLetter;
        Scanner input = new Scanner(System.in);
        do { 
            System.out.print("Enter words seperated by a space ending with the word quit:\n");
            word = input.next();
            while (!(word.equals("quit"))) {
                combined = "";
                flipped = "";
                fLetter = word.charAt(0);
                remaining = word.substring(1);
                combined = remaining + fLetter;
                for (int i = word.length() - 1; i > 0; i--) {
                    flipped += combined.charAt(i);
                }
                if (flipped.equals(word)) {
                    System.out.println(word + " works");
                } else {
                    System.out.println(word + " does not work");
                }
                word = input.next();
            }
            System.out.print("Continue? (y/n)");
        } while (input.next().toLowerCase().charAt(0) == 'y');
    }
}

