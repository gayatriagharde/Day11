/*
In between extends Thread and implements Runnable which one is better and why?
In between extends Thread and implements Runnable, implements Runnable is more better approach due to the
following reasons.
1) In extend Thread class approach, We can't extend any other class further
(Multiple Inheritance not possible by using class) but we can implement multiple interfaces. On the other hand
in implements Runnable approach we can extend a class as well as implement multiple interfaces.
2) In extends Thread class all the Thread class properties are available to sub class so sub class is heavy
weight, the same thing is not available while implementing Runnable interface.
3) In extends Thread class approach we have same target for different Threads but by using
implements we can provide different target for different Threads.
4) In extends Thread class approach we don't have Lambda expression support but by using Runnable interface
we can implement Lambda.
Conclusion :
Implements Runnable Advantage
1) extend a single class
2) Light weight
3) Assigning different targets (Loose coupling)
3) Implemnting Lambda
Drawback of Multithreading :
Multithreading is very good to complete our task as soon as possible but in some situation, It provides some wrong data
or wrong result.
In Data Race or Race condition, all the threads try to access the resource at the same time so the result will be
corrupted.
In multithreading if we want to perform read operation and data is not updatable then multithreading is good but if the
data is updatable data (modifiable data) then multithreading may produce some wrong result or wrong data as shown in
the diagram

 */

class Customer implements Runnable
{
    private int availableSeat = 2;
    private int wantedSeat;
    public Customer(int wantedSeat)
    {
        this.wantedSeat = wantedSeat;
    }
    @Override
    public void run()
    {
        String name = null;
        if(availableSeat >= wantedSeat)
        {
            name = Thread.currentThread().getName();
            System.out.println(wantedSeat+" seat is reserved for "+name);
                 availableSeat = availableSeat - wantedSeat;
        }
        else
        {
            name = Thread.currentThread().getName(); System.err.println("Sorry!!"+name+" seat is not available");
        }

    }
}
public class diffthreadVSrunnable {
    public static void main(String[] args)
    {
        Customer cust = new Customer(10);
        Thread t1 = new Thread(cust,"Virat");
        Thread t2 = new Thread(cust,"Rohit");
        t1.start(); t2.start();
    }
}
