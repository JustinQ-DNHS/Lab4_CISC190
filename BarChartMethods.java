import java.util.Random;
/**
* Program Description
* 1) Fill in steps
*
* @author Name, optional email
* @version v1.0
* @since date
*/
public class BarChartMethods
{ //Remove _Starter.
    public static void main (String[] args) {
        // Declare variables
        int first, second, third;
        ////generate and assign random numbers section
        Random randomNum = new Random();
        first = randomNum.nextInt(1000);
        second = randomNum.nextInt(1000);
        third= randomNum.nextInt(1000);
        //Prints out numbers
        System.out.printf("Number 1 is %d\nNumber 2 is %d\nNumber 3 is%d", first, second, third);
        System.out.println();
        ////Bar Chart Section
        //Print out NUMBER BAR CHART as a header
        System.out.println("NUMBER BAR CHART\n---------------------------------");
        printStars(first);
        printStars(second);
        printStars(third);
    }////end main()
/**
* Accepts int input and prints stars
* @param input - number of stars to print out
*/
    public static void printStars(int input){
        if (input<100) {
            System.out.println("Stars < 100");
        } else {
            for (int i = 0; i < input / 100; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }////end printStars()
}////end Grades
