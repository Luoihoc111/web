public class Test {
    private String ten,ngaysinh,diachi;
    public Test(){
           ten="";
           ngaysinh="";
           diachi="";
    }
    public Test(String ten,String ngaysinh,String diachi){
        this.ten=ten;
        this.ngaysinh=ngaysinh;
        this.diachi=diachi;
    }
    
    public void chuanhoa(){
        String[] arr=ten.trim().split("\\s+");
        String name=" ";
        for(String x:arr){
            name+=Character.toUpperCase(x.charAt(0));
            for(int i=1;i<x.length();i++){
                name+=Character.toLowerCase(x.charAt(i));
            }
            name+=" ";
        }
        ten=name.trim();
        StringBuilder sb=new StringBuilder(ngaysinh);
        if(sb.charAt(1)=='/') sb.insert(0, '0');
        if(sb.charAt(4)=='/') sb.insert( 3, '0');
        ngaysinh=sb.toString();
    }
    public String sapxepten(){
        String[] arr=ten.trim().split("\\s++");
        String res="";
        res=arr[arr.length-1];
        for(int i=0;i<arr.length-1;i++){
            res+=" "+arr[i];
        }
        return res.trim();
    }
    public String toString(){
        return ten+" "+ngaysinh+" "+diachi+" ";
    }
}
