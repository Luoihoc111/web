public class Sinhvien2 extends Nguoi {
private double diemthi;
public Sinhvien2(String ten, String gioitinh, int tuoi, double diemthi){
super(ten, gioitinh, tuoi);
this.diemthi = diemthi;
}

public String toString(){
    return super.toString()+String.format("%.2f", diemthi);
}
}
