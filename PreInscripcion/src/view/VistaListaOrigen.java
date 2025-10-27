/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.ListaOrigenController;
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
import javax.swing.table.JTableHeader;
import view.VistaPreliminar.CustomTableCellRenderer;

/**
 *
 * @author ignac
 */
public class VistaListaOrigen extends javax.swing.JFrame {

    /**
     * Creates new form vistaListaOrigen
     */
    public VistaListaOrigen() {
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

        tableDatos.setBackground(Color.decode("#ffd6bc"));
        JTableHeader header = tableDatos.getTableHeader();
        header.setFont(new Font("Roboto", Font.BOLD, 14));
        header.setBackground(Color.decode("#FF6600"));
        header.setForeground(Color.WHITE);

        CustomTableCellRenderer renderer = new CustomTableCellRenderer();

        for (int i = 0; i < tableDatos.getColumnCount(); i++) {
            tableDatos.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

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
                System.out.println("Fila seleccionada: " + row + ", Columna seleccionada: " + column);
                tableDatos.repaint(); // Repintar si necesitas actualizar algo
            }
        });
    }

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

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableDatos = new javax.swing.JTable();
        menubar = new javax.swing.JMenuBar();
        menuItemVolver = new javax.swing.JMenu();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Ranking por Provincia de Origen");

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Lista de Preinscriptos por Provincia de Origen:");

        tableDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Provincia", "Cantidad"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tableDatos);
        if (tableDatos.getColumnModel().getColumnCount() > 0) {
            tableDatos.getColumnModel().getColumn(1).setMinWidth(50);
            tableDatos.getColumnModel().getColumn(1).setPreferredWidth(100);
            tableDatos.getColumnModel().getColumn(1).setMaxWidth(100);
        }

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 219, Short.MAX_VALUE))
                    .addComponent(jScrollPane1))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void menuItemVolverMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_menuItemVolverMouseClicked
        ListaOrigenController.volver();
    }//GEN-LAST:event_menuItemVolverMouseClicked

    public JTable getTablaProvincias() {
        return tableDatos;
    }

    public void setTablaProvincias(JTable tablaProvincias) {
        this.tableDatos = tablaProvincias;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenu menuItemVolver;
    private javax.swing.JMenuBar menubar;
    private javax.swing.JTable tableDatos;
    // End of variables declaration//GEN-END:variables
}
