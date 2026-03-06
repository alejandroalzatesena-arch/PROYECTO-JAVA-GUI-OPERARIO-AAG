package gui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import entidades.Operario;
import java.util.ArrayList;

public class VentanaNomina extends JFrame {
    public VentanaNomina(ArrayList<Operario> lista) {
        setTitle("Reporte de Nómina - Aumentos");
        setSize(700, 350);
        setLocationRelativeTo(null);

        String[] col = {"Documento", "Nombre", "Sueldo Base", "Años", "Sueldo Final"};
        DefaultTableModel mod = new DefaultTableModel(col, 0);
        JTable tab = new JTable(mod);

        for (Operario o : lista) {
            Object[] f = {o.getDocumento(), o.getNombre(), o.getSueldoBase(), o.getAntiguedad(), o.getSueldoFinal()};
            mod.addRow(f);
        }
        add(new JScrollPane(tab));
    }
}
