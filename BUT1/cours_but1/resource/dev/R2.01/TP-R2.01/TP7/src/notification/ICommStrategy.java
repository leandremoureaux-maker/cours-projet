package notification;

interface ICommStrategy {
    public void envoyer(String clientName, String adresse, String message);
}