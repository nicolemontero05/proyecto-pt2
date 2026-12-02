package proyecto;

public class Parqueo {

    private String[] ocupantes;           // null = espacio libre, si no, guarda el nombre del ocupante

    public Parqueo() {
        this.ocupantes = new String[100];  // 100 espacios, se puede cambiar este número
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

    private boolean espacioValido(int espacio) {
        return espacio >= 1 && espacio <= ocupantes.length;
    }

    public String ocuparEspacio(int espacio, String nombre) {
        if (!espacioValido(espacio)) {
            return "El espacio " + espacio + " no existe. Hay espacios del 1 al " + ocupantes.length + ".";
        }
        if (ocupantes[espacio - 1] != null) {
            return "El espacio " + espacio + " ya está ocupado por " + ocupantes[espacio - 1] + ".";
        }
        ocupantes[espacio - 1] = nombre;
        return "Espacio " + espacio + " ocupado por " + nombre + ".";
    }

    public String liberarEspacio(int espacio) {
        if (!espacioValido(espacio)) {
            return "El espacio " + espacio + " no existe. Hay espacios del 1 al " + ocupantes.length + ".";
        }
        if (ocupantes[espacio - 1] == null) {
            return "El espacio " + espacio + " ya estaba libre.";
        }
        String nombre = ocupantes[espacio - 1];
        ocupantes[espacio - 1] = null;
        return "Espacio " + espacio + " liberado (lo ocupaba " + nombre + ").";
    }

    public String getLeyenda() {
        return "LEYENDA:  [L] = Libre   [O] = Ocupado (se muestra el nombre del ocupante)";
    }

    public String mostrarParqueo() {
        String texto = "PARQUEO\n";
        for (int i = 0; i < ocupantes.length; i++) {
            texto += "Espacio " + (i + 1) + ": ";
            if (ocupantes[i] == null) {
                texto += "[L] Libre";
            } else {
                texto += "[O] " + ocupantes[i];
            }
            texto += "\n";
        }
        texto += "\n" + getLeyenda();
        texto += "\nEspacios libres: " + getLibres() + " de " + ocupantes.length;
        return texto;
    }

    public int getTotal() {
        return ocupantes.length;
    }

    public int getLibres() {
        int libres = 0;
        for (int i = 0; i < ocupantes.length; i++) {
            if (ocupantes[i] == null) {
                libres++;
            }
        }
        return libres;
    }
}