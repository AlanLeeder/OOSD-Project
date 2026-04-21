public class Booking {

    private int appointmentId;
    private String serviceName;
    private String date;
    private String time;
    private String status;

    public Booking(int appointmentId, String serviceName, String date, String time, String status){
        this.serviceName = serviceName;
        this.date = date;
        this.time = time;
        this.status = status;
        this.appointmentId = appointmentId;
    }

    public String getServiceName(){
        return serviceName;
    }

    public String getDate(){
        return date;
    }

    public String getTime(){
        return time;
    }

    public String getStatus(){
        return status;
    }

    public int getAppointmentId(){
        return appointmentId;
    }



}
