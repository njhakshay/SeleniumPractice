package testJava;

public class Test1 {
    public void testing1(){
        System.out.println("testing1");
    }
    public void testing3(){
        System.out.println("testing3 parent");
    }
}
class Test2 extends Test1{
    public void testing2(){
        System.out.println("testing2");
    }
}
class Test3 extends Test2{
    public void testing3(){
        System.out.println("testing3");
    }

    public static void main(String[] args){
        Test1 test = new Test2();
        test.testing3();
    }
}
