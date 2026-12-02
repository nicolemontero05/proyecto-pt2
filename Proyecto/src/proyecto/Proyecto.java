package proyecto;

import javax.swing.JOptionPane;

public class Proyecto {

    public static void main(String[] args) {
        Parqueo parqueo = new Parqueo();
        PanelParqueo panelParqueo = new PanelParqueo(parqueo);
        Auditorio auditorio = new Auditorio();
        PanelAuditorio panelAuditorio = new PanelAuditorio(auditorio);

        int opcion = -1;
        while (opcion != 0) {
            String lectura = JOptionPane.showInputDialog(
                    "MENÚ DE PRUEBA -> 1. Parqueo | 2. Auditorio | 0. Salir  -  Digite una opción:");
            if (lectura == null) {
                opcion = 0;
            } else if (lectura.trim().equals("1")) {
                panelParqueo.mostrar();
            } else if (lectura.trim().equals("2")) {
                panelAuditorio.mostrar();
            } else if (lectura.trim().equals("0")) {
                opcion = 0;
            } else {
                JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }
    }
}