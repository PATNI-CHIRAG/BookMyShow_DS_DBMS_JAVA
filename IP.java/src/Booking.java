import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Booking {
    static Connection con ;
    static int user_id ;
    static Scanner sc = new Scanner(System.in);
   
    public Booking(Connection con,int user_id)throws Exception
    {
        this.con = con;
        this.user_id = user_id;
    }
    
    void Book_Ticket()throws Exception 
    {
        
        try
        {
            System.out.println("Enter Movie Id you want to book");
            int movie_id = sc.nextInt();
            boolean b = Movie.chek_movie_Id(movie_id);

            if(b)
            {
                System.out.println("----------------: Available Theatres :---------------------");
                String sql = "Select * from Theatre";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();

                //Use hasmap to store Theatre Id and capacity :-
                HashMap<Integer,Integer> ids = new HashMap<>();

                // Print Theatre Table :-
                System.out.println("-----------------------------------------------------------");
                System.out.println("|                                                         |");
                System.out.println("|--:  Id  - Theatre Name - Location - Capacity - Price :--|");
                System.out.println("|                                                         |");
                System.out.println("-----------------------------------------------------------");
                int i = 0;
                while(rs.next())
                {
                    System.out.println("     "+rs.getInt(1)+" - "+rs.getString(2)+" - "+rs.getString(3)+" - "+rs.getInt(4)+" - "+rs.getDouble(5));
                    System.out.println();
                    i++;
                    ids.put(rs.getInt(1), rs.getInt(4));
                }
        
                    System.out.println("Enter Theatre Id you want book");
                    int theatre_id = sc.nextInt();

                    //Check Theatre id valid or not :-
                    String sql1 = "select * from Theatre where Theatre_id = ?";
                    PreparedStatement pst1 = con.prepareStatement(sql1);
                    pst1.setInt(1,theatre_id);
                    ResultSet rs1 = pst1.executeQuery();
                    double price = 0;
                    if(rs1.next())
                    {
                        price = rs1.getDouble("Price");
                    }
                    else
                    {
                        System.out.println("Theater Id not Available");
                        System.out.println("Booking Failed");
                        return;
                    }

                    //take capacity using hasmap :-
                    int cap = ids.get(theatre_id);
                    System.out.println("------------: Available seats = "+ cap +":-----------");

                    //Check seat valid or not :-
                    System.out.println("Enter seat/s");
                    int seat = 0;
                    while(true)
                    {
                        seat = sc.nextInt();
                        if(seat>cap)
                        {
                            System.out.println("Enter valid seat");
                        }
                        else{
                            break;
                        }
                    }

                    //select seat Type using Switch case:-
                    String seat_tpye ="";
                    boolean b1 = true;
                    while(b1)
                    {
                        System.out.println("""
                                Seat Type :-
                                1. Gold Seat
                                2. Diamond Seat
                                3. Recliner Seat
                                """);
                        System.out.println("Enter your choice");
                        int ch = sc.nextInt();
                        switch (ch) {
                            case 1:
                                seat_tpye = "Gold Seat";
                                b1 = false;
                                break;
                            case 2:
                                seat_tpye = "Diamond Seat";
                                b1 = false;
                                break;
                            case 3:
                                seat_tpye = "Recliner Seat";
                                b1 = false;
                                break;
                        
                            default:
                            System.out.println("Enter Valid Choice");
                                break;
                        }
                    }

                    //Print date for next three days using localDate and Array :-
                    System.out.println("Select Date");
                    String date = printDatesForNextThreeDays();
                    while (true) {
                        if(date!=null){
                            break;
                        }
                        date = printDatesForNextThreeDays();
                    }
                    
                    //Select Time using switch case :-
                    System.out.println("Select Time");
                    String time = choiseTime();
                    while (true) {
                        if(time!=null){
                            break;
                        }
                        time = choiseTime();
                    }

                    // total amount count For payment :-
                    double total_amount = seat * price;
                    System.out.println("-------------: Total amount = "+total_amount+":-----------");
                    double amount =0;
                    while(true)
                    {
                        System.out.println("Enter Ammount");
                        amount = sc.nextDouble();
                        if(amount == total_amount)
                        {
                            System.out.println("Payment Successfully");
                            break;
                        }
                        System.out.println("Enter valid Ammount");
                    }

                    //Store Booking Id using Math.random :-
                    int booking_id = (int) (Math.random()*movie_id + theatre_id - user_id);
                    
                    //Insertion In Bookings table using Insert query :-
                    String sql3 = "Insert into Bookings values(?,?,?,?,?,?,?,?,?)";
                    PreparedStatement pst3 = con.prepareStatement(sql3);
                    pst3.setInt(1, booking_id);
                    pst3.setInt(2, user_id);
                    pst3.setInt(3, movie_id);
                    pst3.setInt(4, theatre_id);
                    pst3.setInt(5, seat);
                    pst3.setString(6, date);
                    pst3.setString(7, time);
                    pst3.setDouble(8, total_amount);
                    pst3.setString(9, seat_tpye);
                    int n1 = pst3.executeUpdate();
                    if(n1>0)
                    {
                        System.out.println("""

                                Booking Successfully
                                """);

                        // Set capacity In theatre table using Update query :-
                        String sql2 = "Update Theatre set Capacity = Capacity - ? where Theatre_Id = ?";
                        PreparedStatement pst2 = con.prepareStatement(sql2);
                        pst2.setInt(1,seat);
                        pst2.setInt(2,theatre_id);
                        int n = pst2.executeUpdate();
                        if(n>0)
                        {
                            System.out.println("Theater table Updated ");
                        }
                        System.out.println("-----------: Your Booking Id : "+ booking_id+":----------");

                        // Call getBookings Name Procedure in database using CallableStatement :-
                        try{
                            String call = "{Call getBookings(?,?)}";
                            CallableStatement cs = con.prepareCall(call);
                            cs.setInt(1, booking_id);
                            cs.setInt(2, theatre_id);
                            cs.execute();
                        }catch(Exception e)
                        {
                            System.out.println("Exception :- " +e);
                        }

                        //Store Bill Using FileWriter :- 
                        String BillData = "Booking_id = "+ booking_id +"\nMovie Id = "+movie_id +"\nTheatre Id = "+theatre_id+"\nTotal Ammunt = "+total_amount+"\nSeat = "+seat+"\nSeat Type = "+seat_tpye+ "\ndate = "+date+"\nTime = "+time +"\nPay Ammount = "+amount;
                        writeBillToFile(BillData);

                    }
                    else
                    {
                        System.out.println("Booking Failed --> Try Again !!");
                    }
                }
            else
            {
                System.out.println("Movie Id Not Available");
                System.out.println("Booking Failed");
            }
        }
        catch(Exception e)
        {
                System.out.println("Booking Failed");
                System.out.println("Exception : "+e.getMessage());
        }

    }

    void Cencel_Ticket() throws Exception
    {
        try
        {
            System.out.println("Enter Booking Id you want to cencel");
            int booking_id = sc.nextInt();

            //Check Booking Id valid or not For delete :-
            String sql = "select * from Bookings where Booking_id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, booking_id);
            ResultSet rs = pst.executeQuery();
            int seat = 0;
            if(rs.next())
            {
                seat = rs.getInt("seat");
            }
            else
            {
                System.out.println("Booking Id not Available");
            }

            //Update Theatre Table Using Join query :- 
            String sql1 = "Update Theatre  t Join Bookings b on t.Theatre_id = b.Theatre_id set t.Capacity = t.Capacity + ? where b.Booking_Id = ?";
            PreparedStatement pst1 = con.prepareStatement(sql1);
            pst1.setInt(1, seat);
            pst1.setInt(2, booking_id);
            int n =  pst1.executeUpdate();
            if(n>0)
            {   
                System.out.println("Theatre table Updated");
            }

            //Cancel Booking Using Delete query :- 
            String sql2 = "delete from Bookings where booking_id = ?";
            PreparedStatement pst2 = con.prepareStatement(sql2);
            pst2.setInt(1, booking_id);
            int n1 = pst2.executeUpdate();
            if(n1 > 0)
            {
                System.out.println("-----------: Cencel Booking_Id : "+booking_id+" :------------");
            }

        }catch(Exception e)
        {
            System.out.println("Exception :"+e.getMessage());
        }
    }

    void Show_Booking()throws Exception
    {
        try
        {
            System.out.println("Enter Booking Id ");
            int booking_id = sc.nextInt();

            //Show booking using select query :-
            String sql = "select * from Bookings where Booking_Id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1,booking_id );
            ResultSet rs = pst.executeQuery();
            if(rs.next())
            {
                System.out.println();
                System.out.println(" Booking Id : "+rs.getInt(1));
                System.out.println(" User Id : "+rs.getInt(2));
                System.out.println(" Movie Id : "+rs.getInt(3));
                System.out.println(" Theatre Id : "+rs.getInt(4));
                System.out.println(" Seat : "+rs.getInt(5));
                System.out.println(" Date : "+rs.getDate(6));
                System.out.println(" Time : "+rs.getTime(7));
                System.out.println(" Total Price : "+rs.getDouble(8));
                System.out.println(" Seat Type : "+rs.getString(9));
                System.out.println();
            }
            else
            {
                System.out.println("--> Booking Id Not Found !!");
            }
        }
        catch(Exception e)
        {
            System.out.println("Please Enter Valid Value");
            System.out.println("Exception : "+e.getMessage());
        }

    }

    public String printDatesForNextThreeDays() 
    {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
        LocalDate today = LocalDate.now();
                
        String []date = new String[4];
        
        for (int i = 0; i <= 3; i++) {
            LocalDate futureDate = today.plusDays(i);
            date[i] = today.plusDays(i) + "";
            System.out.println("Press " + i + " for date: " + futureDate.format(formatter));

        }
        System.out.println("Enter your Choice");
        int ch = sc.nextInt();
        if(ch>3  || ch<0){
            System.out.println("enter valid input");
            return null;
        }
        return date[ch];
    }

    static String choiseTime()
    {
        System.out.println("press 1 for 08:30:00");
        System.out.println("Press 2 for 12:00:00");
        System.out.println("press 3 for 16:30:00");
        System.out.println("press 4 for 22:00:00");
        int ch = sc.nextInt();
        String time =null;
        switch (ch) {
                case 1:
                time ="08:30:00";
                break;

                case 2:
                time = "12:00:00";
                break;   
                
                case 3:
                time ="16:30:00";
                break;

                case 4:
                time = "22:00:00";
                break;

            default:
            System.out.println("Enter Valid Choice");
                break;
        }
        return time;
    }

    static void writeBillToFile(String billContent) 
    {
        String fileName = "Bill_" + System.currentTimeMillis() + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) 
        {
            writer.write(billContent);
            writer.flush();
            System.out.println("Bill downloaded successfully to : " + new File(fileName).getPath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
