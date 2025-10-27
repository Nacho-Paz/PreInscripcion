/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.ColegioController;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.border.AbstractBorder;
import javax.swing.border.Border;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

/**
 *
 * @author ignac
 */
public class VistaColegio extends javax.swing.JFrame {

    /**
     * Creates new form VistaColegio
     */
    public VistaColegio() {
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
        inputNombre.setBackground(Color.decode("#CCCCCC"));
        inputTitulo.setBackground(Color.decode("#CCCCCC"));
        inputAnio.setBackground(Color.decode("#CCCCCC"));
        inputNombre.setForeground(Color.BLACK);
        inputTitulo.setForeground(Color.BLACK);
        inputAnio.setForeground(Color.BLACK);

        inputNombre.setBorder(new RoundedBorder(20));
        inputNombre.setMargin(new Insets(0, 10, 0, 10));
        inputTitulo.setBorder(new RoundedBorder(20));
        inputTitulo.setMargin(new Insets(0, 10, 0, 10));
        inputAnio.setBorder(new RoundedBorder(20));
        inputAnio.setMargin(new Insets(0, 10, 0, 10));

        inputNombre.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                inputNombre.setBorder(new VistaColegio.RoundedBorder(20, Color.decode("#FF6600"), 2));
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                if (inputNombre.getText().isEmpty()) {
                    inputNombre.setBorder(new VistaColegio.RoundedBorder(20));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });

        inputTitulo.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                inputTitulo.setBorder(new VistaColegio.RoundedBorder(20, Color.decode("#FF6600"), 2));
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                if (inputTitulo.getText().isEmpty()) {
                    inputTitulo.setBorder(new VistaColegio.RoundedBorder(20));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });

        inputAnio.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                inputAnio.setBorder(new VistaColegio.RoundedBorder(20, Color.decode("#FF6600"), 2));
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                if (inputAnio.getText().isEmpty()) {
                    inputAnio.setBorder(new VistaColegio.RoundedBorder(20));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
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

        //VALIDACIONES
        inputNombre.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char c = e.getKeyChar();

                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE || e.getKeyCode() == KeyEvent.VK_DELETE) {
                    return;
                }

                if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
                    e.consume(); // Ignorar la tecla
                    mostrarAdvertencia("Este campo solo permite letras.");
                    inputNombre.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }

            @Override
            public void keyTyped(KeyEvent e) {
                if (inputNombre.getText().length() >= 49) {
                    e.consume(); // Bloquear entrada si se supera la longitud máxima
                    mostrarAdvertencia("Este campo solo permite hasta " + 50 + " caracteres.");
                    inputNombre.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }
        });

        inputTitulo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char c = e.getKeyChar();

                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE || e.getKeyCode() == KeyEvent.VK_DELETE) {
                    return;
                }

                if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
                    e.consume(); // Ignorar la tecla
                    mostrarAdvertencia("Este campo solo permite letras.");
                    inputTitulo.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }

            @Override
            public void keyTyped(KeyEvent e) {
                if (inputTitulo.getText().length() >= 49) {
                    e.consume(); // Bloquear entrada si se supera la longitud máxima
                    mostrarAdvertencia("Este campo solo permite hasta " + 50 + " caracteres.");
                    inputTitulo.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }
        });

        // Validar solo números
        inputAnio.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char c = e.getKeyChar();

                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE || e.getKeyCode() == KeyEvent.VK_DELETE) {
                    return;
                }

                if (!Character.isDigit(c) && e.getKeyCode() != KeyEvent.VK_SPACE) {
                    e.consume(); // Ignorar la tecla
                    mostrarAdvertencia("Este campo solo permite números.");
                    inputAnio.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }

            @Override
            public void keyTyped(KeyEvent e) {
                if (inputAnio.getText().length() >= 5) {
                    e.consume(); // Bloquear entrada si se supera la longitud máxima
                    mostrarAdvertencia("Este campo solo permite hasta " + 5 + " caracteres.");
                    inputAnio.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }
        });
    }

    private void mostrarAdvertencia(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Ingreso incorrecto", JOptionPane.WARNING_MESSAGE);
    }

    private int validacionVacio() {
        //inputNombre validar
        String data = inputNombre.getText().trim(); //El.trim elemina espacios al final e inicio
        int validador = 0;
        if (data.isEmpty()) {
            //Ventana emergente
            JOptionPane.showMessageDialog(this, "El campo 'Nombre' no puede estar vacio", "Error de Validacion", JOptionPane.WARNING_MESSAGE);
        } else {
            //inputTitulo validar
            data = inputTitulo.getText().trim(); //El.trim elemina espacios al final e inicio
            if (data.isEmpty()) {
                //Ventana emergente
                JOptionPane.showMessageDialog(this, "El campo 'Titulo' no puede estar vacio", "Error de Validacion", JOptionPane.WARNING_MESSAGE);
            } else {
                //inputDocumento validar
                data = inputAnio.getText().trim(); //El.trim elemina espacios al final e inicio
                if (data.isEmpty()) {
                    //Ventana emergente
                    JOptionPane.showMessageDialog(this, "El campo 'Año Egreso' no puede estar vacio", "Error de Validacion", JOptionPane.WARNING_MESSAGE);
                } else {
                    validador = 1;
                }

            }

        }
        return validador;
    }

    private void setFiltro(JTextField tf, String tipoFiltro) {
        ((AbstractDocument) tf.getDocument()).setDocumentFilter(new CustomDocumentFilter(tipoFiltro));
    }

    //creo el filtro interno
    class CustomDocumentFilter extends DocumentFilter {

        private String tipoFiltro;

        public CustomDocumentFilter(String tipoFiltro) {
            this.tipoFiltro = tipoFiltro;
        }

        @Override
        public void insertString(DocumentFilter.FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if (esValido(string)) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(DocumentFilter.FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            if (esValido(text)) {
                super.replace(fb, offset, length, text, attrs);
            }
        }

        private boolean esValido(String texto) {
            for (char c : texto.toCharArray()) {
                if (tipoFiltro.equals("LETRAS") && !Character.isLetter(c)) {
                    return false;
                }
                if (tipoFiltro.equals("NUMEROS") && !Character.isDigit(c)) {
                    return false;
                }
                if (tipoFiltro.equals("LETRAS_NUMEROS") && !Character.isLetterOrDigit(c)) {
                    return false;
                }
            }
            return true;
        }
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

    class RoundedBorder implements Border {

        private int radius;
        private Color borderColor;
        private int ancho;

        public RoundedBorder(int radius, Color color, int ancho) {
            this.radius = radius;
            this.borderColor = color;
            this.ancho = ancho;
        }

        public RoundedBorder(int radius) {
            this(radius, Color.WHITE, 2);
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(5, 5, 5, 5);
        }

        @Override
        public boolean isBorderOpaque() {
            return true;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2d.setColor(borderColor);

            g2d.setStroke(new BasicStroke(ancho)); // Grosor del borde
            g2d.draw(new RoundRectangle2D.Double(x, y, width - 1, height - 1, radius, radius));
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
        inputNombre = new javax.swing.JTextField();
        inputTitulo = new javax.swing.JTextField();
        inputAnio = new javax.swing.JTextField();
        buttonSiguiente = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("PreInscripcion");

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setForeground(new java.awt.Color(127, 127, 127));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Ingreso de Colegio:");

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel2.setText("Nombre:");

        jLabel3.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel3.setText("Título:");

        jLabel4.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel4.setText("Año de Egreso:");

        buttonSiguiente.setText("Siguiente");
        buttonSiguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonSiguienteActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/colegio-removebg-preview.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(21, 21, 21))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(50, 50, 50))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(buttonSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel2)
                                .addComponent(jLabel3)
                                .addComponent(jLabel4))
                            .addGap(30, 30, 30)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(inputNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(inputTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(inputAnio, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1)
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(inputNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(inputTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(inputAnio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addComponent(buttonSiguiente)
                .addGap(20, 20, 20))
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
        if (validacionVacio() == 1) {
            JOptionPane.showMessageDialog(this, "¡Datos guardos correctamente!", "Exito", JOptionPane.INFORMATION_MESSAGE);
            ColegioController.siguiente();
        }
    }//GEN-LAST:event_buttonSiguienteActionPerformed

    public JTextField getInputNombre() {
        return inputNombre;
    }

    public void setInputNombre(JTextField inputNombre) {
        this.inputNombre = inputNombre;
    }

    public JTextField getInputTitulo() {
        return inputTitulo;
    }

    public void setInputTitulo(JTextField inputTitulo) {
        this.inputTitulo = inputTitulo;
    }

    public JTextField getInputAnio() {
        return inputAnio;
    }

    public void setInputAnio(JTextField inputAnio) {
        this.inputAnio = inputAnio;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buttonSiguiente;
    private javax.swing.JTextField inputAnio;
    private javax.swing.JTextField inputNombre;
    private javax.swing.JTextField inputTitulo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
