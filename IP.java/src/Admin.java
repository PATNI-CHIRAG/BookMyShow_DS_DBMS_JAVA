import java.sql.*;
import java.util.*;
class Admin
{
    Scanner sc = new Scanner(System.in);
    void Sing_Up()throws Exception
    {
        try
        {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bookmyshow","root","");
            System.out.println("Enter New Admin_Id: ");                
            int admin_id = sc.nextInt();
            System.out.println("Enter New Admin Name: ");
            String admin_name = sc.next();

            String admin_password = "" ;
            System.out.println("Enter New Admin Password (Must be 4 digit)");
            boolean b = true;
            while(b)
            {
                admin_password = sc.next();
                if(admin_password.length() == 4)
                {
                    b = false;
                }else
                {
                    System.out.println("Enter Only 4 Digit ");
                }
            }

            System.out.println("Enter New Admin Email");
            String admin_email = sc.next();
            System.out.println();

            String phone_no = "" ;
            System.out.println("Enter New Admin Phone Number (Must be 10 Digit)");
            boolean b1 = true;
            while(b1)
            {
                phone_no = sc.next();
                if(phone_no.length() == 10)
                {
                    b1 = false;
                }else
                {
                    System.out.println("Enter Only 10 Digit ");
                }
            }

            System.out.println("Enter Theatre Id");
            int theatre_id1 = 0;
            while(true)
            {
                int theatre_id = sc.nextInt();
                String sql1 = "Select theatre_id from theatre where theatre_id = ?";
                PreparedStatement pst1 =con.prepareStatement(sql1);
                pst1.setInt(1, theatre_id);
                ResultSet rs = pst1.executeQuery(); 
                if(rs.next())
                {
                    theatre_id1 = rs.getInt("theatre_id");
                    break;
                }
                System.out.println(" Theatre Id Not Fount !!");
            }
                    
            String sql = "Insert Into Admin values(?,?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, admin_id);
            pst.setString(2, admin_name);
            pst.setString(3, admin_password);
            pst.setString(4, admin_email);
            pst.setString(5, phone_no);
            pst.setInt(6, theatre_id1);

            int n = pst.executeUpdate();
            if(n > 0){
                System.out.println("--------: Sign Up SuccessFully :----------");
                System.out.println("Admin Id : " + admin_id);
                System.out.println("Admin Password : " + admin_password);
                System.out.println();
            }
            else{
                System.out.println("Something want wrong !");
                System.out.println("Sign Up Failed!");
            }
        }
        catch(Exception e)
        {
            System.out.println("Please Enter Valid Value");
            System.out.println("Exception :- "+ e); 
        }
    }
    
    boolean Login()throws Exception
    {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bookmyshow","root","");
        try
        {
            System.out.println("Enter Admin Name for login: ");
            String admin_name1 = sc.next();
            System.out.println("Enter Admin Password for login: ");
            String admin_password1 = sc.next();
            System.out.println();

            String sql1 = " Select Password From Admin Where Name = ?";
            PreparedStatement pst1 = con.prepareStatement(sql1);
            pst1.setString(1, admin_name1);
            ResultSet rs = pst1.executeQuery();
            if(rs.next())
            {
                if(admin_password1.equals(rs.getString("Password"))){
                    System.out.println("--------: Login Successfully :-------");
                    System.out.println();
                    boolean b = true;
                    while(b)
                    {
                        System.out.println("Press 0 for exit");
                        System.out.println("Press 1 for show all movie");
                        System.out.println("Press 2 for Add Movie");
                        System.out.println("Press 3 for remove Movie");
                        System.out.println("Enter your choice");
                        int choice = sc.nextInt();
                        switch (choice) {
                            case 0:
                                b = false;
                                break;
                            case 1:
                                Movie.show_all_movie();
                                break;

                            case 2:
                                try{
                                    System.out.println("Enter new Movie id :");
                                    int movie_id = sc.nextInt();
                                    System.out.println("Enter new Movie Title");
                                    String title = sc.next();
                                    System.out.println("Enter new Movie Genre");
                                    String genre = sc.next();
                                    System.out.println("Enter new Movie Duration int min ");
                                    int duration = sc.nextInt();
                                    System.out.println("Enter new movie Rating");
                                    float rating = sc.nextFloat();
                                    Movie.addFirst_movie(movie_id,title,genre,duration,rating);

                                }catch(Exception e)
                                {
                                    System.out.println("Exception  :- "+e);
                                    System.out.println("please Enter valid value ");
                                }
                                break;
                             
                            case 3:
                                Movie.remove_movie();
                                break;
                        
                            default:
                                System.out.println("Enter Valid Choice");
                                break;
                        }
                    }
                    return true;
                }else{
                    System.out.println("wrong password !");
                    return false;
                }
            }else
            {
                System.out.println("Somthing went wrong!");
                return false;
            }
        }
        catch(Exception e)
        {
            System.out.println("please Enter valid value ");
            System.out.println("Exception  :- "+e);
            return false;
        }
    }
}
