package CreationalDesignPattern.singleton;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

public class Logger {
    private static Logger instance ;
    private Logger(){}

    public void info(String message){
        log("INFO", message);
    }

    private void log(String logLeval , String message){
        String format = new SimpleDateFormat("yy-MM-DD ").format(new Date());
        System.out.println(String.format("%s[%s]:%s" , format, logLeval, message));
    }
    public static Logger getInstance(){
        if(instance == null) {
            synchronized (Logger.class){
                if(instance == null)
                    instance = new Logger();
            }
        }
        return instance;
    }
    public static void main(String[] args) {
        Logger log = Logger.getInstance();
        log.info("Calling info logging ");
    }

}
