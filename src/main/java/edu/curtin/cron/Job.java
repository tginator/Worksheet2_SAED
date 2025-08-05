package edu.curtin.cron;
import java.io.*;

/**
 * Represents a job (command) to be run, and performs the execution. (You need to fill in the 
 * details!)
 */
public class Job implements Runnable
{

    private String cmd;
    private int delay;
    private Logger logger;

    // tmp
    public Job(String cmd, int delay, Logger logger) {
        this.cmd = cmd;
        this.delay = delay;
        this.logger = logger;
    }

    @Override
    public void run() {

        try {
            // Assume 'command' is a string containing the command the
            // execute. Then we initially run it as follows:
            Process proc = Runtime.getRuntime().exec(cmd);

            // Arrange to capture the command's output, line by line.
            StringBuilder output = new StringBuilder();
            BufferedReader reader = new BufferedReader(new InputStreamReader(proc.getInputStream()));
            String line = reader.readLine();
        
            while(line != null)
            {
                output.append(line);
                output.append('\n');
                line = reader.readLine();
            }
            // We've now reached the end of the command's output, which
            // generally means the command has finished.
            logger.setMessage(cmd + ": " + output.toString());

            } catch(IOException e) {
            // If we reach here, the command failed to run.
            logger.setMessage("Error running command: " + e.getMessage());
    }
}

    public int getDelay() {
        return this.delay;

    }
}
