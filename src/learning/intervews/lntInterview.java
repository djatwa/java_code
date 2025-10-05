package learning.intervews;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class lntInterview {
    public static void main(String[] args) {
       /* threadpool of size 3 using executor framework
        print integers 1 to 100 in sequential order
        using all 3 thread
        print thread name along with integers*/
        int n=3;
        ExecutorService executor  = Executors.newFixedThreadPool(n);
        //int num = 0;
        for(int i=0;i<100;i++){
            int finalI = i;
            executor.submit(()->{
                final int num = finalI;
                System.out.println("Thread" + Thread.currentThread().getName()+ " "+ num);
            });
        }
    }
}
