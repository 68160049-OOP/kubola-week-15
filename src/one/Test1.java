package one;
public class Test1 {
    public static void main(String args[]){
        Base1 rr = new Base1();
        rr.z = 0;
        Sub1 s = new Sub1();
        System.out.println("Value of x is : "+s.x);
        s.setX(20);
        System.out.println("Value of x is : "+s.x);

        System.out.println("Value of y is : "+s.y);
        s.setY(20);
        System.out.println("Value of y is : "+s.y);

        System.out.println("Value of z is : "+s.z);
        s.setZ(30);
        System.out.println("Value of z is : "+s.z);

        System.out.println("Value of x is : "+s.a);
        s.setA(20);
        System.out.println("Value of x is : "+s.a);
    }
}