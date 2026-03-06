package clases;
import entidades.Operario;

public class LogicaSalarial {
    public double calcularAumento(Operario op) {
        double sueldo = op.getSueldoBase();
        int años = op.getAntiguedad();
        
        if (sueldo < 500 && años >= 10) {
            return sueldo * 1.20;
        } else if (sueldo < 500 && años < 10) {
            return sueldo * 1.05;
        } else {
            return sueldo;
        }
    }
}