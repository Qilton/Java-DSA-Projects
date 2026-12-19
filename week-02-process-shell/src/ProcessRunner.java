import java.io.*;

/**
 * Day 8: Process Spawner - Run an OS command via ProcessBuilder, capture stdout, print exit code.
 * Day 9: Stream Capture & Errors - Capture stdout and stderr separately; handle non-zero exit codes.
 * Day 10: Timeouts & Killing - Add --timeout using waitFor(time, unit) and destroyForcibly().
 */
public class ProcessRunner {
    public static void main(String[] args) {
        // TODO: Implement Day 8-10 ProcessRunner
        if(args.length==0){
            System.err.println("No args");
            System.exit(1);
        }
        ProcessBuilder pb=new ProcessBuilder(args);
        try{
            Process process = pb.start();

           try( BufferedReader reader=new BufferedReader(new InputStreamReader(process.getInputStream()))){
               String line;

               while((line=reader.readLine())!=null){
                   System.out.println(line);
               }
               int exitCode=process.waitFor();

               System.out.println("Exit code: " + exitCode);
           }



        }catch (IOException e){
            System.err.println("I/O error"+ e.getMessage());
            System.exit(1);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
            System.exit(1);
        }
    }
}
