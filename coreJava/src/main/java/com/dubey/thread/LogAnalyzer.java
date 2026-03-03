package com.dubey.thread;

import java.io.*;
import java.nio.file.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public class LogAnalyzer {
    public static void main(String[] args) throws Exception {

        //for window os use path using \\
        String dir = "C:\\Users\\DELL\\Documents\\logs";

        //for linux/mac path using /

        AtomicInteger errorCount = new AtomicInteger();
        AtomicInteger warnCount = new AtomicInteger();
        AtomicInteger infoCount = new AtomicInteger();

        ExecutorService pool = Executors.newFixedThreadPool(5);

        Files.list(Paths.get(dir))
             .filter(Files::isRegularFile)
             .forEach(path -> pool.submit(() -> {
                 try (BufferedReader br = new BufferedReader(new FileReader(path.toFile()))) {
                     String line;
                     while ((line = br.readLine()) != null) {
                         if (line.contains("ERROR")) errorCount.incrementAndGet();
                         else if (line.contains("WARN")) warnCount.incrementAndGet();
                         else if (line.contains("INFO")) infoCount.incrementAndGet();
                     }
                 } catch (IOException e) { e.printStackTrace(); }
             }));

        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("=== Log Summary ===");
        System.out.println("ERROR: " + errorCount.get());
        System.out.println("WARN : " + warnCount.get());
        System.out.println("INFO : " + infoCount.get());
    }
}
