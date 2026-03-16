class usecase1{
    public void printwel(){
        System.out.println("Welcome to the Hotel Management System");
        System.out.println("System initialized successfully");
    }
}
public class BookMyStayApp {
    public static void main(String[] args){
        usecase1 uc1 = new usecase1();
        uc1.printwel();

    }

}