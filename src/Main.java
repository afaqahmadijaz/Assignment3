import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("!!!TOWER OF HANOI!!!");
        System.out.println("This code display the sequence of moves required to solve the puzzle");
        System.out.print("Enter the number of disks: ");
        int n = input.nextInt();

        System.out.println("\nThe sequence of moves for " + n + " disks:");
        towerOfHanoi(n, 'A', 'C', 'B');
    }
    public static void towerOfHanoi(int n, char from, char to, char aux) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
            return;
        }

        towerOfHanoi(n - 1, from, aux, to);
        System.out.println("Move disk " + n + " from " + from + " to " + to);
        towerOfHanoi(n - 1, aux, to, from);
    }
}