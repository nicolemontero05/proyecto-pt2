package proyecto;

public class Auditorio {

    private int capacidad = 100;                          // máximo de personas por sesión
    private int[] asistentes = new int[2];               // asistentes de la sesión 1 y de la sesión 2
    private String[] sesiones = {"Sesión 1 (tarde)", "Sesión 2 (noche)"};

    public Auditorio() {
    }

    public boolean esNumero(String texto) {
        if (texto == null || texto.length() == 0 || texto.length() > 3) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    private boolean sesionValida(int sesion) {
        return sesion >= 1 && sesion <= sesiones.length;
    }

    public String reservarCupo(int sesion, String nombre) {
        if (!sesionValida(sesion)) {
            return "La sesión " + sesion + " no existe. Hay sesiones de la 1 a la " + sesiones.length + ".";
        }
        if (asistentes[sesion - 1] >= capacidad) {
            return sesiones[sesion - 1] + " está llena (máximo " + capacidad + " personas).";
        }
        asistentes[sesion - 1]++;
        return "Cupo reservado para " + nombre + " en la " + sesiones[sesion - 1] + ".";
    }

    public String liberarCupo(int sesion) {
        if (!sesionValida(sesion)) {
            return "La sesión " + sesion + " no existe. Hay sesiones de la 1 a la " + sesiones.length + ".";
        }
        if (asistentes[sesion - 1] == 0) {
            return sesiones[sesion - 1] + " no tiene cupos reservados.";
        }
        asistentes[sesion - 1]--;
        return "Cupo liberado en la " + sesiones[sesion - 1] + ".";
    }

    public String mostrarSesiones() {
        String texto = "AUDITORIO (máximo " + capacidad + " personas por sesión)\n";
        for (int i = 0; i < sesiones.length; i++) {
            texto += (i + 1) + ". " + sesiones[i] + ": " + asistentes[i] + " ocupados, "
                    + (capacidad - asistentes[i]) + " disponibles\n";
        }
        return texto;
    }

    public int getCapacidad() {
        return capacidad;
    }
}