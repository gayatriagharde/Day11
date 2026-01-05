/*
Thread life cycle :
As we know a thread is well known for Independent execution and it contains a life cycle which internally contains
5 states (Phases).
During the life cycle of a thread, It can pass from thses 5 states. At a time a thread can reside to only one state of the
given 5 states.
1) NEW State (Born state)
2) RUNNABLE state (Ready to Run state) [Thread Pool]
3) RUNNING state
4) WAITING / BLOCKED state
5) EXIT/Dead state
New State :-
==> Whenever we create a thread instance(Thread Object) a thread comes to new state OR born state. New state does not
mean that the Thread has started yet only the object or instance of Thread has been created.
Runnable state :-
==> Whenever we call start() method on thread object, A thread moves to Runnable state i.e Ready to run state. Here
Thread schedular is responsible to select/pick a particular Thread from Runnable state and sending that particular
thread to Running state for execution.
Running state :-
==> If a thread is in Running state that means the thread is executing its own run() method.
From Running state a thread can move to waiting state either by an order of thread schedular or user has written
some method(wait(), join() or sleep()) to put the thread into temporarly waiting state.
From Running state the Thread may also move to Runnable state directly, if user has written Thread.yield() method
explicitly.
Waiting state :-
==> A thread is in waiting state means it is waiting for it's time period to complete. Once the time period will be
completed then it will re-enter inside the Runnable state to complete its remaining task.
Dead or Exit :
==> Once a thread has successfully completed its run method then the thread will move to dead state. Please remember
once a thread is dead we can't restart a thread in java.
IQ :- If we write Thread.sleep(1000) then exactly after 1 sec the Thread will
re-start?
Ans :- No, We can't say that the Thread will directly move from waiting state to Running state.
The Thread will definetly wait for 1 sec in the waiting mode and then again it will re-enter into Runnable state which
is control by Thread Schedular so we can't say that the Thread will re-start just after 1 sec.

Anonymous inner class with Thread class ?
As we know, In order to create a thread, Thread class must be super class so instead of making Thread class as a
super class. We can use
Anonmumous inner class concept.

 */

public class lifeCyclethread
{
    public static void main(String[] args) {

        Thread t1 = new Thread()
        {
            @Override
            public void run()
            {
                String name = Thread.currentThread().getName();
                System.out.println("Thread name is :"+name);
            }
        };
        t1.start();
        String name = Thread.currentThread().getName(); System.out.println("Current Threda name is:"+name);
    }
}
