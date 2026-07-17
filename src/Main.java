import java.util.*;
public class Main{
    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);
        int add;

        System.out.println("Enter the length of # you wanna add: ");
        add = scanner.nextInt();
        scanner.nextLine();
        int [] numbers = new int [add];

        System.out.println("Enter the numbers you wanna add");
        for (int i = 0; i <add ; i++){

            numbers[i] = scanner.nextInt();

        }

        System.out.println(add(numbers));
        scanner.close();
    }
    static int add (int... numbers){
        int sum = 0;
        for (int number: numbers){
            sum += number;
        }
        return sum;
    }

}