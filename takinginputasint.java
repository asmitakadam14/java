import java.util.Scanner; // 1. Add this import statement

public class takinginputasint {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        
        int n = scn.nextInt();
        System.out.println("You entered: " + n); 
         for(int i=0;i<=6;i++){
            System.out.println(i);}
        
        scn.close(); // 3. Good practice: close the scanner when done
    }
}
