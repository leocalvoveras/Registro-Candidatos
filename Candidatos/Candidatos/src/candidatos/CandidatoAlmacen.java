package candidatos;

/**
 * Candidato de almacén: además de los datos comunes tiene
 * si tiene carnet de conducir y carnet de carretilla.
 *
 * @author leo-calvo
 */
public class CandidatoAlmacen extends Candidato {

    private String carnetConducir;
    private String carnetCarretilla;

    public CandidatoAlmacen(String nombre, String apellidos, String dni, String direccion, String cp, String localidad, String telefono, double salario, String carnetConducir, String carnetCarretilla) {
        super(nombre, apellidos, dni, direccion, cp, localidad, telefono, salario);
        this.carnetConducir = carnetConducir;
        this.carnetCarretilla = carnetCarretilla;
    }

    public String getCarnetConducir() {
        return carnetConducir;
    }

    public void setCarnetConducir(String carnetConducir) {
        this.carnetConducir = carnetConducir;
    }

    public String getCarnetCarretilla() {
        return carnetCarretilla;
    }

    public void setCarnetCarretilla(String carnetCarretilla) {
        this.carnetCarretilla = carnetCarretilla;
    }

    @Override
    public String toString() {
        return "\n--------ALMACEN--------"
                + super.toString()
                + "\nCarnet de conducir: " + carnetConducir
                + "\nCarnet de carretilla: " + carnetCarretilla
                + "\n-----------------------\n";
    }
}
