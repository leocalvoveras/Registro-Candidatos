package candidatos;

/**
 * Candidato de administración: además de los datos comunes tiene
 * el nivel de hoja de cálculo, tratamiento de texto e internet.
 *
 * @author leo-calvo
 */
public class CandidatoAdministracion extends Candidato {

    private String hojaCalculo;
    private String tratamientoTexto;
    private String internet;

    public CandidatoAdministracion(String nombre, String apellidos, String dni, String direccion, String cp, String localidad, String telefono, double salario, String hojaCalculo, String tratamientoTexto, String internet) {
        super(nombre, apellidos, dni, direccion, cp, localidad, telefono, salario);
        this.hojaCalculo = hojaCalculo;
        this.tratamientoTexto = tratamientoTexto;
        this.internet = internet;
    }

    public String getHojaCalculo() {
        return hojaCalculo;
    }

    public void setHojaCalculo(String hojaCalculo) {
        this.hojaCalculo = hojaCalculo;
    }

    public String getTratamientoTexto() {
        return tratamientoTexto;
    }

    public void setTratamientoTexto(String tratamientoTexto) {
        this.tratamientoTexto = tratamientoTexto;
    }

    public String getInternet() {
        return internet;
    }

    public void setInternet(String internet) {
        this.internet = internet;
    }

    @Override
    public String toString() {
        return "\n--------ADMINISTRACION--------"
                + super.toString()
                + "\nHoja de calculo: " + hojaCalculo
                + "\nTratamiento de texto: " + tratamientoTexto
                + "\nInternet: " + internet
                + "\n------------------------------\n";
    }
}
