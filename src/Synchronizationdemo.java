class A {
    int count = 0;

    void increment() {
        while (count < 9){
            System.out.print(count + " ");
        count++;
    }
}
}
class B{
    int count =10;
    synchronized void decrement()
    {
        while (count>=1);
            count--;
    }
}
public class Synchronizationdemo extends Thread{
    public void run()
    {
        A aobj=new A();
        aobj.increment();
        System.out.println(aobj.count);
        B bobj=new B();
        bobj.decrement();
    }
    public static void main(String[] args) {
        Synchronizationdemo d1=new Synchronizationdemo();
        Synchronizationdemo d2=new Synchronizationdemo();
        Thread th1=new Thread(d1);
        Thread th2=new Thread(d2);
        th1.start();
//        th2.start();
    }
}


