package edu.curtin.cron;
import java.io.*;

/**
 * The logger is in charge of writing output to 'cron.log'. It does this in its own thread, but 
 * assumes that other threads will call the setMessage() in order to provide messages to log. (You 
 * need to fill in the details!)
 */
public class Logger
{

    private Thread loggerThread;
    private String message = null;
    private final Object monitor = new Object();

    public void setMessage(String newMessage)
    {   
        synchronized (monitor) {
            while (message != null) {
                try {
                    monitor.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            message = newMessage;
            monitor.notify();

        }
    }
    
    public void start()
    {
        loggerThread = new Thread(() -> {
           while (true) {
               String msgToLog = null;

               synchronized (monitor) {
                   while (message == null) {
                       try {
                           monitor.wait();

                       } catch (InterruptedException e) {
                           System.err.println("Logger stopped.");
                           return;
                       }
                   }
                   msgToLog = message;
                   message = null;
                   monitor.notify();
               }

               try (PrintWriter writer = new PrintWriter(new FileWriter("cron.log", true))) {
                   writer.println(msgToLog);
               } catch (IOException e) {
                   System.err.println("Failed to log message: " + e.getMessage());
               }

           }
        });

        loggerThread.start();

    }
    
    public void stop()
    {
        if (loggerThread != null && loggerThread.isAlive()) {
            loggerThread.interrupt();
        }

    }
}
