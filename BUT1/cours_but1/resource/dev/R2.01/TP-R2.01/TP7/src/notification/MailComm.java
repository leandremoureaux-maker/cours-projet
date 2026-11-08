package notification;

final class MailComm implements ICommStrategy {
    
    private static MailComm instance = new MailComm();

    private MailComm(){

    }

    public void envoyer(String ClientName, String adresse, String message){
        System.out.println("[MAIL ("+adresse+") ->"+ ClientName + "] "+message);
    }

    public final static  MailComm  getInstance(){
        return instance;
    }
}
