import java.util.Objects;

public class PabellonCirugia {
    private int numero;
    private String especialidad;
    private Estado estado;

    public PabellonCirugia(int numero, String especialidad) {
        this.numero = numero;
        this.especialidad = especialidad;
        estado = Estado.DISPONIBLE;
    }

    public int getNumero() {
        return numero;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return this.numero + ", " + this.especialidad + ", " + this.estado;
    }
    public boolean equals(Object otro) {
        if (this == otro){
            return true;
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        PabellonCirugia pabellon = (PabellonCirugia) otro;
        return Objects.equals(numero, pabellon.numero);
    }

}
