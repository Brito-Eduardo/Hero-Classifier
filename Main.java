import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Hello and welcome!");

        System.out.println("Enter your hero name!");
        String name = scanner.nextLine();

        System.out.println("Enter the experience of the hero: ");
        int xp = scanner.nextInt();

        String level;

        if (xp < 1000){
            level = "Silver";

        } else if (xp <= 2000){
            level = "Bronze";

        } else if (xp <= 5000){
            level = "Silver";

        } else if (xp <= 7000){
            level = "Gold";

        } else if (xp <= 8000){
            level = "Platinum";

        } else if (xp <= 9000){
            level = "Ascending";

        } else if (xp <= 10000){
            level = "Immortal";

        } else {
            level = "Radiant";
        }

        System.out.println("The Hero named: " + name + " is at the level of " + level);
    }
}