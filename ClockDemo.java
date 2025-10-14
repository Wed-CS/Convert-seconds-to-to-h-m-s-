package clock;
/**
Wed Badahdah
445002329
Group\1
 */
import java.util.Scanner;
public class ClockDemo {
    
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int h, m, s, x;

        System.out.println("Enter the time in seconds");
        x = scanner.nextInt();
        Clock firstClock = new Clock(x);

        System.out.println("Enter three integers representing the time in hours, minutes, and seconds");

        System.out.print("Hours:");
        h = scanner.nextInt();
        while (h>=24||h<0){
            System.out.print("The hours must be between 0-23\nHours:");
            h = scanner.nextInt();
        }

        System.out.print("Minutes:");
        m = scanner.nextInt();
        while (m>=60||m<0){
            System.out.print("The minutes must be between 0-59\nMinutes:");
            m = scanner.nextInt();
        }
        
        System.out.print("Seconds:");
        s = scanner.nextInt();
        while (s>=60||s<0){
            System.out.print("The seconds must be between 0-59\nSeconds:");
            s = scanner.nextInt();
        }

        Clock secondClock = new Clock(h,m,s);
        
        secondClock.Clockinfo();
        firstClock.Clockinfo();
        
        System.out.println("Is firstClock equal to SecondClock? " + firstClock.isEqual(secondClock) + "\n");
        
        Clock [] Clocks = {firstClock, secondClock};
        
        Clock maxClock = Clock.maximum(Clocks);
        System.out.print("The maximum number of hours, minutes, and seconds within the array is: ");
        maxClock.Clockinfo();
    }  
}