// Write a program that utilizes a 
// while-loop to read a set of five floating-point 
// values from user input. Include code to prevent 
// an endless loop. Ask the user to enter the values, 
// then print the following data:

// Total
// Average
// Maximum
// Minimum
// Interest on total at 20%
// Compile and submit your pseudocode, source code, and screenshots of the application executing the application, the results and GIT repository in a single document.

import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class LoopAVG {

    private static Map<Integer,Double> ValDict = new HashMap<>();
    private static Map<String,Double> ResDict = new HashMap<>();
        public static void main(String[] args) {
            getvalues();
            returnValues();
        }


        public static void getvalues(){
            Scanner sc = new Scanner(System.in);  
            int Count = 1;

            do{
                double Amount = 0;
                System.out.print("Enter Amount #" + Count + ": ");
                while (!sc.hasNextDouble()) {
                System.out.print("Invalid input. Please enter a valid amount " +Count +": ");
                sc.next(); 
                }

                Amount = sc.nextDouble();
                if (!ValDict.containsKey(Count)) {
                    ValDict.put(Count,Amount);
                }

                Count++;
            }while(Count <=5);
        }
        

        public static void returnValues(){
            double Total = 0;
            double Avg = 0;
            double min = 0;
            double max = 0;
            double interest = 0;
            for (double Value: ValDict.values()){
               Total += Value;
            }
           Avg = Total / ValDict.size();
           min = Collections.min(ValDict.values());
           max = Collections.max(ValDict.values());
           interest = (Total * .20 );
           if (!ResDict.containsKey("Total")) {
                    ResDict.put("Total",Total);
                }
           if (!ResDict.containsKey("Average")) {
                    ResDict.put("Average",Avg);
                }
           if (!ResDict.containsKey("Maximun Amount")) {
                    ResDict.put("Maximun Amount",max);
                }
           if (!ResDict.containsKey("Interest")) {
                    ResDict.put("Interest",interest);
                }
          if (!ResDict.containsKey("Minumun Amount")) {
                    ResDict.put("Minumun Amount",min);
                }

         ResDict.entrySet()
       .stream()
       .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
       .forEach(e ->
           System.out.println(e.getKey() + ": " + e.getValue())
       );

        }
        
}
