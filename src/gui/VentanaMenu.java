package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import clases.ModeloDatos;

public class VentanaMenu extends JFrame implements ActionListener {
    private JMenuBar menuBar;
    private JMenu menuOperarios, menuAyuda;
    private JMenuItem itemGestion, itemNomina, itemAcerca;
    private ModeloDatos miModelo;

    public VentanaMenu() {
        miModelo = new ModeloDatos();
        setTitle("Talento Humano - Sistema Salarial");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        menuBar = new JMenuBar();
        menuOperarios = new JMenu("Gestión");
        menuAyuda = new JMenu("Información");

        itemGestion = new JMenuItem("Calcular Aumentos");
        itemNomina = new JMenuItem("Ver Nómina Completa");
        itemAcerca = new JMenuItem("Acerca de");

        itemGestion.addActionListener(this);
        itemNomina.addActionListener(this);
        itemAcerca.addActionListener(this);

        menuOperarios.add(itemGestion);
        menuOperarios.add(itemNomina);
        menuAyuda.add(itemAcerca);
        menuBar.add(menuOperarios);
        menuBar.add(menuAyuda);
        setJMenuBar(menuBar);

        JLabel lbl = new JLabel("<html><center><h1>Software Talento Humano</h1><p>Módulo de Ajuste Salarial Anual</p></center></html>", SwingConstants.CENTER);
        add(lbl);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == itemGestion) {
            new VentanaOperario(miModelo).setVisible(true);
        } else if (e.getSource() == itemNomina) {
            new VentanaNomina(miModelo.getListaOperarios()).setVisible(true);
        } else if (e.getSource() == itemAcerca) {
            JOptionPane.showMessageDialog(this, "Desarrollado para el Dpto de Talento Humano\nVersión 1.0 POO");
        }
    }
}