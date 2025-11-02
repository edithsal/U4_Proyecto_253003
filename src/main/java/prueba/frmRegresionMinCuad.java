/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package prueba;

import implementaciones.RegresionMinCuad;
import implementaciones.RegresionMinCuad.Resultado;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author Edith Ramirez
 */
public class frmRegresionMinCuad extends javax.swing.JFrame {

    public frmRegresionMinCuad() {
        initComponents();
        inicializarComboBox();
        cargarDatosDefaultLineal();
        aplicarEstiloTabla(tblPuntos);
        aplicarEstiloTabla(tblTabla);

    }
    
     private void inicializarComboBox() {
        cmbMetodo.removeAllItems();
        cmbMetodo.addItem("Regresion Lineal");
        cmbMetodo.addItem("Regresion Polinomial");
        cmbMetodo.addItem("Regresion Lineal Multiple");
        cmbMetodo.setSelectedIndex(0);

        cmbMetodo.addItemListener(evt -> {
            if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                String metodo = evt.getItem().toString();
                if (metodo.equals("Regresion Lineal")) {
                    configurarTabla(2, new String[]{"x", "y"});
                    cargarDatosDefaultLineal();
                } else if (metodo.equals("Regresion Polinomial")) {
                    configurarTabla(2, new String[]{"x", "y"});
                    cargarDatosDefaultPolinomial();
                } else {
                    configurarTabla(3, new String[]{"x1", "x2", "y"});
                    cargarDatosDefaultMultiple();
                }
                ((DefaultTableModel) tblTabla.getModel()).setRowCount(0);
                txtPasos.setText("");
                txtResultados.setText("");
            }
        });
    }

    private void configurarTabla(int columnas, String[] titulos) {
        DefaultTableModel modelo = new DefaultTableModel();
        for (String t : titulos) modelo.addColumn(t);
        tblPuntos.setModel(modelo);
    }

    private void cargarDatosDefaultLineal() {
        DefaultTableModel modelo = (DefaultTableModel) tblPuntos.getModel();
        modelo.setRowCount(0);
        modelo.addRow(new Object[]{1, 9.9});
        modelo.addRow(new Object[]{2, 9.0});
        modelo.addRow(new Object[]{3, 8.1});
        modelo.addRow(new Object[]{4, 7.1});
        modelo.addRow(new Object[]{5, 6.2});
        modelo.addRow(new Object[]{6, 5.3});
        modelo.addRow(new Object[]{7, 4.4});
        modelo.addRow(new Object[]{8, 3.6});
        modelo.addRow(new Object[]{9, 2.7});
        modelo.addRow(new Object[]{10, 1.8});
        modelo.addRow(new Object[]{11, 1.0});
        modelo.addRow(new Object[]{12, -0.7});
        modelo.addRow(new Object[]{13, -1.5});
        modelo.addRow(new Object[]{14, -2.3});
    }

    private void cargarDatosDefaultPolinomial() {
        DefaultTableModel modelo = (DefaultTableModel) tblPuntos.getModel();
        modelo.setRowCount(0);
        modelo.addRow(new Object[]{0, 1.2});
        modelo.addRow(new Object[]{2, 0.6});
        modelo.addRow(new Object[]{4, 0.4});
        modelo.addRow(new Object[]{6, -0.2});
        modelo.addRow(new Object[]{9, 0.0});
        modelo.addRow(new Object[]{11, -0.6});
        modelo.addRow(new Object[]{13, -0.4});
        modelo.addRow(new Object[]{15, -0.2});
        modelo.addRow(new Object[]{17, -0.4});
        modelo.addRow(new Object[]{19, 0.2});
        modelo.addRow(new Object[]{23, 0.4});
        modelo.addRow(new Object[]{25, 1.2});
    }

    private void cargarDatosDefaultMultiple() {
        DefaultTableModel modelo = (DefaultTableModel) tblPuntos.getModel();
        modelo.setRowCount(0);
        modelo.addRow(new Object[]{2, 3, 59});
        modelo.addRow(new Object[]{3, 5, 90});
        modelo.addRow(new Object[]{5, 7, 120});
        modelo.addRow(new Object[]{7, 9, 180});
        modelo.addRow(new Object[]{9, 11, 210});
        modelo.addRow(new Object[]{11, 14, 260});
    }

    private void aplicarEstiloTabla(javax.swing.JTable tabla) {
        java.awt.Color azulClaro = new java.awt.Color(204, 229, 255);
        java.awt.Color azulMasClaro = new java.awt.Color(229, 242, 255);
        java.awt.Color azulSeleccion = new java.awt.Color(102, 178, 255);

        tabla.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                if (isSelected) {
                    c.setBackground(azulSeleccion);
                    c.setForeground(java.awt.Color.BLACK);
                } else {
                    c.setBackground(row % 2 == 0 ? azulClaro : azulMasClaro);
                    c.setForeground(java.awt.Color.BLACK);
                }

                setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                return c;
            }
        });

        tabla.setRowHeight(25);
        tabla.setSelectionBackground(azulSeleccion);
        tabla.setSelectionForeground(java.awt.Color.BLACK);
        tabla.setGridColor(new java.awt.Color(180, 200, 230));
        tabla.getTableHeader().setBackground(new java.awt.Color(153, 204, 255));
        tabla.getTableHeader().setForeground(java.awt.Color.BLACK);
        tabla.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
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
        lblImagen = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cmbMetodo = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPuntos = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTabla = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtPasos = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtResultados = new javax.swing.JTextArea();
        jPanel3 = new javax.swing.JPanel();
        btnCalcular = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        btnSalir = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(0, 153, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Métodos de Regresión con Mínimos Cuadrado");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addComponent(jLabel1)
                .addGap(400, 400, 400))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(lblImagen, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel2.setText("Seleccione el Método: ");

        cmbMetodo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel3.setText("Ingresa los puntos x,y: ");

        tblPuntos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "x", "y"
            }
        ));
        jScrollPane1.setViewportView(tblPuntos);

        tblTabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblTabla);

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel4.setText("Pasos para llegar a la solución: ");

        txtPasos.setColumns(20);
        txtPasos.setRows(5);
        jScrollPane3.setViewportView(txtPasos);

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel5.setText("Resultados: ");

        txtResultados.setColumns(20);
        txtResultados.setRows(5);
        jScrollPane4.setViewportView(txtResultados);

        jPanel3.setBackground(new java.awt.Color(0, 153, 153));

        btnCalcular.setBackground(new java.awt.Color(0, 153, 153));
        btnCalcular.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btnCalcular.setForeground(new java.awt.Color(255, 255, 255));
        btnCalcular.setIcon(new javax.swing.ImageIcon(getClass().getResource("/cal.png"))); // NOI18N
        btnCalcular.setText("Calcular");
        btnCalcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalcularActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnCalcular, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnCalcular, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel4.setBackground(new java.awt.Color(0, 153, 153));

        btnSalir.setBackground(new java.awt.Color(0, 153, 153));
        btnSalir.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btnSalir.setForeground(new java.awt.Color(255, 255, 255));
        btnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/salidap.png"))); // NOI18N
        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnSalir, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
        );

        jPanel5.setBackground(new java.awt.Color(0, 153, 153));

        btnLimpiar.setBackground(new java.awt.Color(0, 153, 153));
        btnLimpiar.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/esc.png"))); // NOI18N
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnLimpiar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 268, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(29, 29, 29)
                                .addComponent(cmbMetodo, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1)
                            .addComponent(jScrollPane2))
                        .addGap(74, 74, 74)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3)
                            .addComponent(jScrollPane4)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(170, 170, 170)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 198, Short.MAX_VALUE)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbMetodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(27, 27, 27)
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(29, 29, 29)
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(63, 63, 63))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularActionPerformed
          try {
            String metodo = cmbMetodo.getSelectedItem().toString();
            RegresionMinCuad reg = new RegresionMinCuad();
            DefaultTableModel modelo = (DefaultTableModel) tblPuntos.getModel();

            if (metodo.equals("Regresion Lineal Multiple")) {
                ArrayList<double[]> lista = new ArrayList<>();
                for (int i = 0; i < modelo.getRowCount(); i++) {
                    Object ox1 = modelo.getValueAt(i, 0);
                    Object ox2 = modelo.getValueAt(i, 1);
                    Object oy = modelo.getValueAt(i, 2);
                    if (ox1 == null || ox2 == null || oy == null) continue;
                    try {
                        lista.add(new double[]{
                            Double.parseDouble(ox1.toString()),
                            Double.parseDouble(ox2.toString()),
                            Double.parseDouble(oy.toString())
                        });
                    } catch (NumberFormatException e) {
                        continue;
                    }
                }
                if (lista.size() < 3) {
                    JOptionPane.showMessageDialog(this, "Se requieren al menos 3 puntos validos (x1, x2, y)");
                    return;
                }
                double[][] puntos = new double[lista.size()][3];
                for (int i = 0; i < lista.size(); i++) puntos[i] = lista.get(i);

                Resultado res = reg.regresionLinealMultiple(puntos);
                txtPasos.setText(res.pasos);
                txtResultados.setText(reg.despliegaFuncionLineal(res.coef));
                llenarTablaResultadosLinealMultiple(puntos);

            } else if (metodo.equals("Regresion Lineal")) {
                ArrayList<double[]> lista = new ArrayList<>();
                for (int i = 0; i < modelo.getRowCount(); i++) {
                    Object ox = modelo.getValueAt(i, 0);
                    Object oy = modelo.getValueAt(i, 1);
                    if (ox == null || oy == null) continue;
                    try {
                        lista.add(new double[]{
                            Double.parseDouble(ox.toString()),
                            Double.parseDouble(oy.toString())
                        });
                    } catch (NumberFormatException e) {
                        continue;
                    }
                }
                double[][] puntos = new double[lista.size()][2];
                for (int i = 0; i < lista.size(); i++) puntos[i] = lista.get(i);
                Resultado res = reg.regresionLineal(puntos);
                txtPasos.setText(res.pasos);
                txtResultados.setText(reg.despliegaRecta(res.coef));
                llenarTablaResultadosLineal(puntos);

            } else { 
                ArrayList<double[]> lista = new ArrayList<>();
                for (int i = 0; i < modelo.getRowCount(); i++) {
                    Object ox = modelo.getValueAt(i, 0);
                    Object oy = modelo.getValueAt(i, 1);
                    if (ox == null || oy == null) continue;
                    try {
                        lista.add(new double[]{
                            Double.parseDouble(ox.toString()),
                            Double.parseDouble(oy.toString())
                        });
                    } catch (NumberFormatException e) {
                        continue;
                    }
                }
                double[][] puntos = new double[lista.size()][2];
                for (int i = 0; i < lista.size(); i++) puntos[i] = lista.get(i);
                int grado = 2;
                Resultado res = reg.regresionPolinomial(puntos, grado);
                txtPasos.setText(res.pasos);
                txtResultados.setText(reg.despliegaPolinomio(res.coef));
                llenarTablaResultadosPolinomial(puntos);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void llenarTablaResultadosLineal(double[][] puntos) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("xi");
        modelo.addColumn("yi");
        modelo.addColumn("xi^2");
        modelo.addColumn("xi*yi");

        double sumX = 0, sumY = 0, sumX2 = 0, sumXY = 0;
        for (double[] p : puntos) {
            double xi = p[0], yi = p[1];
            double xi2 = xi * xi;
            double xiyi = xi * yi;
            modelo.addRow(new Object[]{
                String.format("%.4f", xi),
                String.format("%.4f", yi),
                String.format("%.4f", xi2),
                String.format("%.4f", xiyi)
            });
            sumX += xi;
            sumY += yi;
            sumX2 += xi2;
            sumXY += xiyi;
        }
        modelo.addRow(new Object[]{
            "Σ",
            String.format("%.4f", sumY),
            String.format("%.4f", sumX2),
            String.format("%.4f", sumXY)
        });

        tblTabla.setModel(modelo);
    }

    private void llenarTablaResultadosPolinomial(double[][] puntos) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("xi");
        modelo.addColumn("yi");
        modelo.addColumn("xi^2");
        modelo.addColumn("xi^3");
        modelo.addColumn("xi^4");
        modelo.addColumn("xi*yi");
        modelo.addColumn("xi^2*yi");

        double sumXi = 0, sumYi = 0;
        double sumXi2 = 0, sumXi3 = 0, sumXi4 = 0;
        double sumXiYi = 0, sumXi2Yi = 0;

        for (double[] p : puntos) {
            double xi = p[0], yi = p[1];
            double xi2 = Math.pow(xi, 2);
            double xi3 = Math.pow(xi, 3);
            double xi4 = Math.pow(xi, 4);
            double xi_yi = xi * yi;
            double xi2_yi = xi2 * yi;

            modelo.addRow(new Object[]{
                String.format("%.4f", xi),
                String.format("%.4f", yi),
                String.format("%.4f", xi2),
                String.format("%.4f", xi3),
                String.format("%.4f", xi4),
                String.format("%.4f", xi_yi),
                String.format("%.4f", xi2_yi)
            });

            sumXi += xi;
            sumYi += yi;
            sumXi2 += xi2;
            sumXi3 += xi3;
            sumXi4 += xi4;
            sumXiYi += xi_yi;
            sumXi2Yi += xi2_yi;
        }

        modelo.addRow(new Object[]{
            "Σ",
            String.format("%.4f", sumYi),
            String.format("%.4f", sumXi2),
            String.format("%.4f", sumXi3),
            String.format("%.4f", sumXi4),
            String.format("%.4f", sumXiYi),
            String.format("%.4f", sumXi2Yi)
        });

        tblTabla.setModel(modelo);
    }

    private void llenarTablaResultadosLinealMultiple(double[][] puntos) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("x1i");
        modelo.addColumn("x2i");
        modelo.addColumn("yi");
        modelo.addColumn("x1i^2");
        modelo.addColumn("x2i^2");
        modelo.addColumn("x1i*x2i");
        modelo.addColumn("x1i*yi");
        modelo.addColumn("x2i*yi");

        double sumX1 = 0, sumX2 = 0, sumY = 0;
        double sumX1_2 = 0, sumX2_2 = 0;
        double sumX1X2 = 0, sumX1Y = 0, sumX2Y = 0;

        for (double[] p : puntos) {
            double x1 = p[0];
            double x2 = p[1];
            double y = p[2];

            double x1_2 = x1 * x1;
            double x2_2 = x2 * x2;
            double x1x2 = x1 * x2;
            double x1y = x1 * y;
            double x2y = x2 * y;

            modelo.addRow(new Object[]{
                String.format("%.4f", x1),
                String.format("%.4f", x2),
                String.format("%.4f", y),
                String.format("%.4f", x1_2),
                String.format("%.4f", x2_2),
                String.format("%.4f", x1x2),
                String.format("%.4f", x1y),
                String.format("%.4f", x2y)
            });

            sumX1 += x1;
            sumX2 += x2;
            sumY += y;
            sumX1_2 += x1_2;
            sumX2_2 += x2_2;
            sumX1X2 += x1x2;
            sumX1Y += x1y;
            sumX2Y += x2y;
        }

        modelo.addRow(new Object[]{
            "Σ",
            String.format("%.4f", sumX2),
            String.format("%.4f", sumY),
            String.format("%.4f", sumX1_2),
            String.format("%.4f", sumX2_2),
            String.format("%.4f", sumX1X2),
            String.format("%.4f", sumX1Y),
            String.format("%.4f", sumX2Y)
        });

        tblTabla.setModel(modelo);
    }//GEN-LAST:event_btnCalcularActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        ((DefaultTableModel) tblPuntos.getModel()).setRowCount(0);
        ((DefaultTableModel) tblTabla.getModel()).setRowCount(0);
        txtPasos.setText("");
        txtResultados.setText("");
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
         System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(frmRegresionMinCuad.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmRegresionMinCuad.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmRegresionMinCuad.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmRegresionMinCuad.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmRegresionMinCuad().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCalcular;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JComboBox<String> cmbMetodo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblImagen;
    private javax.swing.JTable tblPuntos;
    private javax.swing.JTable tblTabla;
    private javax.swing.JTextArea txtPasos;
    private javax.swing.JTextArea txtResultados;
    // End of variables declaration//GEN-END:variables
}
