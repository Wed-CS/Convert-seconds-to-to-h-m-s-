package clock;
/**
Wed Badahdah
445002329
Group\1
 */
public class Clock {
    private int hours;
    private int minutes;
    private int seconds;
    
    public Clock() {
        this.hours = 12;
        this.minutes = 0;
        this.seconds = 0;
    }
    
    public Clock(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    public Clock(int secondsSinceMidnight) {
        int h, m;
        h = secondsSinceMidnight / 3600;
        this.hours = h;
        secondsSinceMidnight -= (h*3600);
        m = secondsSinceMidnight / 60;
        this.minutes = m;
        secondsSinceMidnight -= (m*60);
        this.seconds = secondsSinceMidnight;
    }
    
    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }

    public int getSeconds() {
        return seconds;
    }

    public void setSeconds(int seconds) {
        this.seconds = seconds;
    }

    public void Clockinfo(){

        if (this.hours>9)
        System.out.print("(" + this.hours + ":");
        else{
        System.out.print("(" + "0"+this.hours + ":");}

        if (this.minutes>9)
        System.out.print(this.minutes + ":");
        else{
        System.out.print("0"+this.minutes + ":");}
        
        if (this.seconds>9)
        System.out.println(this.seconds + ")");
        else{
        System.out.println("0"+this.seconds + ")");}

    }
    public boolean isEqual(Clock second){
        if ((this.hours == (second.hours))&&(this.minutes == (second.minutes))&&(this.seconds == (second.seconds)))
            return true;
        else
            return false;
    }
    
    public static Clock maximum(Clock[] clockArray) {
        Clock maxClock = clockArray[0];
        
        for (int i = 1; i < clockArray.length; i++) {
            if (clockArray[i].hours > maxClock.hours ||
                (clockArray[i].hours == maxClock.hours && clockArray[i].minutes > maxClock.minutes) ||
                (clockArray[i].hours == maxClock.hours && clockArray[i].minutes == maxClock.minutes && clockArray[i].seconds > maxClock.seconds)) {
                maxClock = clockArray[i];
            }
        }
     return maxClock;
    }
}