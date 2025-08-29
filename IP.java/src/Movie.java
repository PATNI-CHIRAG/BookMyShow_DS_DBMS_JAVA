import java.util.*;

public class Movie 
{
    static Scanner sc = new Scanner(System.in);
    static Node first = null;
    static class Node
    {                                                       	
        int Movie_Id;
        String Title;
        String Genre;
        int Duration;
        float Rating;
        Node next;

        Node(int movie_Id, String title, String genre, int duration, float rating) 
        {
            this.Movie_Id = movie_Id;
            this.Title = title;
            this.Genre = genre;
            this.Duration = duration;
            this.Rating = rating;
            this.next = null;
        }   
    }

    static void movies()
    {
        addFirst_movie(5, "DEADPOOL", "ACTION & COMEDY", 128, 8.1f);
        addFirst_movie(4, "ANNABELLE", "HORROR", 99, 7.6f);
        addFirst_movie(3, "IRON MAN ", "ACTION", 126, 7.9f);
        addFirst_movie(2, "AVENGERS", "ACTION", 181, 8.0f);
        addFirst_movie(1, "Titanic", "LOVE STORY", 195, 7.9f);    
    }

    static void show_all_movie() 
    {
        if(first == null)
        {
            System.out.println("No Movie!");
            System.out.println("Please Add a Movie");
            return ;
        }
        Node temp = first;
        System.out.println("----------------------------------------------------");
        System.out.println("--: Movie Id - Movie - genre - duration - rating :--");
        System.out.println("----------------------------------------------------");
        while (temp != null) 
        {
            System.out.println("     "+ temp.Movie_Id +"  -  "+ temp.Title +"  -  "+temp.Genre+"  -  "+temp.Duration+"  -  "+temp.Rating);        
            temp = temp.next;   
        }
        return ;
    }

    static void addFirst_movie(int movie_id,String title,String genre,int duration, float rating)
    {
        
        int flag = 0;
        Node temp = first ;
        while(temp != null)
        {
            if(temp.Movie_Id == movie_id)
            {
                System.out.println("Movie id already available");
                flag = 1;
                break;
            }
            temp = temp.next;
        }
     
        if(flag == 0)
        {
            Node n = new Node(movie_id, title, genre, duration, rating);

            if(first == null)
            {
                first = n;
            }
            else
            {
                n.next = first;
                first = n;
            }  
        }
    }

    static void remove_movie()
    {
        try
        {
            System.out.println("Enter movie id you want to remove");
            int movie_id = sc.nextInt();
            System.out.println();
            int flag = 0;
            if(first == null)
            {
                System.out.println("--> Movie id not found !!");
            }
            else
            {
                Node temp = first;
                while(temp != null)
                {
                    if(temp.Movie_Id == movie_id)
                    {
                        flag = 1;
                    }
                    temp = temp.next;
                }
                if(flag == 0)
                {
                    System.out.println(" Movie id not found !!");
                }
                else
                {
                    if(first.Movie_Id == movie_id && first.next == null)
                    {
                        System.out.println(first.Title +" Removed From Movie ");
                        first = null;
                    }
                    else if(first.Movie_Id == movie_id)
                    {
                        System.out.println(first.Title +" Removed From Movie");
                        first = first.next;
                    }
                    else
                    {
                        Node dummy = first;
                        while(dummy.next.Movie_Id != movie_id)
                        {
                            dummy = dummy.next;
                        }
                        Node removed = dummy.next;
                        dummy.next = removed.next;
                        removed.next = null;
                        System.out.println(removed.Title +" Removed From Movie");

                    }
                }
            }
        }catch(Exception e)
        {
            System.out.println("Exception "+e);
            System.out.println("Please Enter valid value");
        }
    }

    static boolean chek_movie_Id(int movie_id)
    {
        Node temp = first;
        while (temp != null) 
        {
            if(temp.Movie_Id == movie_id)
            {
                return true;
            }
            else
            {
                temp = temp.next;
            }
        }
        return false;
    }
}
