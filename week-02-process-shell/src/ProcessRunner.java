import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Day 8: Process Spawner - Run an OS command via ProcessBuilder, capture stdout, print exit code.
 * Day 9: Stream Capture & Errors - Capture stdout and stderr separately; handle non-zero exit codes.
 * Day 10: Timeouts & Killing - Add --timeout using waitFor(time, unit) and destroyForcibly().
 */
public class ProcessRunner {
    public static void main(String[] args) {
        // TODO: Implement Day 8-10 ProcessRunner
        if (args.length == 0) {
            System.err.println("No args");
            System.exit(1);
        }
        List<String> pbargs = new ArrayList<String>();

        int timeout = 0;
        boolean timedout = false;
        boolean timeoutexecution = false;

        if (args[0].equals("--timeout")) {
            if (args.length > 2 ) {
                try{
                    timeout = Integer.parseInt(args[1]);
                }catch (NumberFormatException e){
                    System.err.println("Timeout format is invalid " + e.getMessage());
                    System.exit(1);
                }
                if(timeout<0){
                    System.err.println("Timeout must not be negative");
                    System.exit(1);
                }
                timeoutexecution = true;
            } else {
                System.err.println("The timeout is not there or no commands after that");
                System.exit(1);
            }

            for (int i = 2; i < args.length; i++) {
                pbargs.add(args[i]);
            }
        } else {
            pbargs = Arrays.asList(args);
        }

        ProcessBuilder pb = new ProcessBuilder(pbargs);

        try {
            Process process = pb.start();
            Thread stdoutThread = new Thread(() -> {
                try {
                    process.getInputStream().transferTo(System.out);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            stdoutThread.start();

            Thread stderrThread = new Thread(() -> {
                try {
                    process.getErrorStream().transferTo(System.err);
                } catch (IOException e) {
                    e.printStackTrace();
                }

            });
            stderrThread.start();
            if (timeoutexecution) {
                boolean finished = process.waitFor(timeout, TimeUnit.SECONDS);

                if (!finished) {
                    timedout = true;
                    process.destroyForcibly();
                    process.waitFor();

                }
            } else {
                process.waitFor();
            }


            stdoutThread.join();
            stderrThread.join();
            int exitCode = process.exitValue();

            if (timedout) {
                System.err.println("[ERR] Process timed out after " + timeout + " seconds");
                System.exit(124);
            }

            if (exitCode != 0) {
                System.err.println("[ERR] Process Failed with Exit code: " + exitCode);
                System.exit(exitCode);
            }

        } catch (IOException e) {
            System.err.println("I/O error " + e.getMessage());
            System.exit(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.exit(1);
        }
    }
}
