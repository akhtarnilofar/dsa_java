import java.util.Scanner;
import java.util.regex.Pattern;

public class pattern {
    public void pattern1(int n) {
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print("*");
            }
        System.out.println();
        }
    }
    public void pattern2(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public void pattern3(int n){
        for(int i=1;i<=n;i++){
           for (int j = 1; j <=i; j++) {
            System.out.print(j + " ");
           }
            System.out.println();
        }
    }
    public void pattern4(int n){
        for(int i=1;i<=n;i++){
           for (int j = 1; j <=i; j++) {
            System.out.print(i + " ");
           }
            System.out.println();
        }
    }
    public void pattern5(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=n-i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public void pattern6(int n){
        for(int i=1;i<n;i++){
            for(int j=1;j<=n-i+1; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public void pattern7(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i-1; j++) {
                System.out.print(" ");
            }
            for (int k=0; k< 2*i+1; k++) {
                System.out.print("*");
            }
            for(int l=0;l<n-i-1; l++){
                System.out.print(" ");
            }
            System.out.println();   
        }
    }
    public void pattern8(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            for (int k=0; k<2*n -(2*i-1); k++) {
                System.out.print("*");
            }
            for(int l=0;l<i; l++){
                System.out.print(" ");
            }
            System.out.println();   
        }
    }
    public void pattern9(int n){
        for (int i = 1; i <= 2*n-1; i++) {
            int stars = i;
            if(i>n){
                stars = 2*n-i;
            }
            for (int j = 0; j < stars; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public void pattern10(int n){
        int start =1;
        for (int i = 0; i <n; i++) {
            if(i %2 == 0){
                start =1;
            }
            else{
                start = 0;
            }
            for (int j = 0; j <= i; j++) {
                System.out.print(start);
                start = 1-start;
            }
            System.out.println();
        }
    }
    public void pattern11(int n){
        int space = 2*(n-1);
        for (int i = 1; i <= n; i++) {
            //numbers
            for(int j = 1; j<=i; j++){
                System.out.print(j);
            }

            //space
            for(int j = 1; j<= space; j++){
                System.out.print(" ");
            }

            //number
            for(int j = i ; j>= 1; j--){
                System.out.print(j);
            }
            System.out.println();
            space -= 2;
        }
    }
    public void pattern12(int n){
        int num =1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");    
                num = num+1;           
            }
            for (int j = 0; j < i-1; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public  void pattern13(int n){
        for (int i = 0; i < n ; i++) {
            for (char ch = 'A'; ch <= 'A' +i; ch++) {
                System.out.print(ch + "");
            }
            System.out.println();
        }
    }
    public  void pattern14(int n){
        for (int i = 0; i < n ; i++) {
            for (char ch = 'A'; ch <= 'A'+(n-i-1); ch++) {
                System.out.print(ch + "");
            }
            System.out.println();
        }
    }
    public  void pattern15(int n){
        for (int i = 0; i < n ; i++) {
            char ch = (char) ('A' + i);
            for (int j = 0; j<= i; j++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public void pattern16(int n){
        for (int i = 0; i < n; i++) {
            //space
            for (int j = 0; j < n-i-1; j++) {
                System.out.print(" ");
            }
            //char
            char ch = 'A';
            int breakpoint = (2*i-1) /2;
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print(ch);
                if(j <=breakpoint){
                    ch++;
                }
                else{
                    ch--;
                }
            }
            //space
            for (int j = 0; j < n-i-1; j++) {
                System.out.print(" ");
            }
            System.out.println();   
        }
    }
    public void pattern17(int n){
        for (int i = 0; i < n; i++) {
            for(char ch =  (char) ('E' - i) ; ch<= 'E'; ch++){
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public  void pattern18(int n){
        int inis = 0;
        for(int i =0; i<n; i++){
            //stars
            for(int j = 1; j<= n-i ; j++)
            {
                System.out.print("*");
            }
            //space
            for(int j = 0; j< inis; j++){
                System.out.print(" ");  
            }
            //stars
            for(int j = 1; j<= n-i ; j++)
            {
                System.out.print("*");
            }
            inis += 2;
            System.out.println();
        }
       inis = 2*n -2;
       for(int i = 1; i<= n ;i++){
        //stars
            for(int j = 1; j<= i ; j++)
            {
                System.out.print("*");
            }
            //space
            for(int j = 0; j< inis; j++){
                System.out.print(" ");  
            }
            //stars
            for(int j = 1; j<= i ; j++)
            {
                System.out.print("*");
            }
            inis -= 2;
            System.out.println();
       }
    }
    public void pattern19(int n){
        int spaces = 2*n -2;
        for(int i = 1; i<= 2*n-1; i++){
            int stars = i;
            if(i>n){
                stars = 2*n -i;
            }
            //stars
            for(int j = 1; j <= stars; j++){
                 System.out.print("*");
            }  
            //spaces
            for(int j = 1; j <= spaces ; j++){
                System.out.print(" ");
            }
            //stars
            for(int j = 1; j <= stars; j++){
                 System.out.print("*");
            }  
            System.out.println();
             if(i<n){
                spaces -= 2;
            }
            else{
                spaces += 2;
            }
        }

    }
    public void pattern20(int n){
    for (int i = 0; i < n; i++) {
        for(int j= 0; j< n; j++){
            if(i == 0 || j == 0 || i == n-1 || j == n-1){
                System.out.print("*");
            }
            else{
                System.out.print(" ");
            }
        }
        System.out.println();
    }
   }
    public void pattern21(int n){
        for(int i =0;i <2*n-1; i++){
            for(int j = 0; j< 2*n-1; j++){
                int top = i;
                int left = j;
                int right = (2*n -2) - j;
                int down = (2*n -2) - i;
                System.out.print((n - Math.min(Math.min(top, down),Math.min(left, right))) + " ");
            }
            System.out.println();
        }
    } 
   public static void main(String[] args) {
        int t;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of test cases:");
        t =sc.nextInt();

       pattern obj = new pattern();
        for (int i = 0; i < t; i++) {
            System.out.println("Enter n:");
            int n = sc.nextInt();
            // obj.pattern7(n);
             obj.pattern21(n);
        }
        sc.close();
    }
}






