package Exile.service.basic;

public class OnOff {
    public String ParseOnOff(boolean a) {
        if(a) {
            return "On";
        } else {
            return "Off";
        }
    }
}
