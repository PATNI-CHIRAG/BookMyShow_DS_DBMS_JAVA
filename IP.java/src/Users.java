import java.sql.*;
import java.util.*;
class Users
{
    Scanner sc = new Scanner(System.in);

    void Sing_Up()throws Exception
    {
        try
        {
            
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bookmyshow","root","");
            
            System.out.println("Enter New User_Id: ");                
            int user_id = sc.nextInt();
            System.out.println("Enter New User Name: ");
            String user_name = sc.next();


            String user_password = "" ;
            System.out.println("Enter New User Password (Must be 4 digit)");
            boolean b = true;
            while(b)
            {
                user_password = sc.next();
                if(user_password.length() == 4)
                {
                    b = false;
                }else
                {
                    System.out.println("Enter Only 4 Digit ");
                }
            }

            System.out.println("Enter New User Email");
            String email = sc.next();

            String phone_no = "" ;
            System.out.println("Enter New User Phone Number (Must be 10 Digit)");
            boolean b1 = true;
            while(b1)
            {
                phone_no = sc.next();
                if(phone_no.length() == 10)
                {
                    b1 = false;
                }else
                {
                    System.out.println("Enter Only 10 Digit allow");
                }
            }
                    
            String sql = "Insert Into Users values(?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, user_id);
            pst.setString(2, user_name);
            pst.setString(3, user_password);
            pst.setString(4, email);
            pst.setString(5, phone_no);

            int n = pst.executeUpdate();
            if(n > 0){
                System.out.println("Sign Up SuccessFully");
                System.out.println("User Id : " + user_id);
                System.out.println("User Password : " + user_password);
                System.out.println();
            }
            else{
                System.out.println("Something want wrong !");
                System.out.println("Sign Up Failed!");
            }
        }
        catch(Exception e)
        {
            System.out.println("Exception :- "+ e); 
        }
    }
    
    void Login()throws Exception
    {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bookmyshow","root","");
        try
        {
            System.out.println("Enter User Name for login: ");
            String user_name1 = sc.next();
            System.out.println("Enter Password for login: ");
            String password1 = sc.next();
            
            String sql1 = " Select Password,User_Id From users Where Name = ?";
            PreparedStatement pst1 = con.prepareStatement(sql1);
            pst1.setString(1, user_name1);
            ResultSet rs = pst1.executeQuery();
            if(rs.next())
            {
                if(password1.equals(rs.getString("Password"))){
                    System.out.println("--------------: Login Successfully :----------------");
                    int user_id = rs.getInt("User_Id");

                    Booking booking = new Booking(con,user_id);

                    boolean b = true;
                    while(b)
                    {
                        Movie.show_all_movie();
                        System.out.println("Press 0 for exit");
                        System.out.println("Press 1 for Book a Ticket");
                        System.out.println("Press 2 for Cencel Ticket");
                        System.out.println("Press 3 for Show Bookings");
                        System.out.println("Enter your choice");
                        String choice = sc.next();
                        try
                        {
                            switch (choice) {
                                case "0":
                                    b = false;
                                    break;
                                case "1":
                                    booking.Book_Ticket();
                                    break;

                                case "2":
                                    booking.Cencel_Ticket();
                                    break;
                                
                                case "3":
                                    booking.Show_Booking();
                                    break;
                            
                                default:
                                System.out.println("Enter valid choice");
                                    break;
                            }
                        }catch(Exception e)
                        {
                            System.out.println(e.getMessage());
                        }
                    }
                }
                else{
                    System.out.println("wrong password");
                }
            }else{
                System.out.println("Somthing went wrong!");
            }
        }
        catch(Exception e)
        {
            System.out.println("Exception  :- "+e);
        }
    }
}
