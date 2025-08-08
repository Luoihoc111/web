import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

public class Maintest {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    Test1[] a=new Test1[n];
    for(int i=0;i<n;i++){
        String ma=String.format("%04d", i+1);
        sc.nextLine();
        String ten,ngaysinh,diachi,lop;double gpa;
        ten=sc.nextLine();
        String s=sc.nextLine();
        lop=sc.nextLine();
        gpa=sc.nextDouble();
        int idx=-1;

        for(int j=0;j<s.length();j++){
            if(Character.isAlphabetic(s.charAt(j))){
                idx=j;
                break;
            }
        }
            ngaysinh=s.substring(0, idx);
            diachi=s.substring(idx);
            a[i]= new Test1(ma,ten,ngaysinh,diachi,lop,gpa);
            a[i].chuanhoa();
    }
    Arrays.sort(a,new Comparator<Test1>() {
        public int compare(Test1 a,Test1 b){
               return a.sapxepten().compareTo(b.sapxepten());
        }
    });
    for(Test1 x:a){
        System.out.println(x);
    }
    
   sc.close();
}
}

