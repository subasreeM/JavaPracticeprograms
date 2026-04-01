import java.util.Scanner;
class Factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the input");
        int input=sc.nextInt();
    
        if(input<0){
            System.out.println("enter a valid input");
            return;
        }
        int fact=1;
            for (int i=2;i<=input;i++){
            fact*=i;
        }
        System.out.println("Factorial of "+input+"is "+fact);
    }
}
