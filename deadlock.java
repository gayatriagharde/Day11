/*
==> It is a situation where two or more than two threads are in blocked state forever, here threads are waiting to
acquire another thread resource without releasing it's own resource.
==> This situation happens when multiple threads demands same resource without releasing its own attached resource so as
a result we get Deadlock situation and our execution of the program will go to an infinite state

Daemon Thread [Service Level Thread]
==> Daemon thread is a low- priority thread which is used to provide background maintenance.
==> The main purpose of of Daemon thread to provide services to the user thread.
==> JVM can't terminate the program till any of the non-daemon (user) thread is active, once all the user thread will be
completed then JVM will automatically terminate all Daemon threads, which are running in the background to
support user threads.
==> The example of Daemon thread is Garbage Collection thread, which is running in
the background for memory management.
In order to make a thread as a Daemon thread , we should use setDaemon(true) which is a non static method Threa
 */
public class deadlock {
    public static void main(String[] args) {
        String resource1 = "India";
        String resource2 = "Hindtustan";
// t1 tries to lock resource1 then resource2
        Thread t1 = new Thread() {
            @Override
            public void run() {
                synchronized (resource1) {
                    System.out.println("Thread 1: locked resource 1");
                    try {
                        Thread.sleep(1000);
                    } catch (Exception e) {
                    }
                    synchronized (resource2) //Nested synchronized block
                    {
                        System.out.println("Thread 1: locked resource 2");
                    }
                }
            }
        };
        // t2 tries to lock resource2 then resource1
        Thread t2 = new Thread()
        {
            @Override
            public void run()
            {
                synchronized (resource2)
                {
                    System.out.println("Thread 2: locked resource 2"); try
                {
                    Thread.sleep(1000);
                }
                catch (Exception e)
                {}
                    synchronized (resource1) //Nested synchronized block
                    {
                        System.out.println("Thread 2: locked resource 1");
                    }
                }
            }
        };
        t1.start();
        t2.start();
    }
}