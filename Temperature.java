import java.util.Scanner;
/**
* Program Description
* 1) Requests double and either c or f
* 2) Create while pit for when the letters are not c or f
* 3) Convert temperature and output
* 4) Request if the user wishes to repeat usage
*
* @author Justin Quach
* @version v1.0
* @since 9/27/25
*/
public class Temperature{ //Remove _Starter.
    public static void main (String[] args)
    {
        // Declaring variables
        double inputTemp, output;
        char inputUnit;
        Scanner input = new Scanner(System.in);
        do { 
            System.out.print("Enter a whole number, a space, then either C or F\n");
            inputTemp = input.nextDouble();
            inputUnit = input.next().toLowerCase().charAt(0);
            while (inputUnit != 'c' && inputUnit != 'f') {
                System.out.print("Enter C or F");
                inputUnit = input.next().toLowerCase().charAt(0);
            }
        if (inputUnit == 'c') {
            output = (((inputTemp * 9) / 5) + 32);
            System.out.printf("%.1f F\n", output);
        } else {
            // Convert to Faghrenheit
            output = (((inputTemp - 32) * 5) / 9);
            System.out.printf("%.1f C\n", output);
        }
        System.out.print("Continue? (y/n) ");
        } while (input.next().toLowerCase().charAt(0) == 'y');
    }//// end main ()
}//// end class
