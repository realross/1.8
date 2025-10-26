

import java.util.Scanner;

class Program {


    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("ГОНИ число ");
        int num = in.nextInt();

        System.out.printf("Вы ввели число: %d \n", num);
        in.close();

    }
}