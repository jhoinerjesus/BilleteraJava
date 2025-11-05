package model;

public class Usuario{
    //atributos
    private String nombre;
    private String numeroTelefono;
    private String apellidos;
    private String contrasena;
    private double saldo;

    //constructor para inicializar los atributos
    public Usuario(String numeroTelefono, String nombre, String apellidos, String contrasena){
        this.numeroTelefono = numeroTelefono;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.contrasena = contrasena;
        this.saldo = 0.0;//inicializamos el saldo en 0
    }

    public String getNumeroCelular() {
        return numeroTelefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getContrasena() {
        return contrasena;
    }

    public double getSaldo() {
        return saldo;
    }

    //metodo para modificar el saldo
    public void depositar(double cantidad) {
        saldo += cantidad;
    }

    public boolean retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            return true;
        }
        return false;
    }
}
