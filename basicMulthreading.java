/*
Uniprocessing :-
In uniprocessing, only one process can occupy the memory So the major drawbacks are
1) Memory is westage
2) Resources are westage
3) Cpu is idle

To avoid the above said problem, multitasking is introduced.
In multitasking multiple task can concurrently work with CPU so, our task will be completed as soon as possible.
Multitasking is further divided into two categories.
a) Process based Multitasking
b) Thread based Multitasking

Process based Multitasking :
If a CPU is switching from one subtask(Thread) of one process to
another subtask of another process then it is called Process based Multitasking.
Thread based Multitasking :
If a CPU is switching from one subtask(Thread) to another subtask within the same process then it is called Thread
based Multitasking.

Thread :-
==> A thread is light weight process and it is the basic unit of CPU which can run concurrently with another thread within
the same context (process).
==> It is well known for independent execution. The main purpose of multithreading to boost the execution sequence.
A thread can run with another thread at the same time so our task will be completed as soon as possible.
In java whenever we define main method then JVM internally creates a thread called main thread.
Program that describes that main is a Thread :
Whenever we define main method then JVM will create main thread internally under main group, the purpose of this
main thread to execute the entire main method.
In java there is a predefined class called Thread available in java.lang package, this class contains a predefined
static method currentThread() which will provide currently executing Thread.
Thread t = Thread.currentThread(); //Factory Method
Thread class has provided predefined method getName() to get the name of the Thread.


How to create user-defined thread ?
We can create user-defined thread by using the following two packages

1) By using java.lang package
2) By using java.util.concurrent package

Creating user-defind Thread by using java.lang package :
By using java.lang package we can create user-defined thread by using anyone of the following two approaches :
1) By extending java.lang.Thread class
2) By implementing java.lang.Runnable interface
Note :- Thread is a predefined class available in java.lang package where as Runnable is a predefined interface
available in java.lang Package.

==================================================================================================================
In entire Multithreading start() is the only method which is responsible to create a new thread.
public synchronized void start() :
start() is a predefined non static method of Thread class which internally performs the following two tasks :
1) It will make a request to the O.S to assign a new thread for concurrent execution.
2) It will implicitly call run() method.
public boolean isAlive() :-
It is a predefined non static method of Thread class through which we can find out whether a thread has started or not
?
As we know a new thread is created/started after calling start() method so if we use isAlive() method before start()
method, it will return false but if the same isAlive() method if we invoke after the start() method, it will return true.
We can't restart a thread in java if we try to restart then It will generate an exception i.e
java.lang.IllegalThreadStateException

 */
class MyThread extends Thread
{
    @Override
    public void run()
    {
        System.out.println("Child Thread is running!!!");
    }
}
public class basicMulthreading {
    public static void main(String[] args) {
        System.out.println("Main Thread started. .....................................");
        MyThread mt = new MyThread();
        mt.start();
        System.out.println("Main Thread ended. ................................... ");
    }
}