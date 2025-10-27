/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.PreliminarController;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 *
 * @author ignac
 */
public class VistaPreliminar extends javax.swing.JFrame {

    /**
     * Creates new form vistaPreliminar
     */
    public VistaPreliminar() {
        initComponents();
        personalizarComponentes();
    }

    private void personalizarComponentes() {
        // Cambiar el icono del JFrame
        ImageIcon icono = new ImageIcon(getClass().getResource("/images/logoFac.png"));
        this.setIconImage(icono.getImage());

        menubar.setBackground(Color.decode("#FF6600"));
        menubar.setMargin(new Insets(0, 0, 0, 0)); // Sin márgenes en el JMenuBar
        menubar.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0)); // Sin bordes
        menuItemVolver.setMargin(new Insets(0, 0, 0, 0)); // Sin márgenes en el JMenu
        menuItemVolver.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0)); // Sin bordes
        jLabel1.setForeground(Color.decode("#FF6600"));

        menuItemVolver.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Cambiar color al pasar el mouse
                menuItemVolver.setOpaque(true);
                menuItemVolver.setBackground(Color.decode("#ffb381"));
                menuItemVolver.setForeground(Color.WHITE);
                menuItemVolver.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                //color al salir el mouse luego de pasar por encima, es como lo que dejo sin hacer click un rastro
                menuItemVolver.setOpaque(false);
                menuItemVolver.setBackground(Color.decode("#FF6600"));
                menuItemVolver.setForeground(Color.WHITE);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // Cambiar color del menú y submenús al hacer clic
                menuItemVolver.setOpaque(true);
                menuItemVolver.setBackground(Color.decode("#FF6600")); // Fondo del JMenu
                menuItemVolver.setForeground(Color.WHITE); // Texto blanco

                menubar.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // Restaurar colores al soltar el clic
                menuItemVolver.setOpaque(true);
                menuItemVolver.setBackground(Color.decode("#FF6600"));
                menuItemVolver.setForeground(Color.WHITE);
                menubar.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                // Restaurar colores al soltar el clic
                menuItemVolver.setOpaque(true);
                menuItemVolver.setBackground(Color.decode("#FF6600"));
                menuItemVolver.setForeground(Color.WHITE); // Texto negro
                menubar.repaint();
            }

        });
        
        //TABLA
        tableDatos.setBackground(Color.decode("#ffd6bc"));

        // Personalizar encabezado
        JTableHeader header = tableDatos.getTableHeader();
        header.setFont(new Font("Roboto", Font.BOLD, 14));
        header.setBackground(Color.decode("#FF6600"));
        header.setForeground(Color.WHITE);

        CustomTableCellRenderer renderer = new CustomTableCellRenderer();

        // Asignar el renderer a todas las columnas
        for (int i = 0; i < tableDatos.getColumnCount(); i++) {
            tableDatos.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        // Detectar la fila donde está el mouse
        tableDatos.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = tableDatos.rowAtPoint(e.getPoint());
                int column = tableDatos.columnAtPoint(e.getPoint());
                renderer.setHoveredRow(row, column);
                tableDatos.repaint(); // Repintar la tabla para aplicar el color
            }

            public void mouseClicked(MouseEvent e) {
                int row = tableDatos.rowAtPoint(e.getPoint());
                int column = tableDatos.columnAtPoint(e.getPoint());

                // Aquí puedes manejar la lógica para cambiar el color
                System.out.println("Fila seleccionada: " + row + ", Columna seleccionada: " + column);
                tableDatos.repaint(); // Repintar si necesitas actualizar algo
            }
        });
    }

    // Clase personalizada para el renderer
    class CustomTableCellRenderer extends DefaultTableCellRenderer {
        private int hoveredRow = -1;
        private int hoveredColumn = -1;

        public void setHoveredRow(int row, int column) {
            this.hoveredRow = row;
            this.hoveredColumn = column;
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (isSelected) {
                c.setBackground(Color.decode("#ab4500")); //Color al hacer click
                c.setForeground(Color.WHITE);
            } else if (row == hoveredRow && column == hoveredColumn) {
                c.setBackground(Color.decode("#ffa86e")); //Color al pasar el mouse
            } else {
                c.setBackground(Color.decode("#ffd6bc")); //Fondo normal
                c.setForeground(Color.BLACK);
            }
            
            return c;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableDatos = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        menubar = new javax.swing.JMenuBar();
        menuItemVolver = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("PreInscriptos");

        background.setBackground(new java.awt.Color(204, 204, 204));

        tableDatos.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        tableDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Apellido", "Documento", "Sexo", "Domicilio", "Provincia", "Colegio", "Titulo", "Año Egreso", "Carrera", "Turno", "Sede", "Fecha"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, true, true, true, true, false, true, true, true, true, true, true, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tableDatos);
        if (tableDatos.getColumnModel().getColumnCount() > 0) {
            tableDatos.getColumnModel().getColumn(0).setMinWidth(10);
            tableDatos.getColumnModel().getColumn(0).setPreferredWidth(40);
            tableDatos.getColumnModel().getColumn(0).setMaxWidth(40);
            tableDatos.getColumnModel().getColumn(1).setMinWidth(90);
            tableDatos.getColumnModel().getColumn(1).setPreferredWidth(150);
            tableDatos.getColumnModel().getColumn(1).setMaxWidth(150);
            tableDatos.getColumnModel().getColumn(2).setMinWidth(90);
            tableDatos.getColumnModel().getColumn(2).setPreferredWidth(125);
            tableDatos.getColumnModel().getColumn(2).setMaxWidth(125);
            tableDatos.getColumnModel().getColumn(3).setMinWidth(60);
            tableDatos.getColumnModel().getColumn(3).setPreferredWidth(75);
            tableDatos.getColumnModel().getColumn(3).setMaxWidth(75);
            tableDatos.getColumnModel().getColumn(4).setMinWidth(40);
            tableDatos.getColumnModel().getColumn(4).setPreferredWidth(70);
            tableDatos.getColumnModel().getColumn(4).setMaxWidth(70);
            tableDatos.getColumnModel().getColumn(6).setMinWidth(80);
            tableDatos.getColumnModel().getColumn(6).setPreferredWidth(130);
            tableDatos.getColumnModel().getColumn(6).setMaxWidth(130);
            tableDatos.getColumnModel().getColumn(7).setMinWidth(120);
            tableDatos.getColumnModel().getColumn(7).setPreferredWidth(160);
            tableDatos.getColumnModel().getColumn(7).setMaxWidth(160);
            tableDatos.getColumnModel().getColumn(8).setMinWidth(100);
            tableDatos.getColumnModel().getColumn(8).setPreferredWidth(180);
            tableDatos.getColumnModel().getColumn(8).setMaxWidth(180);
            tableDatos.getColumnModel().getColumn(9).setMinWidth(40);
            tableDatos.getColumnModel().getColumn(9).setPreferredWidth(75);
            tableDatos.getColumnModel().getColumn(9).setMaxWidth(75);
            tableDatos.getColumnModel().getColumn(10).setMinWidth(160);
            tableDatos.getColumnModel().getColumn(10).setPreferredWidth(230);
            tableDatos.getColumnModel().getColumn(10).setMaxWidth(230);
            tableDatos.getColumnModel().getColumn(11).setMinWidth(25);
            tableDatos.getColumnModel().getColumn(11).setPreferredWidth(60);
            tableDatos.getColumnModel().getColumn(11).setMaxWidth(60);
            tableDatos.getColumnModel().getColumn(12).setMinWidth(90);
            tableDatos.getColumnModel().getColumn(12).setPreferredWidth(110);
            tableDatos.getColumnModel().getColumn(12).setMaxWidth(110);
            tableDatos.getColumnModel().getColumn(13).setMinWidth(50);
            tableDatos.getColumnModel().getColumn(13).setPreferredWidth(75);
            tableDatos.getColumnModel().getColumn(13).setMaxWidth(75);
        }

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Lista de todos los Preinscriptos:");

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 1475, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1734, Short.MAX_VALUE))
                .addContainerGap())
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backgroundLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        menubar.setBackground(new java.awt.Color(27, 63, 86));

        menuItemVolver.setForeground(new java.awt.Color(255, 255, 255));
        menuItemVolver.setText("Volver");
        menuItemVolver.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                menuItemVolverMouseClicked(evt);
            }
        });
        menubar.add(menuItemVolver);

        setJMenuBar(menubar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void menuItemVolverMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_menuItemVolverMouseClicked
        PreliminarController.volver();
    }//GEN-LAST:event_menuItemVolverMouseClicked

    public JTable getTableDatos() {
        return tableDatos;
    }

    public void setTableDatos(JTable tableDatos) {
        this.tableDatos = tableDatos;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenu menuItemVolver;
    private javax.swing.JMenuBar menubar;
    private javax.swing.JTable tableDatos;
    // End of variables declaration//GEN-END:variables
}
