import java.util.Scanner;
import java.util.Random;
public class rackpaperscissors {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        String[] choice = {"rock", "paper", "Scissor"};
        System.out.print("Enter the choice(Rock, Paper, Scissor):  ");
        String player = sc.nextLine().trim().toLowerCase();

        if( !player.equals("rock") && !player.equals("paper") && !player.equals("Scissor")){
            System.out.println("Invalid choice run the program once again");
            sc.close();
            return;
        }

        String computer = choice[rand.nextInt(choice.length)];
        System.out.println("System choice: "+ computer);
        if(player.equals(computer)){
            System.out.println("It's a tie!!  ");
        } else if (
            (player.equals("rock") && computer.equals("scissor")) ||
            (player.equals("paper") && computer.equals("rock")) ||
            (player.equals("scissor") && computer.equals("paper"))
        ){
            System.out.println("YOU WIN");
            } else {
                System.out.println("YOU LOSE, COMPUTER WIN!! ");
            }
            sc.close();
    }
}