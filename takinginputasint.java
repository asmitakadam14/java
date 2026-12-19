// 1. Add this import statement

import java.util.Scanner;

public class takinginputasint {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        
        //int n =Integer.parseInt(scn.nextline());
      // System.out.println("You entered: " + n); 
        // for(int i=0;i<=6;i++){
         //System.out.println(i);}
        
        //scn.close(); // 3. Good practice: close the scanner when done
        String name =scn.nextLine();
        System.out.println(name  +"\nNice too meet you!!");
        scn.close(); 
    }
}
