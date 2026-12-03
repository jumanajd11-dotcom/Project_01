import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

//Practice 1:

        int[][] array;

        array = new int[1][3];

        array[0][0] = 7;
        array[0][1] = 3;
        array[0][2] = 5;

        System.out.println("array[0][0]= " + array[0][0]);
        System.out.println("array[0][1]= " + array[0][1]);
        System.out.println("array[0][2]= " + array[0][2]);
        System.out.println(" ");

//Practice 2:

        int[][] array2 = {{2, 4}, {3, 1}};

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(array2[i][j] + "");
                System.out.println(" ");
            }
        }

//Practice 3: input from user.

        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of Row");
        int row = input.nextInt();

        System.out.println("Enter number of Col");
        int col = input.nextInt();

        int[][] array3 = new int[row][col];
        System.out.println("Enter element of Array");

        for (int m = 0; m < row; m++) {
            for (int n = 0; n < col; n++) {
                array3[m][n] = input.nextInt();
            }
        }
        int even = 0;
        int odd = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(array3[i][j] + " ");
                if (array3[i][j] % 2 == 0) {
                    even++;
                } else {
                    odd++;
                }
            }
            System.out.println(" ");
        }
        System.out.println("Even number is : " + even);
        System.out.println("Odd number is : " + odd);
    }
}
