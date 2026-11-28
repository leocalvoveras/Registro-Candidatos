package candidatos;

/**
 * Datos que tienen todos los candidatos (administración y almacén).
 *
 * @author leo-calvo
 */
public class Candidato {

    private String nombre;
    private String apellidos;
    private String dni;
    private String direccion;
    private String cp;
    private String localidad;
    private String telefono;
    private double salario;

    public Candidato(String nombre, String apellidos, String dni, String direccion, String cp, String localidad, String telefono, double salario) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.direccion = direccion;
        this.cp = cp;
        this.localidad = localidad;
        this.telefono = telefono;
        this.salario = salario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCp() {
        return cp;
    }

    public void setCp(String cp) {
        this.cp = cp;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    // Las clases hijas usan este texto y le añaden sus propios datos
    @Override
    public String toString() {
        return "\nApellidos y Nombre: " + apellidos + ", " + nombre
                + "\nDNI: " + dni
                + "\nDireccion: " + direccion
                + "\nCP: " + cp
                + "\nLocalidad: " + localidad
                + "\nTelefono: " + telefono
                + "\nSalario: " + salario + " €";
    }
}
