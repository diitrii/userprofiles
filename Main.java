import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    static boolean QUIT = false;
    public static void main(String[] args) {
        //for user input
        Scanner scn = new Scanner(System.in);
        //manual entries of users into database
        User Dmitri = new User();
        Dmitri.setAge(21);
        Dmitri.setMajor("Computer Science");
        Dmitri.setName("Dmitri");

        User Jack = new User();
        Jack.setAge(20);
        Jack.setMajor("Political Science");
        Jack.setName("Jack");

        User Cody = new User();
        Cody.setAge(21);
        Cody.setMajor("Mathematics");
        Cody.setName("Cody");

        User Logan = new User();
        Logan.setAge(20);
        Logan.setMajor("Business Economics");
        Logan.setName("Logan");
        //array list that finds id based on user
        ArrayList<User> id = new ArrayList<>();
        id.add(Dmitri);
        id.add(Jack);
        id.add(Cody);
        id.add(Logan);
        //iterate through while loop
        do {
            int j = 1;
            System.out.println("User Profile System");
            System.out.println("1 - Show User List");
            System.out.println("2 - Display Profile of User");
            System.out.println("3 - Exit Program");
            System.out.print("Enter the number of the setting you wish to view: ");
            int expnum = scn.nextInt();
            switch(expnum) {
                case 1:
                    System.out.println("List of users: ");
                    for(User i : id) {
                    //for(int i = 0; i < id.size(); i++) {
                        System.out.println(j + " " + i.getName());
                        ++j;
                    }
                break;
                case 2:
                    System.out.println("Which user do you want to see a profile of?");

                       int enterednum = scn.nextInt();
                       switch(enterednum) {
                           case 1:
                               System.out.println("User: " + Dmitri.getName());
                               System.out.println("Age:  " + Dmitri.getAge());
                               System.out.println("Major: " + Dmitri.getMajor());
                               continue;
                           case 2:
                               System.out.println("User: " + Jack.getName());
                               System.out.println("Age:  " + Jack.getAge());
                               System.out.println("Major: " + Jack.getMajor());
                               continue;
                           case 3:
                               System.out.println("User: " + Cody.getName());
                               System.out.println("Age:  " + Cody.getAge());
                               System.out.println("Major: " + Cody.getMajor());
                               continue;
                           case 4:
                               System.out.println("User: " + Logan.getName());
                               System.out.println("Age:  " + Logan.getAge());
                               System.out.println("Major: " + Logan.getMajor());
                               continue;
                       }
                       break;
                case 3:
                    QUIT = true;
                break;
                default:
                    System.out.println("Error: Could not find component.");

            }
        } while(!QUIT);

    }
}