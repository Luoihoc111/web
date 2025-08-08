public class Test1 extends Test {
    private String ma,lop;
    private double gpa;
    public Test1(String ma,String ten,String ngaysinh,String diachi,String lop,double gpa){
        super(ten, ngaysinh, diachi);
        this.ma=ma;
        this.lop=lop;
        this.gpa=gpa;
    }
    
    public String toString(){
        return ma+" "+super.toString()+lop+" "+String.format("%.2f",gpa);
    }
}
