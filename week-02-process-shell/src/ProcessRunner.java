import java.io.*;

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
        ProcessBuilder pb = new ProcessBuilder(args);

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

            int exitCode = process.waitFor();

            stdoutThread.join();
            stderrThread.join();

            if(exitCode!=0){
                System.err.println("[ERR] Process Failed with Exit code: " + exitCode);
                System.exit(exitCode);
            }



        } catch (IOException e) {
            System.err.println("I/O error" + e.getMessage());
            System.exit(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.exit(1);
        }
    }
}
