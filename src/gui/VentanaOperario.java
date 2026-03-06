package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import entidades.Operario;
import clases.*;

public class VentanaOperario extends JFrame implements ActionListener {
    private JTextField txtDoc, txtNom, txtSueldo, txtAnios;
    private JButton btnProcesar, btnLimpiar;
    private JLabel lblRes;
    private ModeloDatos miModelo;
    private LogicaSalarial miLogica = new LogicaSalarial();

    public VentanaOperario(ModeloDatos modelo) {
        this.miModelo = modelo;
        setTitle("Cálculo de Aumento");
        setSize(450, 350);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Documento:"); l1.setBounds(30, 30, 100, 25); add(l1);
        txtDoc = new JTextField(); txtDoc.setBounds(140, 30, 200, 25); add(txtDoc);

        JLabel l2 = new JLabel("Nombre:"); l2.setBounds(30, 70, 100, 25); add(l2);
        txtNom = new JTextField(); txtNom.setBounds(140, 70, 200, 25); add(txtNom);

        JLabel l3 = new JLabel("Sueldo Base:"); l3.setBounds(30, 110, 100, 25); add(l3);
        txtSueldo = new JTextField(); txtSueldo.setBounds(140, 110, 200, 25); add(txtSueldo);

        JLabel l4 = new JLabel("Antigüedad:"); l4.setBounds(30, 150, 100, 25); add(l4);
        txtAnios = new JTextField(); txtAnios.setBounds(140, 150, 200, 25); add(txtAnios);

        lblRes = new JLabel("Sueldo a pagar: $0.0");
        lblRes.setBounds(30, 190, 350, 25);
        lblRes.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblRes);

        btnProcesar = new JButton("Procesar"); btnProcesar.setBounds(50, 240, 120, 30);
        btnLimpiar = new JButton("Limpiar"); btnLimpiar.setBounds(200, 240, 120, 30);
        
        btnProcesar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        add(btnProcesar); add(btnLimpiar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnProcesar) {
            try {
                Operario op = new Operario();
                op.setDocumento(txtDoc.getText());
                op.setNombre(txtNom.getText());
                op.setSueldoBase(Double.parseDouble(txtSueldo.getText()));
                op.setAntiguedad(Integer.parseInt(txtAnios.getText()));

                double sFinal = miLogica.calcularAumento(op);
                op.setSueldoFinal(sFinal);

                String estado = miModelo.registrarOperario(op);
                lblRes.setText("Sueldo a pagar: $" + sFinal);
                
                if(sFinal > op.getSueldoBase()) lblRes.setForeground(new Color(0, 150, 0));
                else lblRes.setForeground(Color.BLUE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: Sueldo y años deben ser números.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
        if (e.getSource() == btnLimpiar) {
            txtDoc.setText(""); txtNom.setText(""); txtSueldo.setText(""); txtAnios.setText("");
            lblRes.setText("Sueldo a pagar: $0.0");
        }
    }
}