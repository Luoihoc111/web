package Sinhvien;

public class Nguoi{
protected String ten,gioitinh;
protected int tuoi;
public Nguoi(String ten, String gioitinh, int tuoi){
    this.ten=ten;
    this.gioitinh=gioitinh;
    this.tuoi=tuoi;
}
public void xinchao(){
        System.out.println("Xin chao!");
}
public String toString(){
    return ten+" "+tuoi+" "+gioitinh;
}
}