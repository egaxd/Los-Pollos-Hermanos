package model.secret;

public class Log {
    private String day;
    private float earnings;

    public Log (String day , float earnings){
        this.day=day;
        this.earnings = earnings;
    }

    public void show(){
        if(earnings>0){
            System.out.println("El día: "+day+" hubo un ingreso de: "+earnings);
        }else{
            System.out.println("El día: "+day+" hubo una perdida de: "+earnings);
        }
        
    }

    public String getDay() {
        return day;
    }
    public void setDay(String day) {
        this.day = day;
    }
    public float getEarnings() {
        return earnings;
    }
    public void setEarnings(float earnings) {
        this.earnings = earnings;
    }

    
}
