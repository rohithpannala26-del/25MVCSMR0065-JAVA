package week4;
class sai{
    int asset(){
        return 600000;
    }
}
class charan extends sai{
    int asset(){
        return 500000;
    }
}
public class AssetEx {
    public static void main(String[] args) {
        sai obj =new sai();
        System.out.println(obj.asset());
        charan obj1=new charan();
        System.out.println(obj1.asset());

    }
}
