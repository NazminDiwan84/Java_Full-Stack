package Day2;
import java.util.Scanner;
public class Q_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your purchase amount: ");
        int amount=sc.nextInt();
        int dis;
        if(amount>=5000)
        {
            dis=20;
        }
        else if(amount>=2000)
        {
            dis=10;
        }
        else {
            dis=5;
        }
        switch(dis)
        {
            case 20:
                System.out.println("You have got 20% of discount");
                break;
            case 10:
                System.out.println("You have got 10% of discount");
                break;
            case 5:
                System.out.println("you have got 5% of discount");
                break;
            default:
                System.out.println("No Discount!!!");
        }
    }


}
