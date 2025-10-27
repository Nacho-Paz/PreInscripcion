/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.DeInscripcionController;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.border.AbstractBorder;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;

/**
 *
 * @author ignac
 */
public class VistaDeInscripcion extends javax.swing.JFrame {

    /**
     * Creates new form VistaDeInscripcion
     */
    public VistaDeInscripcion() {
        initComponents();
        personalizarComponentes();
    }

    private void personalizarComponentes() {
        // Cambiar el icono del JFrame
        ImageIcon icono = new ImageIcon(getClass().getResource("/images/logoFac.png"));
        this.setIconImage(icono.getImage());

        jLabel1.setForeground(Color.decode("#FF6600"));
        jLabel2.setForeground(Color.decode("#FF6600"));
        jLabel3.setForeground(Color.decode("#FF6600"));
        jLabel4.setForeground(Color.decode("#FF6600"));
        boxCarrera.setBackground(Color.WHITE);
        boxSede.setBackground(Color.WHITE);
        boxTurno.setBackground(Color.WHITE);
        boxCarrera.setForeground(Color.BLACK);
        boxSede.setForeground(Color.BLACK);
        boxTurno.setForeground(Color.BLACK);
        UIManager.put("boxCarrera.border", BorderFactory.createEmptyBorder());
        boxCarrera.setEditable(false);
        UIManager.put("boxSede.border", BorderFactory.createEmptyBorder());
        boxSede.setEditable(false);
        UIManager.put("boxTurno.border", BorderFactory.createEmptyBorder());
        boxTurno.setEditable(false);

        boxCarrera.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                boxCarrera.setBackground(Color.decode("#FF6600"));
                boxCarrera.setForeground(Color.WHITE);
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                boxCarrera.setBackground(Color.decode("#FF6600"));
                boxCarrera.setForeground(Color.WHITE);
            }

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {
                // Nada
            }
        });

        boxSede.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                boxSede.setBackground(Color.decode("#FF6600"));
                boxSede.setForeground(Color.WHITE);
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                boxSede.setBackground(Color.decode("#FF6600"));
                boxSede.setForeground(Color.WHITE);
            }

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {
                // Nada
            }
        });

        boxTurno.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                boxTurno.setBackground(Color.decode("#FF6600"));
                boxTurno.setForeground(Color.WHITE);
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                boxTurno.setBackground(Color.decode("#FF6600"));
                boxTurno.setForeground(Color.WHITE);
            }

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {
                // Nada
            }
        });

        buttonSiguiente.setBackground(Color.decode("#CCCCCC"));
        buttonSiguiente.setForeground(Color.WHITE);
        buttonSiguiente.setFocusPainted(false);
        buttonSiguiente.setBorder(new RoundedBorderr(20, Color.WHITE, 2));

        buttonSiguiente.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                buttonSiguiente.setForeground(Color.decode("#FF6600"));
                buttonSiguiente.setBorder(new RoundedBorderr(20, Color.decode("#FF6600"), 2));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                buttonSiguiente.setForeground(Color.WHITE);
                buttonSiguiente.setBorder(new RoundedBorderr(20, Color.WHITE, 2));
            }
        });

    }

    class RoundedBorderr extends AbstractBorder {

        private int radius;
        private Color borderColor;
        private int ancho;

        public RoundedBorderr(int radius, Color color, int ancho) {
            this.radius = radius;
            this.borderColor = color;
            this.ancho = ancho;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(ancho));
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(5, 5, 5, 5); // Ajusta los márgenes del borde
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = radius + 1;
            insets.right = radius + 1;
            insets.top = radius + 1;
            insets.bottom = radius + 1;
            return insets;
        }

        @Override
        public boolean isBorderOpaque() {
            return true;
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
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        boxCarrera = new javax.swing.JComboBox<>();
        boxTurno = new javax.swing.JComboBox<>();
        boxSede = new javax.swing.JComboBox<>();
        buttonSiguiente = new javax.swing.JToggleButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Ingreso de Datos necesarios para la Inscripción:");

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel2.setText("Carrera:");

        jLabel3.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel3.setText("Turno:");

        jLabel4.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel4.setText("Sede:");

        boxCarrera.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ingenieria en Sistemas de Informacion", "Ingenieria Electronica", "Ingenieria en Energia Electrica", "Ingenieria Mecanica", "Ingenieria Civil" }));

        boxTurno.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mañana", "Tarde", "Noche" }));

        boxSede.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sede Central", "Sede Concepcion" }));

        buttonSiguiente.setText("Agregar Alumno Preinscripto");
        buttonSiguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonSiguienteActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/arananaranja.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(16, 16, 16))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(boxCarrera, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(boxTurno, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(boxSede, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(buttonSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(86, 86, 86)))
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(41, 41, 41)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(boxCarrera, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(boxTurno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(boxSede, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addComponent(buttonSiguiente)
                .addContainerGap(32, Short.MAX_VALUE))
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void buttonSiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonSiguienteActionPerformed
        JOptionPane.showMessageDialog(this, "¡Alumno Preinscripto Correctamente!", "Exito", JOptionPane.INFORMATION_MESSAGE);
        DeInscripcionController.agregarAlumno();
    }//GEN-LAST:event_buttonSiguienteActionPerformed

    public JComboBox<String> getBoxCarrera() {
        return boxCarrera;
    }

    public void setBoxCarrera(JComboBox<String> boxCarrera) {
        this.boxCarrera = boxCarrera;
    }

    public JComboBox<String> getBoxSede() {
        return boxSede;
    }

    public void setBoxSede(JComboBox<String> boxSede) {
        this.boxSede = boxSede;
    }

    public JComboBox<String> getBoxTurno() {
        return boxTurno;
    }

    public void setBoxTurno(JComboBox<String> boxTurno) {
        this.boxTurno = boxTurno;
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> boxCarrera;
    private javax.swing.JComboBox<String> boxSede;
    private javax.swing.JComboBox<String> boxTurno;
    private javax.swing.JToggleButton buttonSiguiente;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
