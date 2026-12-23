
public class PasswordCheck {
    static boolean islongEnough(String password) {
        return password != null && password.length() >= 8;
    }
    public static void main(String[] args) {
        
        java.util.Scanner Scanner = new java.util.Scanner(System.in);
        String password = Scanner.nextLine();
        if (islongEnough(password)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    
        Scanner.close();
    
    }
}
