package notification;

class CommFactory{
    
    private CommFactory(){

    }

    public static ICommStrategy createComm(String mode){
        ICommStrategy strat = null;
        if (mode.equals("MAIL")){
            strat = MailComm.getInstance();
        }else if (mode.equals("SMS")){
            strat = SmsComm.getInstance();
        }
        return strat;
    }
}
