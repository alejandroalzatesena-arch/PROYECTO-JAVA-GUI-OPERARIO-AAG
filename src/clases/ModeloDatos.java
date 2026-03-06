package clases;
import java.util.HashMap;
import java.util.ArrayList;
import entidades.Operario;

public class ModeloDatos {
    private HashMap<String, Operario> mapaOperarios;

    public ModeloDatos() {
        mapaOperarios = new HashMap<>();
    }

    public String registrarOperario(Operario op) {
        if (mapaOperarios.containsKey(op.getDocumento())) {
            return "Existe";
        }
        mapaOperarios.put(op.getDocumento(), op);
        return "ok";
    }

    public Operario consultarOperario(String doc) {
        return mapaOperarios.get(doc);
    }

    public ArrayList<Operario> getListaOperarios() {
        return new ArrayList<>(mapaOperarios.values());
    }
}