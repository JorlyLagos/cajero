package bean;

import modelo.Usuario;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.*;
import java.io.Serializable;
import java.util.*;

@Named("loginBean")
@SessionScoped
public class LoginBean implements Serializable {

    private String user;
    private String pin;
    private String mensaje;

    private Usuario usuarioActual;

    private double monto;
    private String mensajeOperacion;

    // ================= LOGIN =================

    public String validar() {

        List<Usuario> usuarios = cargarUsuarios();

        for (Usuario u : usuarios) {
            if (u.getUser().equals(user) && u.getPin().equals(pin)) {
                usuarioActual = u;
                mensaje = "";
                return "menu.xhtml?faces-redirect=true";
            }
        }

        mensaje = "Usuario o PIN incorrectos";
        return null;
    }

    private List<Usuario> cargarUsuarios() {
        List<Usuario> lista = new ArrayList<>();

        try {
            InputStream is = getClass()
                    .getClassLoader()
                    .getResourceAsStream("usuarios.txt");

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                lista.add(new Usuario(
                        datos[0],
                        datos[1],
                        Double.parseDouble(datos[2])
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ================= RETIRO =================

    public void retirar() {

        if (monto <= 0) {
            mensajeOperacion = "Monto invalido";
            return;
        }

        if (usuarioActual.getSaldo() < monto) {
            mensajeOperacion = "Saldo insuficiente";
            return;
        }

        usuarioActual.setSaldo(usuarioActual.getSaldo() - monto);
        mensajeOperacion = "Retiro exitoso. Nuevo saldo: L. " + usuarioActual.getSaldo();
        monto = 0;
    }

    // ================= DEPÓSITO =================

    public void depositar() {

        if (monto <= 0) {
            mensajeOperacion = "Monto invalido";
            return;
        }

        usuarioActual.setSaldo(usuarioActual.getSaldo() + monto);
        mensajeOperacion = "Deposito exitoso. Nuevo saldo: L. " + usuarioActual.getSaldo();
        monto = 0;
    }

    // ================= GETTERS Y SETTERS =================

    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }

    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    public String getMensaje() { return mensaje; }

    public Usuario getUsuarioActual() { return usuarioActual; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public String getMensajeOperacion() { return mensajeOperacion; }
}