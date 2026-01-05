/*
In order to solve the problem of multithreading java software people has introduced synchronization
concept.
==> In order to acheive synchronization in java we have a keyword called "synchronized".
==> It is a technique through which we can control multiple threads but accepting only one thread at all the time.
Synchronization allows only one thread to enter inside the synchronized area for a single object.
Synchronization can be divided into two categories :-

1) Method level synchronization
2) Block level synchronization

1) Method level synchronization :-
In method level synchronization, the entire method gets synchronized so all the thread will wait at method level and
only one thread will enter inside the synchronized area as shown in the diagram.(15-JUL-24)

2) Block level synchronization
In block level synchronization the entire method does not get synchronized, only the part of the method gets
synchronized so all the thread will enter inside the method but only one thread will enter inside the synchronized block

Note :- In between method level synchronization and block level synchronization, block level synchronization is more
preferable because all the threads can enter inside the method so only the PART OF THE METHOD GETS
synchronized so only one thread will enter inside the synchronized block.

How synchronization logic controls multiple threads ?
Every Object has a lock(monitor) in java environment and this lock can be given to only one Thread at a time.
Actually this lock is available with each individual object provided by Object class.

The thread who acquires the lock from the object will enter inside the synchronized area, it will complete its task
without any disturbance because at a time there will be only one thread inside the synchronized area(for single Object).
*This is known as Thread safety in java.

==> The thread which is inside the synchronized area, after completion of its task while going back will release the lock so
the other threads (which are waiting outside for the lock) will get a chance to enter inside the synchronized area by again
taking the lock from the object and submitting it to the synchronization mechanism.
This is how synchronization mechanism controls multiple Threads.

Note :- Synchronization logic can be done by senior programmers in the real time industry because due to poor
synchronization there may be chance of getting deadlock.

 between t1 and t2 thread because they are passing throgh
Object1 where as on the other hand there is no interferenec even in between t3 and t4 threads because they are also
passing through Object2 (another object).
But there may be chance that with t1 Thread, t3 or t4 thread can enter inside the synchronized area at the same time,
simillarly it is also possible that with t2 thread, t3 or t4 thread can enter inside the synchronized area so the conclusion
is, synchronization mechanism does not work with multiple Objects.

Static Synchronization :
If we make our synchronized method as a static method then it is called static synchronization.
Here, To call static synchronized method, object is not required.
The thread will take the lock from class but not object because we can call the static method with the help of class
name.
Unlike Object, we cann't create multiple classes in the same package.


Thread Priority :
==> It is possible in java to assign priority to a Thread. Thread class has provided two predefined methods setPriority(int
newPriority) and getPriority() to set and get the priority of the thread respectively.

==> In java we can set the priority of the Thread in numbers from 1- 10 only where 1 is the minimum priority and 10 is the
maximum priority.

==> Whenever we create a thread in java by default its priority would be 5 that is normal priority.
The user-defined thread created as a part of main thread will acquire the same priority of main Thread.
Thread class has also provided 3 final static variables which are as follows :- Thread.MIN_PRIORITY :- 01
Thread.NORM_PRIORITY : 05
Thread.MAX_PRIORITY :- 10
==> Note :- We can't set the priority of the Thread beyond the limit(1-10) so if we set the priority beyond the limit (1 to 10)
then it will generate an exception java.lang.IllegalArgumentException.
 */

class Table
{
    public synchronized void printTable(int num)
    {
        for(int i=1; i<=10; i++)
        {
            System.out.println(num +" X "+i+" = "+(num*i));
         try
        {
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
        }
        System.out.println(". ................................................. ");
    }
}
public class basciSynchro {
    public static void main(String[] args) {
        Table obj = new Table(); //lock is created
        Runnable r1 = ()-> obj.printTable(5);
        Runnable r2 = ()-> obj.printTable(10);
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        t1.start(); t2.start();
    }
}
