package Gui;

import javax.swing.*;
import Clases.ModeloDatos;

public class VentanaLista extends JFrame {

    private JTextArea textArea;
    private JScrollPane scrollPane;

    public VentanaLista(ModeloDatos modelo){

        setTitle("Lista de Estudiantes");
        setSize(500,400);
        setLocationRelativeTo(null);
        setLayout(null);

        scrollPane = new JScrollPane();
        scrollPane.setBounds(20,20,450,300);

        textArea = new JTextArea();
        scrollPane.setViewportView(textArea);

        add(scrollPane);

        textArea.setText(modelo.imprimirListaEstudiantes());
    }
}