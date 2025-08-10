import java.util.*;
import java.lang.*;
interface utility
{
    public void get_details();
    public void set_details();
}
public class Main {
    
    static void main_menu()
    {
        System.out.println();
        System.out.println("============>>>WELCOME TO SHOWROOM MANAGEMENT SYSTEM<<<============");
        System.out.println();
        System.out.println("================<<<ENTER YOUR CHOICE>>>================");
        System.out.println();
        System.out.println("(1) ADD SHOWROOM \t\t\t (2) ADD EMPLOYEES");
        System.out.println();
        System.out.println("(3) ADD CARS \t\t\t\t (4) GET SHOWROOMS");
        System.out.println();
        System.out.println("(5) GET EMPLOYEES \t\t\t (6) GET CARS");
        System.out.println();
        System.out.println("===============================>>> ENTER 0 TO EXIT <<<===============================");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Showroom showroom[] = new Showroom[5];
        Employ employ[] = new Employ[5];
        Cars cars[] = new Cars[5];
        int car_cnt=0;
        int emp_cnt=0;
        int showroom_cnt=0;
        int choice=100;
        while(choice!=0)
        {
            main_menu();
            if (!sc.hasNextInt()) break;
            choice = sc.nextInt();
            while(choice!=9 && choice!=0)
            {
                switch (choice) {
                    case 1:
                        showroom[showroom_cnt] = new Showroom();
                        showroom[showroom_cnt].set_details();
                        showroom_cnt++;
                        System.out.println();
                        System.out.println("(1) ADD NEW SHOWROOM");
                        System.out.println("(9) GO BACK TO MAIN MENU");
                        choice = sc.nextInt();
                        break;
                    case 2:
                        employ[emp_cnt] = new Employ();
                        employ[emp_cnt].set_details();
                        emp_cnt++;
                        System.out.println();
                        System.out.println("(1) ADD NEW SHOWROOM");
                        System.out.println("(9) GO BACK TO MAIN MENU");
                        choice = sc.nextInt();
                        break;
                    case 3:
                        cars[car_cnt] = new Cars();
                        cars[car_cnt].set_details();
                        car_cnt++;
                        System.out.println();
                        System.out.println("(1) ADD NEW SHOWROOM");
                        System.out.println("(9) GO BACK TO MAIN MENU");
                        choice = sc.nextInt();
                        break;
                    case 4:
                        for(int i=0;i<showroom_cnt;i++)
                        {
                            showroom[i].get_details();
                            System.out.println();
                            System.out.println();
                        }
                        System.out.println();
                        System.out.println("(1) ADD NEW SHOWROOM");
                        System.out.println("(2) GO BACK TO MAIN MENU");
                        choice = sc.nextInt();
                        break;
                    case 5:
                        for(int i=0;i<emp_cnt;i++)
                        {
                            employ[i].get_details();
                            System.out.println();
                            System.out.println();
                        }
                        System.out.println();
                        System.out.println("(1) ADD NEW SHOWROOM");
                        System.out.println("(2) GO BACK TO MAIN MENU");
                        choice = sc.nextInt();
                        break;
                    case 6:
                        for(int i=0;i<car_cnt;i++)
                        {
                            cars[i].get_details();
                            System.out.println();
                            System.out.println();
                        }
                        System.out.println();
                        System.out.println("(1) ADD NEW SHOWROOM");
                        System.out.println("(2) GO BACK TO MAIN MENU");
                        choice = sc.nextInt();
                        break;
                    default:
                        System.out.println("ENTER VALID CHOICE: ");
                        break;
                    
                }
            }
        }
    }
}
