package model.entity;

public class User {
    private String login;
    private String pwd;
    private boolean isConnected;

    public User() {
        this.login = null;
        this.pwd = null;
        this.isConnected = false;
    }

    public User(String login, String pwd) {
        this.login = login;
        this.pwd = pwd;
        this.isConnected = true;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPwd() {
        return pwd;
    }

    public void setMdp(String pwd) {
        this.pwd = pwd;
    }

    public boolean getIsConnected() {
        return isConnected;
    }

    public void setIsConnected(boolean isConnected) {
        this.isConnected = isConnected;
    }

    public String toString() {
        return "User(login=" + login + ",pwd=" + pwd + ")";
    }
}