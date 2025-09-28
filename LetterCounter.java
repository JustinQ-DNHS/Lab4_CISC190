import java.util.Scanner;
/**
 * Pseudocode:
 * 1) Request a sentence
 * 2) Request a char
 * 3) Use a for loop to compare each letter in sentence to letter
 * 4) Increase counter if letter is equal to char at index
 * 5) Return sentence and count of letters in sentence
 *
 * @author Justin Quach
 * @version v1.0
 * @since 9/27/25
 */
public class LetterCounter
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a String: ");
        // Create sentence
        String sentence = input.nextLine();
        System.out.print("Enter the char to be assessed: ");
        // Create letter
        char letter = input.nextLine().charAt(0);
        // Compare
        int counter = 0;
        for (int i = 0; i < sentence.length(); i++) {
            counter = (sentence.charAt(i) == letter) ? counter + 1 : counter;
        }
        System.out.println("In the phrase: " + sentence);
        System.out.println("There are " + counter + " " + letter);
    }
}