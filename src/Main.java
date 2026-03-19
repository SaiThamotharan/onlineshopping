import java.sql.Connection;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DBUtil db = new DBUtil();
        OnlineShoppingManagement im = new OnlineShoppingManagement();
        try {
            Connection con = db.getConnection();
            int choice = 0;

            if(con != null){

                
                do {
                System.out.println("Welcome to Online Shopping Management System");
                System.out.println("1. Add Oder");
                System.out.println("2. View All Customer and Products");
                System.out.println("3. Update Customer Detail");
                System.out.println("4. Delete Customer Detail");
                System.out.println("5. Total Amount");
                System.out.println("6. Cancel");
                System.out.println("7. Rating");
                System.out.println("8. Exchange");
                System.out.println("9. Delivery");
                System.out.println("10. Exit");
                    choice = sc.nextInt();
                    switch (choice) {
                        case 1:
                            im.addOder(con);
                            break;
                        case 2:
                            im.viewCustomerProducts(con);
                            break;
                        case 3:
                            im.updateCustomer(con);
                            break;
                        case 4:
                            im.deleteCustomer(con);
                            break;
                        case 5:
                            im.TotalAmount(con);
                            break;
                        case 6:
                            im.CancelOrder(con);
                            break;
                        case 7:
                            im.Rating(con);
                            break;
                        case 8:
                            im.ExchangeItem(con);
                            break;
                        case 9:
                            im.DeliveryItem(con);
                            break;
                        
                        case 10:
                            System.exit(0);
                        default:
                            System.out.println("Invalid Choice");
                            break;
                    }
                } while (choice != 9);
            }




        } catch (Exception e) {
            System.out.println(e);
        }
    }
}



class OnlineShoppingManagement {
    Scanner sc=new Scanner(System.in);

    public void addOder(Connection con) {
        String sql1="insert into customer (customerName , customerEmail , address ,phone ) values (?,?,?,?)";
        //String sql2="insert into products(purchaseItem,orderDate, price , quantity ) values (?,?,?,?)";
        System.out.println("enter name,mail,address,phone ");
        String customerName= sc.nextLine();
        String customerEmail= sc.nextLine();
        String address= sc.nextLine();
        String phone= sc.nextLine();
        
        
        try{
            PreparedStatement pr=con.prepareStatement(sql1);
            // PreparedStatement pr1=con.prepareStatement(sql2);
            pr.setString (1,customerName);
            pr.setString (2,customerEmail);
            pr.setString(3,address);
            pr.setString(4,phone);

            
            

            int resultRow = pr.executeUpdate();

            //int resultRow1= pr1.executeUpdate();
            System.out.println("Successfully orderd "+resultRow);
        }catch (Exception e){
            System.out.println(e);
        }
        String sql2="insert into products(purchaseItem,orderDate, price , quantity ) values (?,?,?,?)";
        System.out.println("enter item,Odate, price, quantity");
        String purchaseItem= sc.nextLine();
        String orderDate=sc.nextLine();
        java.sql.Date date1=java.sql.Date.valueOf(orderDate);
        int price=sc.nextInt();
        int quantity=sc.nextInt();
        try{
            PreparedStatement pr1=con.prepareStatement(sql2);

            pr1.setString(1,purchaseItem);
            pr1.setDate(2,date1);
            pr1.setInt(3,price);
            pr1.setInt(4,quantity);
            int resultRow1= pr1.executeUpdate();
            System.out.println("Successfully orderd "+resultRow1);

        }catch (Exception e){
            System.out.println(e);
        }

        

        
    }

    public void deleteCustomer(Connection con) {
        String sql1="delete from customer where customerId= ? ";
        System.out.println("enter id");
        int customerId=sc.nextInt();
        
        try{
            PreparedStatement pr=con.prepareStatement(sql1);
            pr.setInt(1,customerId);
            int resultRow = pr.executeUpdate();
            System.out.println("deleted Customer "+resultRow);
        }catch (Exception e){
            System.out.println(e);
        }

        

    }

    public void updateCustomer(Connection con) {
        String sql1="update customer set customerEmail=?,address=?,phone=? where customerId=?";
        System.out.println("enter email,address,phone,id");
        String customerEmail=sc.nextLine();
        String address = sc.nextLine();
        String phone = sc.nextLine();
        int customerId=sc.nextInt();
        try{
            PreparedStatement pr= con.prepareStatement(sql1);
            pr.setString(1,customerEmail);
            pr.setString(2,address);
            pr.setString(3,phone);
            pr.setInt(4,customerId);
            int resultRow = pr.executeUpdate();
            System.out.println("Updated Successfully "+resultRow);
        }catch (Exception e){
            System.out.println(e);
        }
        

    }
    public void viewCustomerProducts(Connection con) {
        String sql1="select * from customer";
        String sql2="select * from products";
        try{
            PreparedStatement pr= con.prepareStatement(sql1);
            PreparedStatement pr1= con.prepareStatement(sql2);
            ResultSet rs=pr.executeQuery();
            ResultSet rs1=pr1.executeQuery();
            while(rs.next()){
                System.out.println(rs.getString("customerName")+"|" +
                rs.getString("customerEmail")+"|"+
                rs.getString("address")+"|"+
                rs.getString("phone"));
            }
            while(rs1.next()){
                System.out.println( rs1.getString("purchaseItem")+"|"+ rs1.getDate("orderDate")+"|" +
                rs1.getString("price")+"|"+
                rs1.getString("quantity"));
                
            }

        }catch (Exception e){
            System.out.println(e);
        }


    }
    public void TotalAmount(Connection con) {
        String sql="select price,quantity  from products";
        //System.out.println("Enter id");
        //int customerId= sc.nextInt();
        try{
            PreparedStatement pr = con.prepareStatement(sql);
           // pr.setInt(1,customerId);
            ResultSet rs1=pr.executeQuery();
            int total=0;
            while(rs1.next()){
                total=rs1.getInt("price")*rs1.getInt("quantity");
                System.out.println( rs1.getString("price")+"|"+
                rs1.getString("quantity")+"|"+ total);
                
            }System.out.println(total);

        }catch (Exception e){
            System.out.println(e);
        }

    }
    public void CancelOrder(Connection con) {
        String sql1="delete from products where OrderId=?  ";
        System.out.println("enter id");
        int orderId=sc.nextInt();
        
        try{
            PreparedStatement pr=con.prepareStatement(sql1);
            pr.setInt(1,orderId);
            int resultRow = pr.executeUpdate();
            System.out.println("Order canceled "+resultRow);
        }catch (Exception e){
            System.out.println(e);
        }


    }
    public void Rating(Connection con) {
        String sql="select cu.customerEmail,cu.customerName ,pd.purchaseItem from products pd join customer cu on pd.orderId= cu.customerId where cu.customerId=? ";
        System.out.println("enter customerId");
        int customerId=sc.nextInt();
        try{
            PreparedStatement pr= con.prepareStatement(sql);
            pr.setInt(1,customerId);
            ResultSet rs=pr.executeQuery();
            int rating=sc.nextInt();
            if(rating==5){
                System.out.println("Excellent");
            }else if(rating==4){
                System.out.println("Good");
            }else if(rating==3){
                System.out.println("Average");
            }else if(rating==2){
                System.out.println("Bad");
            }else{
                System.out.println("Worst");
            }
            while(rs.next()){
                
                System.out.println(rs.getString("customerName")+"|" +
                rs.getString("customerEmail")+"|"+
                rs.getString("purchaseItem")
            );
            }

        }catch (Exception e){
            System.out.println(e);
        }
        
    }
    public void ExchangeItem(Connection con) {
        String sql="update products set purchaseItem=? where orderId=?";
        
        System.out.println("enter item,id");
        String purchaseItem=sc.nextLine();
        int orderId=sc.nextInt();

        try{
            PreparedStatement pr= con.prepareStatement(sql);
            pr.setString(1,purchaseItem);
            pr.setInt(2,orderId);
    
            int resultRow = pr.executeUpdate();
            System.out.println("Exchanged Successfully "+resultRow);
        }catch (Exception e){
            System.out.println(e);
        }
        String sql1="select cu.customerName,cu.address,cu.phone,pd.orderId,pd.purchaseItem from products pd join customer cu on cu.customerId=? limit 1 ";
        System.out.println("enter id");
        int customerId=sc.nextInt();

        try{
            PreparedStatement pr= con.prepareStatement(sql1);
            pr.setInt(1,customerId);
            ResultSet rs=pr.executeQuery();
            while(rs.next()){
                
                System.out.println(rs.getString("customerName")+"|" +
                rs.getString("address")+"|"+
                rs.getString("phone")+"|"+
                rs.getInt("orderId")+"|"+ rs.getString("purchaseItem")
            );
            }

            
            
            System.out.println("Exchanged Successfully ");
        }catch (Exception e){
            System.out.println(e);
        }

 }
    public void DeliveryItem (Connection con) {
        String sql="select cu.customerId,cu.address,cu.phone,pd.orderId,pd.price,pd.purchaseItem,pd.quantity from products pd join customer cu on cu.customerId=? limit 1 ";
        System.out.println("enter customerId");
        int customerId =sc.nextInt();
        try{
            PreparedStatement pr= con.prepareStatement(sql);
            pr.setInt(1,customerId);
            ResultSet rs=pr.executeQuery();
            int total=0;
            while(rs.next()){
                total=rs.getInt("price")*rs.getInt("quantity");
                System.out.println(rs.getInt("customerId")+"|" +
                rs.getString("address")+"|"+
                rs.getString("phone")+"|"+
                rs.getInt("orderId")+"|"+ rs.getInt("price")+"|"+ rs.getString("purchaseItem")+"|"+
            total);
            }

    }catch (Exception e){
            System.out.println(e);
        }
    }

}

    

