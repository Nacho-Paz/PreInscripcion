/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.PreInscripcionController;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.AbstractBorder;
import javax.swing.border.Border;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

/**
 *
 * @author ignac
 */
public class VistaPreInscripcion extends javax.swing.JFrame {

    /**
     * Creates new form VistaPreInscripcion
     */
    public VistaPreInscripcion() {
        initComponents();
        personalizarComponentes();
    }

    private void personalizarComponentes() {
        // Cambiar el icono del JFrame
        ImageIcon icono = new ImageIcon(getClass().getResource("/images/logoFac.png"));
        this.setIconImage(icono.getImage());

        menubar.setBackground(Color.decode("#FF6600"));
        jLabel1.setForeground(Color.decode("#FF6600"));
        jLabel2.setForeground(Color.decode("#FF6600"));
        jLabel3.setForeground(Color.decode("#FF6600"));
        jLabel4.setForeground(Color.decode("#FF6600"));
        jLabel5.setForeground(Color.decode("#FF6600"));
        jLabel6.setForeground(Color.decode("#FF6600"));
        jLabel7.setForeground(Color.decode("#FF6600"));
        menubar.setMargin(new Insets(0, 0, 0, 0)); // Sin márgenes en el JMenuBar
        menubar.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0)); // Sin bordes
        menuItemVolver.setMargin(new Insets(0, 0, 0, 0)); // Sin márgenes en el JMenu
        menuItemVolver.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0)); // Sin bordes
        inputNombre.setBackground(Color.decode("#CCCCCC"));
        inputDomicilio.setBackground(Color.decode("#CCCCCC"));
        inputDocumento.setBackground(Color.decode("#CCCCCC"));
        inputApellido.setBackground(Color.decode("#CCCCCC"));
        boxProvincia.setBackground(Color.WHITE);
        boxSexo.setBackground(Color.WHITE);
        inputNombre.setForeground(Color.BLACK);
        inputDomicilio.setForeground(Color.BLACK);
        inputDocumento.setForeground(Color.BLACK);
        inputApellido.setForeground(Color.BLACK);
        boxProvincia.setForeground(Color.BLACK);
        boxSexo.setForeground(Color.BLACK);

        setFiltro(inputNombre, "LETRAS");
        setFiltro(inputApellido, "LETRAS");
        setFiltro(inputDocumento, "NUMEROS");
        setFiltro(inputDomicilio, "LETRAS_NUMEROS");

        inputNombre.setBorder(new RoundedBorder(20));
        inputNombre.setMargin(new Insets(0, 10, 0, 10));
        inputDomicilio.setBorder(new RoundedBorder(20));
        inputDomicilio.setMargin(new Insets(0, 10, 0, 10));
        inputDocumento.setBorder(new RoundedBorder(20));
        inputDocumento.setMargin(new Insets(0, 10, 0, 10));
        inputApellido.setBorder(new RoundedBorder(20));
        inputApellido.setMargin(new Insets(0, 10, 0, 10));
        UIManager.put("boxProvincia.border", BorderFactory.createEmptyBorder());
        UIManager.put("boxSexo.border", BorderFactory.createEmptyBorder());
        boxSexo.setEditable(false);
        boxProvincia.setEditable(false);

        // Cambiar el color del borde al escribir
        inputNombre.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                // Cuando el usuario escribe, cambiar el color del borde
                inputNombre.setBorder(new RoundedBorder(20, Color.decode("#FF6600"), 2));
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                // Si el campo está vacío, restaurar el borde original
                if (inputNombre.getText().isEmpty()) {
                    inputNombre.setBorder(new RoundedBorder(20));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                // No es necesario pero hay que implementarlo ya que es abstracto
            }
        });

        inputDomicilio.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                inputDomicilio.setBorder(new RoundedBorder(20, Color.decode("#FF6600"), 2));
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                if (inputDomicilio.getText().isEmpty()) {
                    inputDomicilio.setBorder(new RoundedBorder(20));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });

        inputDocumento.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                inputDocumento.setBorder(new RoundedBorder(20, Color.decode("#FF6600"), 2));
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                if (inputDocumento.getText().isEmpty()) {
                    inputDocumento.setBorder(new RoundedBorder(20));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });

        inputApellido.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                inputApellido.setBorder(new RoundedBorder(20, Color.decode("#FF6600"), 2));
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                if (inputApellido.getText().isEmpty()) {
                    inputApellido.setBorder(new RoundedBorder(20));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });

        // Cambiar color cuando gana o pierde foco
        boxProvincia.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                boxProvincia.setBackground(Color.decode("#FF6600"));
            }

            @Override
            public void focusLost(FocusEvent e) {
                boxProvincia.setBackground(Color.decode("#FF6600"));
            }
        });

        boxProvincia.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                boxProvincia.setBackground(Color.decode("#FF6600"));
                boxProvincia.setForeground(Color.WHITE);
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                boxProvincia.setBackground(Color.decode("#FF6600"));
                boxProvincia.setForeground(Color.WHITE);
            }

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {
                // Nada
            }
        });

        boxSexo.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                boxSexo.setBackground(Color.decode("#FF6600"));
            }

            @Override
            public void focusLost(FocusEvent e) {
                boxSexo.setBackground(Color.decode("#FF6600"));
            }
        });

        boxSexo.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                boxSexo.setBackground(Color.decode("#FF6600"));
                boxSexo.setForeground(Color.WHITE);
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                boxSexo.setBackground(Color.decode("#FF6600"));
                boxSexo.setForeground(Color.WHITE);
            }

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {
                // Nada
            }
        });

        buttonSiguiente.setBackground(Color.decode("#CCCCCC"));
        buttonSiguiente.setForeground(Color.WHITE);

        //buttonSiguiente.setBorderPainted(false); // Desactivar el borde pintado
        buttonSiguiente.setFocusPainted(false);  // Eliminar el enfoque al hacer clic
        //buttonSiguiente.setContentAreaFilled(false); // Quitar el fondo predeterminado
        buttonSiguiente.setBorder(new RoundedBorderr(20, Color.WHITE, 2));

        buttonSiguiente.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                //buttonSiguiente.setBackground(Color.GREEN); // Cambiar el color al pasar el mouse
                buttonSiguiente.setForeground(Color.decode("#FF6600"));
                buttonSiguiente.setBorder(new RoundedBorderr(20, Color.decode("#FF6600"), 2));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                //buttonSiguiente.setBackground(Color.decode("#CCCCCC")); // Restaurar el color original
                buttonSiguiente.setForeground(Color.WHITE);
                buttonSiguiente.setBorder(new RoundedBorderr(20, Color.WHITE, 2));
            }
        });

        //VALIDACIONES
        // Validar solo letras
        inputNombre.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char c = e.getKeyChar();

                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE || e.getKeyCode() == KeyEvent.VK_DELETE) {
                    return;
                }
                
//                ¿Para qué sirve?
//Evita que estas teclas sean bloqueadas o generen una advertencia cuando el usuario las usa para corregir el texto. Sin esta condición, el código que valida los caracteres podría bloquear la eliminación de texto, lo que impediría que el usuario borre o corrija lo que escribió.
//
//Ejemplo sin esta validación
//Imaginemos que un usuario quiere ingresar su nombre pero se equivoca y escribe un número. Si el código no tuviera esa condición, al presionar Backspace para borrarlo, el evento de validación podría bloquear la tecla y no permitirle corregir el error.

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

        // Validar solo letras
        inputApellido.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char c = e.getKeyChar();

                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE || e.getKeyCode() == KeyEvent.VK_DELETE) {
                    return;
                }

                if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
                    e.consume(); // Ignorar la tecla
                    mostrarAdvertencia("Este campo solo permite letras.");
                    inputApellido.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }

            @Override
            public void keyTyped(KeyEvent e) {
                if (inputApellido.getText().length() >= 49) {
                    e.consume(); // Bloquear entrada si se supera la longitud máxima
                    mostrarAdvertencia("Este campo solo permite hasta " + 50 + " caracteres.");
                    inputApellido.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }
        });

        // Validar solo números
        inputDocumento.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char c = e.getKeyChar();

                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE || e.getKeyCode() == KeyEvent.VK_DELETE) {
                    return;
                }

                if (!Character.isDigit(c) && e.getKeyCode() != KeyEvent.VK_SPACE) {
                    e.consume(); // Ignorar la tecla
                    mostrarAdvertencia("Este campo solo permite números.");
                    inputDocumento.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }

            @Override
            public void keyTyped(KeyEvent e) {
                if (inputDocumento.getText().length() >= 10) {
                    e.consume(); // Bloquear entrada si se supera la longitud máxima
                    mostrarAdvertencia("Este campo solo permite hasta " + 10 + " caracteres.");
                    inputDocumento.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }
        });

        // Validar letras y números (sin símbolos)
        inputDomicilio.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char c = e.getKeyChar();

                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE || e.getKeyCode() == KeyEvent.VK_DELETE) {
                    return;
                }

                if (!Character.isLetterOrDigit(c)) {
                    e.consume(); // Ignorar la tecla
                    mostrarAdvertencia("Este campo solo permite letras y números.");
                    inputDomicilio.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }

            @Override
            public void keyTyped(KeyEvent e) {
                if (inputDomicilio.getText().length() >= 49) {
                    e.consume(); // Bloquear entrada si se supera la longitud máxima
                    mostrarAdvertencia("Este campo solo permite hasta " + 50 + " caracteres.");
                    inputDomicilio.setBorder(new RoundedBorder(20, Color.RED, 2));
                }
            }
        });
    }

    private void mostrarAdvertencia(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Ingreso incorrecto", JOptionPane.WARNING_MESSAGE);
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

        // Constructor para el borde redondeado con un color y anchoo
        public RoundedBorder(int radius) {
            this(radius, Color.WHITE, 2);
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(5, 5, 5, 5); // Ajusta los márgenes del borde
        }

        @Override
        public boolean isBorderOpaque() {
            return true;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Establecer el color del borde
            g2d.setColor(borderColor);

            // Dibujar un rectángulo redondeado
            g2d.setStroke(new BasicStroke(ancho)); // Grosor del borde
            g2d.draw(new RoundRectangle2D.Double(x, y, width - 1, height - 1, radius, radius));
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
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        inputNombre = new javax.swing.JTextField();
        inputApellido = new javax.swing.JTextField();
        inputDocumento = new javax.swing.JTextField();
        inputDomicilio = new javax.swing.JTextField();
        boxSexo = new javax.swing.JComboBox<>();
        boxProvincia = new javax.swing.JComboBox<>();
        buttonSiguiente = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        menubar = new javax.swing.JMenuBar();
        menuItemVolver = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Ingreso de Datos Personales:");

        jLabel2.setBackground(new java.awt.Color(192, 80, 6));
        jLabel2.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel2.setText("Nombre:");

        jLabel3.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel3.setText("Apellido:");

        jLabel4.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel4.setText("Documento:");

        jLabel5.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel5.setText("Sexo:");

        jLabel6.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel6.setText("Domicilio:");

        jLabel7.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel7.setText("Provincia:");

        inputNombre.setBackground(new java.awt.Color(60, 63, 65));
        inputNombre.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        inputNombre.setForeground(new java.awt.Color(255, 255, 255));
        inputNombre.setBorder(null);
        inputNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inputNombreActionPerformed(evt);
            }
        });

        inputApellido.setBackground(new java.awt.Color(60, 63, 65));
        inputApellido.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        inputApellido.setForeground(new java.awt.Color(255, 255, 255));
        inputApellido.setBorder(null);

        inputDocumento.setBackground(new java.awt.Color(60, 63, 65));
        inputDocumento.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        inputDocumento.setForeground(new java.awt.Color(255, 255, 255));
        inputDocumento.setBorder(null);

        inputDomicilio.setBackground(new java.awt.Color(60, 63, 65));
        inputDomicilio.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        inputDomicilio.setForeground(new java.awt.Color(255, 255, 255));
        inputDomicilio.setBorder(null);

        boxSexo.setBackground(new java.awt.Color(102, 102, 102));
        boxSexo.setEditable(true);
        boxSexo.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        boxSexo.setForeground(new java.awt.Color(255, 255, 255));
        boxSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Hombre", "Mujer", "Otro" }));
        boxSexo.setBorder(null);
        boxSexo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                boxSexoActionPerformed(evt);
            }
        });

        boxProvincia.setEditable(true);
        boxProvincia.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        boxProvincia.setForeground(new java.awt.Color(255, 255, 255));
        boxProvincia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Buenos Aires", "CABA", "Catamarca", "Chaco", "Chubut", "Cordoba", "Corrientes", "Entre Rios", "Formosa", "Jujuy", "La Pampa", "La Rioja", "Mendoza", "Misiones", "Neuquen", "Rio Negro", "Salta", "San Juan", "San Luis", "Santa Cruz", "Santa Fe", "Santiago del Estero", "Tierra del Fuego", "Tucuman", "Otro" }));
        boxProvincia.setBorder(null);

        buttonSiguiente.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        buttonSiguiente.setText("Siguiente");
        buttonSiguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonSiguienteActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/user.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(backgroundLayout.createSequentialGroup()
                                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel7))
                                .addGap(23, 23, 23)
                                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(inputNombre)
                                    .addComponent(inputApellido)
                                    .addComponent(inputDocumento)
                                    .addComponent(inputDomicilio)
                                    .addComponent(boxSexo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(boxProvincia, 0, 318, Short.MAX_VALUE)))))
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(buttonSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(inputNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(inputApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(inputDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(boxSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(inputDomicilio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(boxProvincia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addComponent(buttonSiguiente)
                .addContainerGap(69, Short.MAX_VALUE))
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        menubar.setBackground(new java.awt.Color(27, 63, 86));
        menubar.setBorderPainted(false);

        menuItemVolver.setForeground(new java.awt.Color(255, 255, 255));
        menuItemVolver.setText("Volver");
        menuItemVolver.setBorderPainted(false);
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

    private void inputNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_inputNombreActionPerformed

    private void buttonSiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonSiguienteActionPerformed
        if (validacionVacio() == 1) {
            JOptionPane.showMessageDialog(this, "¡Datos guardos correctamente!", "Exito", JOptionPane.INFORMATION_MESSAGE);
            PreInscripcionController.siguiente();
        }
    }//GEN-LAST:event_buttonSiguienteActionPerformed

    private void menuItemVolverMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_menuItemVolverMouseClicked
        PreInscripcionController.volver();
    }//GEN-LAST:event_menuItemVolverMouseClicked

    private void boxSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boxSexoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_boxSexoActionPerformed

    private int validacionVacio() {
        //inputNombre validar
        String data = inputNombre.getText().trim(); //El.trim elemina espacios al final e inicio
        int validador = 0;
        if (data.isEmpty()) {
            //Ventana emergente
            JOptionPane.showMessageDialog(this, "El campo 'Nombre' no puede estar vacio", "Error de Validacion", JOptionPane.WARNING_MESSAGE);
        } else {
            //inputApellido validar
            data = inputApellido.getText().trim(); //El.trim elemina espacios al final e inicio
            if (data.isEmpty()) {
                //Ventana emergente
                JOptionPane.showMessageDialog(this, "El campo 'Apellido' no puede estar vacio", "Error de Validacion", JOptionPane.WARNING_MESSAGE);
            } else {
                //inputDocumento validar
                data = inputDocumento.getText().trim(); //El.trim elemina espacios al final e inicio
                if (data.isEmpty()) {
                    //Ventana emergente
                    JOptionPane.showMessageDialog(this, "El campo 'Documento' no puede estar vacio", "Error de Validacion", JOptionPane.WARNING_MESSAGE);
                } else {
                    //inputDomicilio validar
                    data = inputDomicilio.getText().trim(); //El.trim elemina espacios al final e inicio
                    if (data.isEmpty()) {
                        //Ventana emergente
                        JOptionPane.showMessageDialog(this, "El campo 'Domicilio' no puede estar vacio", "Error de Validacion", JOptionPane.WARNING_MESSAGE);
                    } else {
                        validador = 1;
                    }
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
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if (esValido(string)) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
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

    public JTextField getInputApellido() {
        return inputApellido;
    }

    public void setInputApellido(JTextField inputApellido) {
        this.inputApellido = inputApellido;
    }

    public JTextField getInputDocumento() {
        return inputDocumento;
    }

    public void setInputDocumento(JTextField inputDocumento) {
        this.inputDocumento = inputDocumento;
    }

    public JTextField getInputDomicilio() {
        return inputDomicilio;
    }

    public void setInputDomicilio(JTextField inputDomicilio) {
        this.inputDomicilio = inputDomicilio;
    }

    public JTextField getInputNombre() {
        return inputNombre;
    }

    public void setInputNombre(JTextField inputNombre) {
        this.inputNombre = inputNombre;
    }

    public JComboBox<String> getBoxProvincia() {
        return boxProvincia;
    }

    public void setBoxProvincia(JComboBox<String> boxProvincia) {
        this.boxProvincia = boxProvincia;
    }

    public JComboBox<String> getBoxSexo() {
        return boxSexo;
    }

    public void setBoxSexo(JComboBox<String> boxSexo) {
        this.boxSexo = boxSexo;
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JComboBox<String> boxProvincia;
    private javax.swing.JComboBox<String> boxSexo;
    private javax.swing.JButton buttonSiguiente;
    private javax.swing.JTextField inputApellido;
    private javax.swing.JTextField inputDocumento;
    private javax.swing.JTextField inputDomicilio;
    private javax.swing.JTextField inputNombre;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JMenu menuItemVolver;
    private javax.swing.JMenuBar menubar;
    // End of variables declaration//GEN-END:variables
}
