import java.util.Scanner;
/**
* Program Description
* 1) Take input for width
* 2) Create top half of diamond
* 3) Create bottom half of diamond
*
* @author Justin Quach
* @version v1.0
* @since 9/27/25
*/
public class Stars
{ //Remove _Starter.
    public static void main (String args[])
    {
        // Declaring variables
        int width, line, spaces, stars;
        System.out.print("Enter width for diamond: ");
        Scanner input = new Scanner(System.in);
        width = input.nextInt();
        width = (width % 2 == 0) ? width + 1 : width;
        // Top half of daimond
        for (line = 1, spaces = (width / 2) - 1; line <= width / 2; line++, spaces--) {
            for (int i = 0 ; i <= spaces; i++){ //this is for spaces
                System.out.print(" ");
            }
            for (stars = 1; stars <= ((line * 2) - 1); stars++){ //this is for stars
                System.out.print("*");
            }
            System.out.println(""); //this gets to next line
        }
        ////bottom half
        for (line = (width / 2) + 1, spaces = 0; line > 0; line--, spaces++){ 
            for (int i = 0; i < spaces; i++){ //this is for spaces
                System.out.print(" ");
            }
            for (stars = 1; stars <= ((line*2) - 1); stars++){ //this is for stars
                System.out.print("*");
            }
            System.out.println(""); //this gets to next line
        }
    } ////end main()
} ////end class
