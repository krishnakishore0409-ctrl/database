import java.util.Scanner;
import java.sql.*;

public class demo{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);    
        try{
       // load driver
       Class.forName("com.mysql.cj.jdbc.Driver");

       //create connection
       Connection con = DriverManager.getConnection
       ("jdbc:mysql://localhost:3306/tastdb","root","krishna@2007");

    //    //PreparedStatement  
    
        PreparedStatement ps = con.prepareStatement("insert into users (name,email,password) values(?,?,?)");
      // PreparedStatement ps = con.prepareStatement("delete from users where name = ?");
       System.out.println("enter name");
       String name = scan.nextLine();
      System.out.println("enter email:");
       String email = scan.nextLine();
       System.out.println("enter pass:");
       String password = scan.nextLine();

       ps.setString(1,name);
       ps.setString(2,email);
       ps.setString(3,password);
        int num = ps.executeUpdate();
        System.out.println(num);

       //create statement
      Statement stmt = con.createStatement();
       //Execute Query
      ResultSet rs = stmt.executeQuery("select * from users"); 

       //process result
       while(rs.next()){
        System.out.println(rs.getInt("id")+" | "+rs.getString("name")
           +" | "+rs.getString("email")+" | "+
           rs.getString("password"));
       }

       // close connection
       con.close();

        }
        catch(Exception e){
            System.out.println(e);
        }

    }
    }   





