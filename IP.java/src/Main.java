import java.sql.*;
import java.util.*;
class Main
{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception
    {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bookmyshow","root","");
        System.out.println((con != null)?"Connection done":"Failed");

        Users user = new Users();
        Admin admin = new Admin();
        Movie.movies();

        System.out.println("------:- WELCOME TO BOOKMYSHOW -:---------");

        while(true)
        {
            System.out.println("""

                    IF YOU ARE ADMIN THEN TYPE ADMIN
                    IF YOU ARE USER  THEN TYPE USER
                    IF YOU WANT TO EXIT THEN TYPE EXIT
                    """);
            String type = sc.next();

            if(type.equalsIgnoreCase("Admin"))
            {
                boolean b = true;
                while(b){
                    System.out.println("Press 0 for Exit");
                    System.out.println("Press 1 for Admin sing up");
                    System.out.println("Press 2 for Admin login");
                    System.out.println("Enter Your choice");
                    int choice = sc.nextInt();
                    switch(choice)
                    {
                        case 0:
                            b = false;
                            break;

                        case 1:
                            admin.Sing_Up();
                            break;

                        case 2:
                            admin.Login();
                            break;

                        default :
                            System.out.println("Enter valid choice!");
                            break;
                    }
                }
            }
            else if (type.equalsIgnoreCase("User")) 
            {
                boolean b = true;
                while(b){
                    System.out.println("Press 0 for Exit");
                    System.out.println("Press 1 for user sing up");
                    System.out.println("Press 2 for user login ");
                    System.out.println("Enter Your choice");
                    int choice = sc.nextInt();
                    switch(choice)
                    {
                        case 0:
                            b = false;
                            break;
                            
                        case 1:
                            user.Sing_Up();
                            break;

                        case 2:
                            user.Login();
                            break;

                        default :
                            System.out.println("Enter valid choice!");
                            break;
                    }
                }
            }
            else if (type.equalsIgnoreCase("Exit")) 
            {
                System.out.println("THANK YOU !");
                System.exit(0);
            }
            else
            {
                System.out.println("Type only Admin/user/Exit");
            }
        }
    }
}