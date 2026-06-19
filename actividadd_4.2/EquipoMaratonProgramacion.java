public class EquipoMaratonProgramacion {

    private String nombreEquipo;
    private String universidad;
    private String lenguajeProgramacion;
    private int tamanioEquipo;
    private Programador[] programadores;

    public EquipoMaratonProgramacion(String nombreEquipo, String universidad,
            String lenguajeProgramacion) {
        this.nombreEquipo = nombreEquipo;
        this.universidad = universidad;
        this.lenguajeProgramacion = lenguajeProgramacion;
        tamanioEquipo = 0;
        programadores = new Programador[3];
    }

    public boolean estaLleno() {
        return tamanioEquipo == programadores.length;
    }

    public void aniadir(Programador programador) throws Exception {
        if (estaLleno()) {
            throw new Exception("El equipo esta completo. No se pudo agregar otro programador.");
        }

        programadores[tamanioEquipo] = programador;
        tamanioEquipo++;
    }

    public static void validarCampo(String campo) throws Exception {
        if (campo == null || campo.trim().isEmpty()) {
            throw new Exception("El nombre y los apellidos no pueden quedar vacios.");
        }

        for (int i = 0; i < campo.length(); i++) {
            char caracter = campo.charAt(i);

            if (Character.isDigit(caracter)) {
                throw new Exception("El nombre y los apellidos no pueden tener numeros.");
            }
        }

        if (campo.length() > 20) {
            throw new Exception("La longitud no debe ser superior a 20 caracteres.");
        }
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public String getUniversidad() {
        return universidad;
    }

    public String getLenguajeProgramacion() {
        return lenguajeProgramacion;
    }

    public int getTamanioEquipo() {
        return tamanioEquipo;
    }

    public Programador getProgramador(int posicion) {
        return programadores[posicion];
    }
}
