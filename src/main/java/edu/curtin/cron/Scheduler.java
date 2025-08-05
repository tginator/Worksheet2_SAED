package edu.curtin.cron;
import java.util.*;

/**
 * The scheduler keeps track of all the jobs, and runs each one at the appropriate time. (You need
 * to fill in the details!)
 */
public class Scheduler
{
    // TODO: ...
    private Thread schedulerThread;
    private List<Job> jobs = new ArrayList<>();
    private final Object mutex = new Object();

    public void addJob(Job newJob)
    {

        synchronized (mutex) {

            jobs.add(newJob);

        }
    }
    
    public void start()
    {
        schedulerThread = new Thread(() -> {
            int secondsPassed = 0;

            while(true) {
                try {
                    synchronized (mutex) {
                        for (Job job : jobs) {
                            if (secondsPassed % job.getDelay() == 0) {
                                new Thread(job).start();
                            }
                        }
                    }

                    Thread.sleep(1000);
                    secondsPassed++;
                } catch (InterruptedException e) {
                    System.out.println("Scheduler stopped.");
                    break;
                }
            }
        });

        schedulerThread.start(); // Launch scheduler

    }

    public void stop()
    {

        if (schedulerThread != null && schedulerThread.isAlive()) {
            schedulerThread.interrupt();
        }

    }
}
