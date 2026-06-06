import java.sql.*;
import java.util.*;
import java.time.LocalDate;

//This class Should represent data as object(Each row)
class Transaction{
    private int transaction_id;
    private int user_id;
    private int category_id;
    private int amount;
    private LocalDate transaction_date;

    Transaction(int transaction_id,int user_id,int category_id,int amount,LocalDate transaction_date){
        this.transaction_id=transaction_id;
        this.user_id=user_id;
        this.category_id=category_id;
        this.amount=amount;
        this.transaction_date = transaction_date;
    }
    int getTransaction_id() {

        return transaction_id;
    }
    int getUser_id(){
        return user_id;
    }
    int getCategory_id(){

        return category_id;
    }
    int getAmount(){
        return amount;
    }
    LocalDate getTransaction_date(){

        return transaction_date;
    }
    void setTransaction_id(int transaction_id){

        this.transaction_id=transaction_id;
    }
    void setUser_id(int user_id){
        this.user_id=user_id;

    }
    void setCategory_id(int category_id){
        this.category_id=category_id;
    }
    void setAmount(int amount){
        this.amount=amount;
    }
    void setTransaction_date(LocalDate transaction_date){

        this.transaction_date=transaction_date;
    }
}
class Categories{
    private int category_id;
    private String category_name;

    Categories(int category_id,String category_name){
        this.category_id=category_id;
        this.category_name=category_name;
    }

    public int getCategory_id() {
        return category_id;
    }

    public String getCategory_name() {
        return category_name;
    }

    void setCategory_id(int category_id){
        this.category_id=category_id;
    }
    void setCategory_name(String category_name){
        this.category_name=category_name;
    }
}
class Incomes{
    private int user_id;
    private int amount;
    private LocalDate income_date;

    Incomes(int user_id,int amount,LocalDate income_date){
        this.user_id=user_id;
        this.amount=amount;
        this.income_date=income_date;

    }

    int getUser_id() {
        return user_id;
    }
    int getAmount(){
        return amount;
    }
    LocalDate getIncome_date(){
        return income_date;
    }

    void setUser_id(int user_id){
        this.user_id=user_id;
    }
    void setAmount(int amount){
        this.amount=amount;
    }
    void setIncome_date(LocalDate income_date){
        this.income_date=income_date;
    }
}

//Bridge between java object and mysql
class TransactionDAO{
    Connection getConnection() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ExpensesTracker",
                    "root",
                    "YOUR_PASSWORD"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

    //put value into database
     public void addTransaction(Transaction t){
         try{
             Connection con = getConnection();
             if (con == null) {
                 System.out.println("Database connection failed!");
                 return;
             }
             String query = "Insert into transactions (transaction_id,user_id,category_id,amount,transaction_date) values (?,?,?,?,?)";
             PreparedStatement ps = con.prepareStatement(query);

             ps.setInt(1,t.getTransaction_id());
             ps.setInt(2, t.getUser_id());
             ps.setInt(3, t.getCategory_id());
             ps.setInt(4, t.getAmount());
             ps.setDate(5, java.sql.Date.valueOf(t.getTransaction_date()));

             ps.executeUpdate();

             ps.close();
             con.close();

         }catch (Exception e){
             e.printStackTrace();
         }
    }
    public List<Transaction> viewTransactions() {

        List<Transaction> list = new ArrayList<>();

        try {
            Connection con = getConnection();
            if (con == null) {
                System.out.println("Database connection failed!");
                return list;
            }
            
            String query = "SELECT * FROM transactions";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("transaction_id");
                int userId = rs.getInt("user_id");
                int categoryId = rs.getInt("category_id");
                int amount = rs.getInt("amount");
                LocalDate date = rs.getDate("transaction_date").toLocalDate();

                Transaction t = new Transaction(id, userId, categoryId, amount, date);

                list.add(t);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public void updateTransaction(int transaction_id,int newamount){
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed!");
                return;
            }
            String query = "update transactions set amount = ? where transaction_id=?";

            PreparedStatement up = con.prepareStatement(query);

            up.setInt(1,newamount);
            up.setInt(2,transaction_id);

            up.executeUpdate();

            up.close();
            con.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void deleteTransaction(int transaction_id){
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed");
                return;
            }
            String query = "Delete from transactions where transaction_id=?";
            PreparedStatement dp = con.prepareStatement(query);

            dp.setInt(1,transaction_id);
            dp.executeUpdate();

            dp.close();
            con.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }


    }


//IncomeDAO
class IncomeDAO{
    Connection getConnection() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ExpensesTracker",
                    "root",
                    "YOUR_PASSWORD"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
    public void addIncome(Incomes i){
        try {
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed!");
                return;
            }
            String query = "insert into incomes(user_id,amount,income_date) values(?,?,?)";
            PreparedStatement ai = con.prepareStatement(query);

            ai.setInt(1,i.getUser_id());
            ai.setInt(2,i.getAmount());
            ai.setDate(3, java.sql.Date.valueOf(i.getIncome_date()));
            ai.executeUpdate();
            ai.close();
            con.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public List<Incomes> viewIncomes(){
        List<Incomes> list = new ArrayList<>();
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed");
                return list;
            }
            String query = "select * from incomes";
            PreparedStatement vi = con.prepareStatement(query);
            ResultSet rs = vi.executeQuery();

            while (rs.next()){
                int income_id = rs.getInt("income_id");
                int user_id = rs.getInt("user_id");
                int amount = rs.getInt("amount");
                LocalDate income_date = rs.getDate("income_date").toLocalDate();

                Incomes income = new Incomes(user_id,amount,income_date);
                list.add(income);
            }
            rs.close();
            vi.close();
            con.close();

        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }

    public void updateIncome(int amount,int income_id){
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed");
                return;
            }
            String query = "update incomes set amount = ? where income_id= ? ";
            PreparedStatement ui = con.prepareStatement(query);
            ui.setInt(1,amount);
            ui.setInt(2,income_id);
            ui.executeUpdate();
            ui.close();
            con.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void deleteIncome(int income_id){
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed");
                return;
            }
            String query = "delete from incomes where income_id = ?";
            PreparedStatement di = con.prepareStatement(query);
            di.setInt(1,income_id);
            di.executeUpdate();
            di.close();
            con.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public int getTotalExpenses(){
        int totalexpenses = 0;
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed");
                return 0;
            }
            String query = "Select sum(amount) as total_expense from transactions";
            PreparedStatement te = con.prepareStatement(query);

            ResultSet rs = te.executeQuery();
            if(rs.next()){
                totalexpenses=rs.getInt("total_expense");
            }

            rs.close();
            te.close();
            con.close();

        }catch (Exception e){
            e.printStackTrace();
        }
        return totalexpenses;

    }
    public int getTotalIncome(){
        int totalincome = 0;
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed");
                return 0;
            }
            String query = "select sum(amount) as total_income from incomes";
            PreparedStatement ti = con.prepareStatement(query);

            ResultSet rs = ti.executeQuery();
            if(rs.next()){
                totalincome=rs.getInt("total_income");
            }

            rs.close();
            ti.close();
            con.close();

        }catch (Exception e){
            e.printStackTrace();
        }
        return totalincome;
    }

    public int getBalance(){
        int totalIncome = getTotalIncome();
        int totalExpenses = getTotalExpenses();

        int Balance = totalIncome - totalExpenses;

        return Balance;
    }
}
class ReportDAO{
    Connection getConnection() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ExpensesTracker",
                    "root",
                    "YOUR_PASSWORD"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
    public void getExpensebyCategory(){
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed!");
                return;
            }
            String query = "SELECT c.category_name, SUM(t.amount) AS total_expense FROM transactions t JOIN categories c ON t.category_id = c.category_id GROUP BY c.category_name";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                String name = rs.getString("category_name");
                int total = rs.getInt("total_expense");
                System.out.println("Name: "+name);
                System.out.println("Total: "+total);
            }
            rs.close();
            ps.close();
            con.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void getExpensebyMonth(){
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed");
                return;
            }
            String query = "select year(transaction_date) as year,month(transaction_date) as month, sum(amount) as total_expense from transactions group by year(transaction_date),month(transaction_date)";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                int year = rs.getInt("year");
                int month = rs.getInt("month");
                int total = rs.getInt("total_expense");
                System.out.println("Year: "+year);
                System.out.println("Month: "+month);
                System.out.println("Total: "+total);
            }
            rs.close();
            ps.close();
            con.close();
        }catch (Exception e){
            e.printStackTrace();
        }

    }

}
class CategoryDAO{
    Connection getConnection() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ExpensesTracker",
                    "root",
                    "YOUR_PASSWORD"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
    public void addCategory(int category_id,String category_name){
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed!");
                return;
            }
            String query = "insert into categories values(?,?)";
            PreparedStatement ac = con.prepareStatement(query);

            ac.setInt(1,category_id);
            ac.setString(2,category_name);

            ac.executeUpdate();

            ac.close();
            con.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public List<Categories> viewCategories(){
        List<Categories> list = new ArrayList<>();
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Connection Failed");
                return list;
            }
            String query = "select * from categories";
            PreparedStatement vc = con.prepareStatement(query);

            ResultSet rs = vc.executeQuery();
            while (rs.next()){
                int id = rs.getInt("Category_id");
                String name = rs.getString("Category_name");
                Categories c = new Categories(id,name);
                list.add(c);
            }


            rs.close();
            vc.close();
            con.close();

        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }
    public void updateCategory(String category_name,int category_id){
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed");
                return;
            }
            String query = "update categories set category_name = ?  where category_id=?";
            PreparedStatement uc = con.prepareStatement(query);

            uc.setString(1,category_name);
            uc.setInt(2,category_id);

            uc.executeUpdate();
            uc.close();
            con.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void deletecategory(int category_id){
        try{
            Connection con = getConnection();
            if(con==null){
                System.out.println("Database Connection Failed");
                return;
            }
            String query = "delete from categories where category_id=?";
            PreparedStatement dc = con.prepareStatement(query);

            dc.setInt(1,category_id);
            dc.executeUpdate();
            dc.close();
            con.close();
        }catch (Exception e){
            e.printStackTrace();
        }

    }

}


public class Expenses_Tracker {
    public static void main(String[] args) {
        TransactionDAO trans = new TransactionDAO();
        IncomeDAO income = new IncomeDAO();
        ReportDAO report = new ReportDAO();
        CategoryDAO category = new CategoryDAO();
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Menu");
            System.out.println("1.TransactionDAO");
            System.out.println("2.IncomeDAO");
            System.out.println("3.ReportDAO");
            System.out.println("4.CategoryDAO");
            System.out.println("5.Exit");
            System.out.println("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("1.AddTransaction");
                    System.out.println("2.ViewTransaction");
                    System.out.println("3.UpdateTransaction");
                    System.out.println("4.DeleteTransaction");
                    System.out.println("5.Exit");
                    System.out.println("Enter your choice: ");
                    int trans_choice = sc.nextInt();
                switch (trans_choice){
                    case 1:
                         System.out.println("Enter your Transaction id: ");
                         int trans_id = sc.nextInt();
                         System.out.println("Enter your User id: ");
                         int user_id = sc.nextInt();
                         System.out.println("Enter your Category id: ");
                         int Category_id = sc.nextInt();
                         System.out.println("Enter the amount: ");
                         int amount = sc.nextInt();
                         System.out.println("Enter the transaction date(yyyy-mm-dd): ");
                         String date = sc.next();
                         LocalDate transaction_date = LocalDate.parse(date);

                         Transaction t = new Transaction(trans_id,user_id,Category_id,amount,transaction_date);
                         trans.addTransaction(t);
                         System.out.println("Transaction Added!");
                         break;
                     case 2:
                         List<Transaction> translist = trans.viewTransactions();
                         for(Transaction t1 : translist){
                             System.out.println("Transaction id: "+t1.getTransaction_id());
                             System.out.println("User id: "+t1.getUser_id());
                             System.out.println("Category id: "+t1.getCategory_id());
                             System.out.println("Amount: "+t1.getAmount());
                             System.out.println("Transaction date: "+t1.getTransaction_date());
                         }
                         break;
                     case 3:
                         System.out.println("Enter your transaction id: ");
                         int id = sc.nextInt();
                         System.out.println("Enter the amount to update: ");
                         int up_amount =  sc.nextInt();
                         trans.updateTransaction(id,up_amount);
                         System.out.println("Updated Successfully!");
                         break;
                     case 4:
                         System.out.println("Enter your transaction id to delete: ");
                         int del_id = sc.nextInt();
                         trans.deleteTransaction(del_id);
                         System.out.println("Deleted Successfully");
                         break;
                     case 5:
                         System.out.println("Exiting....");
                         return;
                     default:
                         System.out.println("Invalid Choice");
                 }
                 break;
                case 2:
                    System.out.println("1.Add Income");
                    System.out.println("2.View Income");
                    System.out.println("3.Update Income");
                    System.out.println("4.Delete Income");
                    System.out.println("5.Get Total Expenses by Category");
                    System.out.println("6.Get Total Income");
                    System.out.println("7.Get Balance");
                    System.out.println("8.Exit");
                    System.out.println("Enter your choice: ");
                    int income_choice = sc.nextInt();
                    switch (income_choice){
                        case 1:
                            System.out.println("Enter your User id: ");
                            int user_id = sc.nextInt();
                            System.out.println("Enter amount: ");
                            int amount = sc.nextInt();
                            System.out.println("Enter the date your adding(yyyy-mm-dd): ");
                            String income_date = sc.next();
                            LocalDate date = LocalDate.parse(income_date);

                            Incomes i = new Incomes(user_id,amount,date);
                            income.addIncome(i);
                            System.out.println("Successfully Added!");
                            break;
                        case 2:
                            List<Incomes> Income = income.viewIncomes();
                            for(Incomes I : Income){
                                System.out.println("User id: "+I.getUser_id());
                                System.out.println("Amount: "+I.getAmount());
                                System.out.println("Income Date: "+I.getIncome_date());
                            }
                            break;
                        case 3:
                            System.out.println("Enter the amount: ");
                            int up_income = sc.nextInt();
                            System.out.println("Enter your income_id: ");
                            int id = sc.nextInt();
                            income.updateIncome(up_income,id);
                            System.out.println("Updated Successfully!");
                            break;
                        case 4:
                            System.out.println("Enter your income id to delete: ");
                            int del_id = sc.nextInt();
                            income.deleteIncome(del_id);
                            System.out.println("Deleted Successfully");
                            break;
                        case 5:
                            System.out.println(income.getTotalExpenses());
                            break;
                        case 6:
                            System.out.println(income.getTotalIncome());
                            break;
                        case 7:
                            System.out.println(income.getBalance());
                            break;
                        case 8:
                            System.out.println("Exiting....");
                            return;
                    }
                    break;
                case 3:
                    System.out.println("1.Get Expense by Category");
                    System.out.println("2.Get Expense Monthly");
                    System.out.println("3.Exit");
                    System.out.println("Enter your choice: ");
                    int report_choice = sc.nextInt();
                switch (report_choice){
                    case 1:
                        report.getExpensebyCategory();
                        break;
                    case 2:
                        report.getExpensebyMonth();
                        break;
                    case 3:
                        System.out.println("Exiting....");
                        return;
                }
                break;
                case 4:
                    System.out.println("1.Add Category");
                    System.out.println("2.View Category");
                    System.out.println("3.Update Category");
                    System.out.println("4.Delete Category");
                    System.out.println("5.Exit");
                    System.out.println("Enter your Choice: ");
                    int category_choice = sc.nextInt();
                    switch (category_choice){
                        case 1:
                            System.out.println("Enter your Category id: ");
                            int cat_id = sc.nextInt();
                            System.out.println("Enter your Category name: ");
                            String cat_name = sc.next();
                            category.addCategory(cat_id,cat_name);
                            System.out.println("Added Successfully!");
                            break;
                        case 2:
                            List<Categories> categorylist = category.viewCategories();
                            for (Categories c : categorylist){
                                System.out.println("Category id: "+c.getCategory_id());
                                System.out.println("Category name: "+c.getCategory_name());
                            }
                            break;
                            case 3:
                            System.out.println("Enter the Category name: ");
                            String category_name = sc.next();
                            System.out.println("Enter the Category id: ");
                            int id = sc.nextInt();
                            category.updateCategory(category_name,id);
                            System.out.println("Updated Successfully!");
                            break;
                        case 4:
                            System.out.println("Enter your Category id: ");
                            int del_id = sc.nextInt();
                            category.deletecategory(del_id);
                            System.out.println("Deleted Successfully");
                            break;
                        case 5:
                            System.out.println("Exiting....");
                            return;
                    }
                    break;
                case 5:
                    System.out.println("Exiting....");
                    return;
            }
        }
    }
}