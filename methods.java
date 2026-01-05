/*
join() method of Thread class :
The main purpose of join() method to put the current thread into waiting state until the other thread finish its
execution.
Here the currently executing thread stops its execution and the thread goes into the waiting state. The current thread
remains in the wait state until the thread on which the join() method is invoked has achieved its dead state.
It also throws checked exception i.e InterruptedException so better to use try catch or declare the method as throws.
It is a non static method so we can call this method with the help of Thread object reference.
 */
class Join extends Thread
{
    @Override
    public void run()
    {
        for(int i=1; i<=5; i++)
        {
            System.out.println("i value is :"+i);
        try
        {
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
        }
    }
}
public class methods {
    public static void main(String[] args) throws InterruptedException
    {
        System.out.println("Main Thread Started!!!!!");
        Join j1 = new Join();
        Join j2 = new Join();
        Join j3 = new Join();

        j1.start();
        j1.join();
        j2.start();
        j3.start();
        System.out.println("Main Thread Ended");
    }
}
