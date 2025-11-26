package Vista;

import java.text.ParseException;//////valida fecha
import java.text.SimpleDateFormat;////////VALIDA FECHA
import java.util.Date;//////////VALIDA FECHA
import javax.swing.table.DefaultTableModel;///////MOSTRAR TABLA
import java.sql.ResultSet;
import Modelo.BaseSql;///CLASE BASESQL
import Modelo.Conexion;  //////CLASE CONEXION
import Modelo.Tarea; /////////CLASE TAREA
import java.sql.SQLException; //////MOSTRAR TABLA
import java.sql.Connection;
import java.sql.ResultSetMetaData;
import javax.swing.JOptionPane;    /////MENSAJES
import java.sql.PreparedStatement;

public class HomeInicioSesion extends javax.swing.JFrame {

    public HomeInicioSesion() {
        initComponents();
    }

    public void mostrarTabla() {
        try {
            DefaultTableModel modelo = new DefaultTableModel();
            tblTareas.setModel(modelo);
            PreparedStatement ps = null;
            ResultSet rs = null;
            Conexion cxn = new Conexion();
            Connection con = cxn.getConexion();
            String sql = "Select ID,Nombre,Descripcion,Fecha,Responsable From tareas";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            ResultSetMetaData rsMd = rs.getMetaData();
            int cantidadColumnas = rsMd.getColumnCount();
            modelo.addColumn("ID");
            modelo.addColumn("Nombre");
            modelo.addColumn("Descripcion");
            modelo.addColumn("Fecha");
            modelo.addColumn("Responsable");
            while (rs.next()) {
                Object[] filas = new Object[cantidadColumnas];
                for (int i = 0; i < cantidadColumnas; i++) {
                    filas[i] = rs.getObject(i + 1);
                }
                modelo.addRow(filas);
            }
        } catch (SQLException ex) {
        }
    }

    @SuppressWarnings("unchecked")
    public void limpiar() {
        txtid.setText("");
        txtnombre.setText("");
        txtdescripcion.setText("");
        txtfecha.setText("");
        txtresponsable.setText("");
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        grupodb = new javax.swing.ButtonGroup();
        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtid = new javax.swing.JTextField();
        txtnombre = new javax.swing.JTextField();
        txtfecha = new javax.swing.JTextField();
        txtdescripcion = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtresponsable = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTareas = new javax.swing.JTable();
        btnAgregar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jRadioButton3 = new javax.swing.JRadioButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("ID");

        jLabel2.setText("Nombre");

        jLabel3.setText("Fecha");

        jLabel4.setText("Descripcion");

        txtid.setEnabled(false);
        txtid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtidActionPerformed(evt);
            }
        });

        txtnombre.setEnabled(false);

        txtfecha.setEnabled(false);

        txtdescripcion.setEnabled(false);

        jLabel5.setText("Responsable");

        txtresponsable.setEnabled(false);

        tblTareas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Descripcion", "Fecha", "Responsable"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblTareas.setEnabled(false);
        tblTareas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTareasMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblTareas);

        btnAgregar.setText("Agregar");
        btnAgregar.setEnabled(false);
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        btnActualizar.setText("Actualizar");
        btnActualizar.setEnabled(false);
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.setEnabled(false);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        buttonGroup1.add(jRadioButton1);
        jRadioButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton1ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jRadioButton2);
        jRadioButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton2ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jRadioButton3);
        jRadioButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jRadioButton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel5)
                            .addComponent(jLabel1)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtresponsable, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtdescripcion, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtfecha, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtid)
                            .addComponent(txtnombre, javax.swing.GroupLayout.Alignment.LEADING)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAgregar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 67, Short.MAX_VALUE)
                        .addComponent(jRadioButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnActualizar)
                        .addGap(68, 68, 68)
                        .addComponent(jRadioButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminar)))
                .addGap(36, 36, 36))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtnombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtfecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtdescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtresponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAgregar)
                            .addComponent(btnEliminar)
                            .addComponent(btnActualizar)
                            .addComponent(jRadioButton3))
                        .addComponent(jRadioButton2, javax.swing.GroupLayout.Alignment.TRAILING))
                    .addComponent(jRadioButton1))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        Tarea usrs = new Tarea();
        BaseSql base = new BaseSql();
        int mal = 0;
        if (txtid.getText().equals("") || txtnombre.getText().equals("") || txtfecha.getText().equals("") || txtdescripcion.getText().equals("") || txtresponsable.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Hay campos vacios!!!!");
        } else {
            if (validarFecha(txtfecha.getText(), "dd-MM-yyyy")) {
                if (base.validarId(txtid.getText()) == 0) {
                    if (base.Yaexiste(txtresponsable.getText()) != 0) {

                        usrs.setId(Integer.parseInt(txtid.getText()));
                        usrs.setNombre(txtnombre.getText());
                        usrs.setFecha(txtfecha.getText());
                        usrs.setDescripcion(txtdescripcion.getText());
                        usrs.setResponsable(txtresponsable.getText());
                    } else {
                        JOptionPane.showMessageDialog(null, "ERROR: El responsable debe de existir");
                        mal = 1;
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "ERROR: ID No se puede repetir");
                    mal = 1;
                }
            } else {
                JOptionPane.showMessageDialog(null, "ERROR: Fecha no valida");
                mal = 1;
            }
            if (base.registrartareas(usrs) == true && mal == 0) {
                JOptionPane.showMessageDialog(null, "Registro exitoso");
            } else {
                JOptionPane.showMessageDialog(null, "Algo salio mal *o*");
                mal = 0;
            }
        }
        limpiar();
        mostrarTabla();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        BaseSql base = new BaseSql();
        if (txtid.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "ERROR: Ingresa el ID para Eliminar");
        } else {
            if (base.validarId(txtid.getText()) != 0) {
                int respuesta = JOptionPane.showConfirmDialog(null, "¿Seguro que quieres eliminar este campo?");
                if (respuesta == 0) {
                    if (base.IDeliminar(txtid.getText()) != 0) {
                        JOptionPane.showMessageDialog(null, "Campo eliminado");
                    } else {
                        JOptionPane.showMessageDialog(null, "ERROR: ID innexistente");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "ERROR: ID inexistente");
            }
        }
        limpiar();
        mostrarTabla();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        BaseSql base = new BaseSql();
        if (txtid.getText().equals("") || txtnombre.getText().equals("") || txtdescripcion.getText().equals("") || txtfecha.getText().equals("") || txtresponsable.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "ERROR: Campos vacios");
        } else {
            // if(base.validarId(txtid.getText())== 0 ){
            if (validarFecha(txtfecha.getText(), "dd-MM-yyyy")) {
                if (base.validarCorreo(txtresponsable.getText()) == true && base.Yaexiste(txtresponsable.getText()) == 0) {
                    JOptionPane.showMessageDialog(null, "ERROR:El responsable debe existir y ser un correo valido");
                } else {
                    try {
                        int id = Integer.parseInt(txtid.getText());
                        Connection con = base.getConexion();
                        PreparedStatement ps = con.prepareStatement("UPDATE tareas SET nombre = ?, descripcion = ?, fecha = ?,responsable= ? WHERE id = ?");
                        ps.setString(1, txtnombre.getText());
                        ps.setString(2, txtdescripcion.getText());
                        ps.setString(3, txtfecha.getText());
                        ps.setString(4, txtresponsable.getText());
                        ps.setInt(5, id);
                        ps.executeUpdate();
                        JOptionPane.showMessageDialog(null, "ACTUALIZADO");
                    } catch (SQLException e) {
                        System.out.println("Error al ejecutar la actualización: " + e.getMessage());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "ERROR: Fecha no valida");
            }
            // }else{
            //  JOptionPane.showMessageDialog(null,"ERROR: ID existente");  
            //}            
        }
        limpiar();
        mostrarTabla();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void txtidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtidActionPerformed
    }//GEN-LAST:event_txtidActionPerformed

    private void jRadioButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton3ActionPerformed
        mostrarTabla();
        btnAgregar.setEnabled(true);
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
        txtid.setEnabled(true);
        txtnombre.setEnabled(true);
        txtfecha.setEnabled(true);
        txtdescripcion.setEnabled(true);
        txtresponsable.setEnabled(true);
    }//GEN-LAST:event_jRadioButton3ActionPerformed

    private void jRadioButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton2ActionPerformed
        mostrarTabla();
        btnAgregar.setEnabled(false);
        btnActualizar.setEnabled(true);
        btnEliminar.setEnabled(false);
        txtid.setEnabled(false);
        txtnombre.setEnabled(true);
        txtfecha.setEnabled(true);
        txtdescripcion.setEnabled(true);
   txtresponsable.setEnabled(true);    }//GEN-LAST:event_jRadioButton2ActionPerformed

    private void jRadioButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton1ActionPerformed
        mostrarTabla();
        btnAgregar.setEnabled(false);
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(true);
        txtid.setEnabled(true);
        txtnombre.setEnabled(false);
        txtfecha.setEnabled(false);
        txtdescripcion.setEnabled(false);
   txtresponsable.setEnabled(false);     }//GEN-LAST:event_jRadioButton1ActionPerformed

    private void tblTareasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTareasMouseClicked
        int seleccion = tblTareas.rowAtPoint(evt.getPoint());
        txtid.setText(String.valueOf((tblTareas.getValueAt(seleccion, 0))));
        txtnombre.setText(String.valueOf((tblTareas.getValueAt(seleccion, 1))));
        txtfecha.setText(String.valueOf((tblTareas.getValueAt(seleccion, 3))));
        txtdescripcion.setText(String.valueOf((tblTareas.getValueAt(seleccion, 2))));
        txtresponsable.setText(String.valueOf((tblTareas.getValueAt(seleccion, 4))));
    }//GEN-LAST:event_tblTareasMouseClicked
    public static boolean validarFecha(String fecha, String formato) {
        SimpleDateFormat sdf = new SimpleDateFormat(formato);
        sdf.setLenient(false);
        try {
            Date date = sdf.parse(fecha);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HomeInicioSesion().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup grupodb;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tblTareas;
    private javax.swing.JTextField txtdescripcion;
    private javax.swing.JTextField txtfecha;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtnombre;
    private javax.swing.JTextField txtresponsable;
    // End of variables declaration//GEN-END:variables
}
