/* Exercise 5.25
Modify the application you wrote for Question 5.24 to read an odd number in the range 1 to 19, which will specify the number of row in the diamond. Your program should then display a diamond of the appropriate size.
*/

import java.util.Scanner;

public class DiamondPrintMod {

    public static void main(String[] args) {
        int n;
        Scanner input = new Scanner(System.in);

        do {
            System.out.print("Insert an ODD number BETWEEN 1 and 19: ");
            n = input.nextInt();
        } while (n < 1 || n > 19 || n % 2 == 0);


        for (int i = 1; i <= (n + 1) / 2; i++) {
            for (int j = 0; j < (n / 2) - (i - 1); j++) {
                System.out.print(' ');
            }
            for (int j = 0; j < 2 * i - 1; j++){
                System.out.print('*');
            }

            System.out.println();
        }

        for (int i = (n + 1)/2 - 1; i >= 1; i--) {
            for (int j = 0; j < (n / 2) - (i - 1); j++) {
                System.out.print(' ');
            }
            for (int j = 0; j < 2 * i - 1; j++) {
                System.out.print('*');
            }

            System.out.println();
        }

        input.close();
    }
}