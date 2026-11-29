import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
public class ContactBook{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Map<String, String> contacts = new HashMap<>();

        while(true){
            System.out.println("1.Save Contact");
            System.out.println("2.Search Contact ");
            System.out.println("3.Display all contacts");
            System.out.println("4.exit. ");

            System.out.print("Enter the choice:  ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1 :
                    System.out.print("Enter the name:  ");
                    String name = sc.nextLine().trim();

                    System.out.print("Enter the phone number: ");
                    String number = sc.nextLine().trim();

                    contacts.put(name, number);
                    System.out.println("Contact saved..");
                    break;
                case 2:
                    System.out.print("Enter the name to look up: ");
                    String searchname = sc.nextLine().trim();
                    if(searchname == null){
                        System.out.println("No name is found...");

                    } else {
                        System.out.println(searchname + ".  " + contacts.get(searchname));
                    }
                case 3:
                    if(contacts.isEmpty()){
                        System.out.println("NO phone number is saved...");
                    } else {
                        for(Map.Entry<String, String> contact : contacts.entrySet()){
                            System.out.println(contact.getKey() + ":" + contact.getValue());
                        }
                    }
                    break;
                case 4:
                    System.out.println("Exiting....");
                    return;
                default :
                System.out.println("Invalid choice.....");

            }
        }
    }
}