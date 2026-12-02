package proyecto;

import javax.swing.JOptionPane;

public class PanelAuditorio {

    private Auditorio auditorio;

    public PanelAuditorio(Auditorio auditorio) {
        this.auditorio = auditorio;
    }

    public void mostrar() {
        int opcion = -1;

        while (opcion != 0) {
            String lectura = JOptionPane.showInputDialog(
                    "AUDITORIO -> 1. Ver sesiones | 2. Reservar cupo | 3. Liberar cupo | "
                    + "0. Volver  -  Digite una opción:");

            if (lectura == null) {
                opcion = 0;
            } else {
                lectura = lectura.trim();
                if (!auditorio.esNumero(lectura)) {
                    JOptionPane.showMessageDialog(null, "Digite un número válido.");
                } else {
                    opcion = Integer.parseInt(lectura);
                    switch (opcion) {
                        case 1:
                            JOptionPane.showMessageDialog(null, auditorio.mostrarSesiones());
                            break;
                        case 2:
                            reservarCupo();
                            break;
                        case 3:
                            liberarCupo();
                            break;
                        case 0:
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Opción no válida.");
                    }
                }
            }
        }
    }

    private void reservarCupo() {
        int sesion = pedirSesion("Digite la sesión (1. Tarde | 2. Noche):");
        if (sesion == -1) {
            return;
        }
        String nombre = pedirNombre();
        if (nombre == null) {
            return;
        }
        JOptionPane.showMessageDialog(null, auditorio.reservarCupo(sesion, nombre));
    }

    private void liberarCupo() {
        int sesion = pedirSesion("Digite la sesión (1. Tarde | 2. Noche):");
        if (sesion == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, auditorio.liberarCupo(sesion));
    }

    // devuelve -1 si cancelan, 0 si lo que digitaron no es un número
    private int pedirSesion(String mensaje) {
        String lectura = JOptionPane.showInputDialog(mensaje);
        if (lectura == null) {
            return -1;
        }
        lectura = lectura.trim();
        if (!auditorio.esNumero(lectura)) {
            return 0;
        }
        return Integer.parseInt(lectura);
    }

    private String pedirNombre() {
        String nombre = JOptionPane.showInputDialog("Digite el nombre del empleado:");
        if (nombre == null) {
            return null;
        }
        nombre = nombre.trim();
        if (nombre.equals("")) {
            JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío.");
            return null;
        }
        return nombre;
    }
}