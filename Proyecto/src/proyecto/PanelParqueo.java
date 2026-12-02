package proyecto;

import javax.swing.JOptionPane;

public class PanelParqueo {

    private Parqueo parqueo;

    public PanelParqueo(Parqueo parqueo) {
        this.parqueo = parqueo;
    }

    public void mostrar() {
        int opcion = -1;

        while (opcion != 0) {
            String lectura = JOptionPane.showInputDialog(
                    "PARQUEO -> 1. Ver parqueo | 2. Ocupar espacio | 3. Liberar espacio | "
                    + "0. Volver  -  Digite una opción:");

            if (lectura == null) {
                opcion = 0;
            } else {
                lectura = lectura.trim();
                if (!parqueo.esNumero(lectura)) {
                    JOptionPane.showMessageDialog(null, "Digite un número válido.");
                } else {
                    opcion = Integer.parseInt(lectura);
                    switch (opcion) {
                        case 1:
                            JOptionPane.showMessageDialog(null, parqueo.mostrarParqueo());
                            break;
                        case 2:
                            ocuparEspacio();
                            break;
                        case 3:
                            liberarEspacio();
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

    private void ocuparEspacio() {
        int espacio = pedirNumero("Digite el número de espacio a ocupar:");
        if (espacio == -1) {
            return;
        }
        String nombre = pedirNombre();
        if (nombre == null) {
            return;
        }
        JOptionPane.showMessageDialog(null, parqueo.ocuparEspacio(espacio, nombre));
    }

    private void liberarEspacio() {
        int espacio = pedirNumero("Digite el número de espacio a liberar:");
        if (espacio == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, parqueo.liberarEspacio(espacio));
    }

    // devuelve -1 si cancelan, 0 si lo que digitaron no es un número
    private int pedirNumero(String mensaje) {
        String lectura = JOptionPane.showInputDialog(mensaje);
        if (lectura == null) {
            return -1;
        }
        lectura = lectura.trim();
        if (!parqueo.esNumero(lectura)) {
            return 0;
        }
        return Integer.parseInt(lectura);
    }

    private String pedirNombre() {
        String nombre = JOptionPane.showInputDialog("Digite el nombre del ocupante:");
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