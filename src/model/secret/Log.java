package model.secret;

public class Log {
    private String day;
    private float earnings;
    private boolean active;

    public Log(String day , float earnings) {
        this.day = day;
        this.earnings = earnings;
        this.active = true;
    }

    public void show() {
        if (earnings>0) {
            System.out.print("\tEl día: "+day+" hubo un ingreso de: "+earnings+"\n");
        } else if (earnings < 0) {
            System.out.print("\tEl día: "+day+" hubo una pérdida de: "+earnings+"\n");
        } else {
            System.out.print("\tEl día: "+day+" no hubo ganancias ni pérdidas.\n");
        }
        
    }

    public String getDay() { return day; }
    public void setDay(String day) { this.day = day; }

    public float getEarnings() { return earnings; }
    public void setEarnings(float earnings) { this.earnings = earnings; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
