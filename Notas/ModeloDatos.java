import java.util.HashMap;

class ModeloDatos {

    private HashMap<String, Estudiante> mapa;

    public ModeloDatos() {
        mapa = new HashMap<String, Estudiante>();
    }

    public void registrar(Estudiante est) {
        mapa.put(est.getDocumento(), est);
    }

    public Estudiante consultar(String documento) {
        return mapa.get(documento);
    }

    public String eliminar(String documento) {

        if (mapa.containsKey(documento)) {
            mapa.remove(documento);
            return "Eliminado correctamente";
        }

        return "No existe";
    }

    public String imprimirLista() {

        String lista = "LISTA ESTUDIANTES\n\n";

        for (Estudiante e : mapa.values()) {

            lista += "Documento: " + e.getDocumento() + "\n";
            lista += "Nombre: " + e.getNombre() + "\n";
            lista += "Materia: " + e.getMateria() + "\n";
            lista += "Promedio: " + e.getPromedio() + "\n\n";
        }

        return lista;
    }
}
