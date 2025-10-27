/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.PrincipalController;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

/**
 *
 * @author ignac
 */
public class VistaPrincipal extends javax.swing.JFrame {

    /**
     * Creates new form vistaMain
     */
    public VistaPrincipal() {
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
        jMenu1.setMargin(new Insets(0, 0, 0, 0)); // Sin márgenes en el JMenu
        jMenu1.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0)); // Sin bordes
        menuItemSalir.setMargin(new Insets(0, 0, 0, 0)); // Sin márgenes en el JMenu
        menuItemSalir.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0)); // Sin bordes

        jMenu1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Cambiar color al pasar el mouse
                jMenu1.setOpaque(true);
                jMenu1.setBackground(Color.decode("#ffb381"));
                jMenu1.setForeground(Color.WHITE);
                jMenu1.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                //color al salir el mouse luego de pasar por encima, es como lo que dejo sin hacer click un rastro
                if (!jMenu1.isSelected()) { // Si el menú no está desplegado, restaurar el color
                    jMenu1.setOpaque(false);
                    jMenu1.setBackground(Color.decode("#FF6600"));
                    jMenu1.setForeground(Color.WHITE);
                } else {
                    jMenu1.setBackground(Color.decode("#FF6600"));
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // Cambiar color del menú y submenús al hacer clic
                jMenu1.setOpaque(true);
                jMenu1.setBackground(Color.decode("#FF6600")); // Fondo del JMenu
                jMenu1.setForeground(Color.WHITE); // Texto blanco

                for (int i = 0; i < jMenu1.getItemCount(); i++) {
                    JMenuItem item = jMenu1.getItem(i);
                    if (item != null) {
                        item.setOpaque(true);
                        item.setBackground(Color.decode("#c05006")); // Fondo del submenú al abrirse
                        item.setForeground(Color.WHITE); // Texto blanco
                    }
                }
                menubar.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // Restaurar colores al soltar el clic
                jMenu1.setOpaque(true);
                jMenu1.setBackground(Color.decode("#FF6600"));
                jMenu1.setForeground(Color.WHITE); // Texto negro

                for (int i = 0; i < jMenu1.getItemCount(); i++) {
                    JMenuItem item = jMenu1.getItem(i);
                    if (item != null) {
                        item.setOpaque(false);
                        item.setBackground(Color.decode("#FF6600"));
                        item.setForeground(Color.BLACK); // Texto negro
                    }
                }
                menubar.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                // Restaurar colores al soltar el clic
                jMenu1.setOpaque(true);
                jMenu1.setBackground(Color.decode("#FF6600"));
                jMenu1.setForeground(Color.WHITE); // Texto negro
                menubar.repaint();
            }

        });

        menuItemSalir.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Cambiar color al pasar el mouse
                menuItemSalir.setOpaque(true);
                menuItemSalir.setBackground(Color.decode("#ffb381"));
                menuItemSalir.setForeground(Color.WHITE);
                menuItemSalir.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                //color al salir el mouse luego de pasar por encima, es como lo que dejo sin hacer click un rastro
                menuItemSalir.setOpaque(false);
                menuItemSalir.setBackground(Color.decode("#FF6600"));
                menuItemSalir.setForeground(Color.WHITE);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // Cambiar color del menú y submenús al hacer clic
                menuItemSalir.setOpaque(true);
                menuItemSalir.setBackground(Color.decode("#FF6600")); // Fondo del JMenu
                menuItemSalir.setForeground(Color.WHITE); // Texto blanco

                menubar.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // Restaurar colores al soltar el clic
                menuItemSalir.setOpaque(true);
                menuItemSalir.setBackground(Color.decode("#FF6600"));
                menuItemSalir.setForeground(Color.WHITE);
                menubar.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                // Restaurar colores al soltar el clic
                menuItemSalir.setOpaque(true);
                menuItemSalir.setBackground(Color.decode("#FF6600"));
                menuItemSalir.setForeground(Color.WHITE); // Texto negro
                menubar.repaint();
            }

        });

        menuItemCargaDeDatos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                menuItemCargaDeDatos.setOpaque(true);
                menuItemCargaDeDatos.setBackground(Color.decode("#FF6600"));
                menuItemCargaDeDatos.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                menuItemCargaDeDatos.setOpaque(true);
                menuItemCargaDeDatos.setBackground(Color.decode("#c05006"));
                menuItemCargaDeDatos.setForeground(Color.WHITE);
            }
        });

        menuItemRankingCarrera.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                menuItemRankingCarrera.setOpaque(true);
                menuItemRankingCarrera.setBackground(Color.decode("#FF6600"));
                menuItemRankingCarrera.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                menuItemRankingCarrera.setOpaque(true);
                menuItemRankingCarrera.setBackground(Color.decode("#c05006"));
                menuItemRankingCarrera.setForeground(Color.WHITE);
            }
        });

        menuItemRankingProv.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                menuItemRankingProv.setOpaque(true);
                menuItemRankingProv.setBackground(Color.decode("#FF6600"));
                menuItemRankingProv.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                menuItemRankingProv.setOpaque(true);
                menuItemRankingProv.setBackground(Color.decode("#c05006"));
                menuItemRankingProv.setForeground(Color.WHITE);
            }
        });

        menuItemTablaPreinscriptos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                menuItemTablaPreinscriptos.setOpaque(true);
                menuItemTablaPreinscriptos.setBackground(Color.decode("#FF6600"));
                menuItemTablaPreinscriptos.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                menuItemTablaPreinscriptos.setOpaque(true);
                menuItemTablaPreinscriptos.setBackground(Color.decode("#c05006"));
                menuItemTablaPreinscriptos.setForeground(Color.WHITE);
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        menubar = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        menuItemCargaDeDatos = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        menuItemTablaPreinscriptos = new javax.swing.JMenuItem();
        menuItemRankingCarrera = new javax.swing.JMenuItem();
        menuItemRankingProv = new javax.swing.JMenuItem();
        menuItemSalir = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("UTN Facultad Regional Tucuman");

        background.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setBackground(new java.awt.Color(255, 102, 0));
        jLabel1.setFont(new java.awt.Font("Leelawadee UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 102, 0));
        jLabel1.setText("de Alumnos para la UTN FRT");

        jLabel2.setBackground(new java.awt.Color(255, 102, 0));
        jLabel2.setFont(new java.awt.Font("Leelawadee UI", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 102, 0));
        jLabel2.setText("Registro de Preinscripciones ");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logoFacNew2.png"))); // NOI18N

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)))
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jLabel4)))
                .addContainerGap(45, Short.MAX_VALUE))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        menubar.setBackground(new java.awt.Color(255, 102, 0));
        menubar.setBorder(null);
        menubar.setBorderPainted(false);

        jMenu1.setForeground(new java.awt.Color(255, 255, 255));
        jMenu1.setText("Operaciones");
        jMenu1.setBorderPainted(false);

        menuItemCargaDeDatos.setText("Carga de Datos");
        menuItemCargaDeDatos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuItemCargaDeDatosActionPerformed(evt);
            }
        });
        jMenu1.add(menuItemCargaDeDatos);
        jMenu1.add(jSeparator1);

        menuItemTablaPreinscriptos.setText("Tabla de Preinscriptos");
        menuItemTablaPreinscriptos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuItemTablaPreinscriptosActionPerformed(evt);
            }
        });
        jMenu1.add(menuItemTablaPreinscriptos);

        menuItemRankingCarrera.setText("Ranking por Carrera");
        menuItemRankingCarrera.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuItemRankingCarreraActionPerformed(evt);
            }
        });
        jMenu1.add(menuItemRankingCarrera);

        menuItemRankingProv.setText("Ranking por Provincia");
        menuItemRankingProv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuItemRankingProvActionPerformed(evt);
            }
        });
        jMenu1.add(menuItemRankingProv);

        menubar.add(jMenu1);

        menuItemSalir.setForeground(new java.awt.Color(255, 255, 255));
        menuItemSalir.setText("Salir");
        menuItemSalir.setBorderPainted(false);
        menuItemSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        menuItemSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                menuItemSalirMouseClicked(evt);
            }
        });
        menubar.add(menuItemSalir);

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

    private void menuItemRankingProvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuItemRankingProvActionPerformed
        PrincipalController.mostrarListaOrigen();
    }//GEN-LAST:event_menuItemRankingProvActionPerformed

    private void menuItemCargaDeDatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuItemCargaDeDatosActionPerformed
        PrincipalController.mostrarPreinscripcion();
    }//GEN-LAST:event_menuItemCargaDeDatosActionPerformed

    private void menuItemTablaPreinscriptosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuItemTablaPreinscriptosActionPerformed
        PrincipalController.mostrarPreliminar();
    }//GEN-LAST:event_menuItemTablaPreinscriptosActionPerformed

    private void menuItemRankingCarreraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuItemRankingCarreraActionPerformed
        PrincipalController.mostrarListaCarrera();
    }//GEN-LAST:event_menuItemRankingCarreraActionPerformed

    private void menuItemSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_menuItemSalirMouseClicked
        JOptionPane.showMessageDialog(this, "Ignacio Javier Paz - 2K3", "Trabajo Realizado por:", JOptionPane.INFORMATION_MESSAGE);
        PrincipalController.ocultar();
    }//GEN-LAST:event_menuItemSalirMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JMenuItem menuItemCargaDeDatos;
    private javax.swing.JMenuItem menuItemRankingCarrera;
    private javax.swing.JMenuItem menuItemRankingProv;
    private javax.swing.JMenu menuItemSalir;
    private javax.swing.JMenuItem menuItemTablaPreinscriptos;
    private javax.swing.JMenuBar menubar;
    // End of variables declaration//GEN-END:variables
}
