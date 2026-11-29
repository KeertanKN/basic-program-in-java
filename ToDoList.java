import java.util.ArrayList; 
import java.util.Scanner; 
public class ToDoList {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<String> task = new ArrayList<>();
        while(true){
            System.out.print("\n1. Add Task\n");
            System.out.println("2. Display");
            System.out.println("3. Exit ");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if(choice == 1){
                System.out.println("Add new Task:  ");
                task.add(sc.nextLine());
                System.out.println("Task Addded ");
            }  else if(choice == 2){
                if(task.isEmpty()){
                    System.out.println("No Task exist:  ");
                } else {
                    for(int i =0 ; i< task.size(); i++){
                        System.out.println((i+1) + "."+ task.get(i));

                    }
                }
            } else if(choice == 3) {
                System.out.println("Exiting.....");
                return;
            } else {
                System.out.println("Invalid choice!!... ");
            }
        }
    }
}