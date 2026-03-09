package modelo;

public class Usuario {

    private String user;
    private String pin;
    private double saldo;

    public Usuario(String user, String pin, double saldo) {
        this.user = user;
        this.pin = pin;
        this.saldo = saldo;
    }

    public String getUser() {
        return user;
    }

    public String getPin() {
        return pin;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}