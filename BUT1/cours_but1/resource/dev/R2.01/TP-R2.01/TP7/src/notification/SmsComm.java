package notification;

final class SmsComm implements ICommStrategy {

    private static SmsComm instance = new SmsComm();

    private SmsComm(){

    }

    public void envoyer(String ClientName, String adresse, String message){
        System.out.println("[SMS ("+adresse+") ->"+ ClientName + "] "+message);
    }

    public final static  SmsComm  getInstance(){
        return instance;
    }
}
