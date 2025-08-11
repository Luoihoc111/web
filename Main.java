
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        Sinhvien2 sv = new Sinhvien2(sc.nextLine(), sc.nextLine(),sc.nextInt(),sc.nextDouble());
        sv.xinchao();
        System.out.println("Done");
        System.out.println("1");
        sc.close();
        }

    }
