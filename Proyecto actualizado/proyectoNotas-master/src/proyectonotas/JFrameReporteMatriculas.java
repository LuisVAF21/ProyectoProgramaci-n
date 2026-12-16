
package proyectonotas;

/**
 *
 * @author Luis Valerio Fonseca
 */
public class JFrameReporteMatriculas extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JFrameReporteMatriculas.class.getName());

    public JFrameReporteMatriculas() {
        initComponents();
        configurarTabla();
    }
    private static final java.time.format.DateTimeFormatter FORMATO_FECHA = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private GestionEstudiante gestionEstudiante;
    private GestionMatricula gestionMatricula;
    private javax.swing.table.DefaultTableModel modeloTabla;

    public JFrameReporteMatriculas(GestionEstudiante gestionEstudiante, GestionMatricula gestionMatricula) {
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.gestionEstudiante = gestionEstudiante;
        this.gestionMatricula = gestionMatricula;
        configurarTabla();
    }

    private void configurarTabla() {
        modeloTabla = new javax.swing.table.DefaultTableModel(
                new Object[]{"ID Matrícula", "Materia", "Grupo", "Ciclo Lectivo", "Fecha", "Estado"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblReporteMatriculas.setModel(modeloTabla);
    }

    private void buscarMatriculasPorEstudiante() {
        modeloTabla.setRowCount(0);
        lblEstudiante.setText("");

        if (gestionEstudiante == null || gestionMatricula == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "No se han cargado los gestores.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        String texto = txtCarnet.getText().trim();
        if (texto.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Digite el carné del estudiante.", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int carnet;
        try {
            carnet = Integer.parseInt(texto);
            if (carnet <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "El carné debe ser mayor que 0.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ingrese un número de carné válido.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        Estudiante estudiante = gestionEstudiante.obtenerEstudiantePorCarnet(carnet);
        if (estudiante == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "No existe un estudiante con el carné " + carnet + ".", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        lblEstudiante.setText("Estudiante: " + estudiante.getNombre() + " (Carné: " + estudiante.getCarnet() + ")");

        int encontradas = 0;
        for (int i = 0; i < gestionMatricula.getTotalMatriculas(); i++) {
            Matricula m = gestionMatricula.obtenerMatriculaEnPosicion(i);
            if (m != null && m.getEstudiante() != null && m.getEstudiante().getCarnet() == carnet) {
                String nombreMateria = (m.getGrupo() != null && m.getGrupo().getMateria() != null)
                        ? m.getGrupo().getMateria().getNombre()
                        : "Sin materia";
                String numeroGrupo = (m.getGrupo() != null)
                        ? String.valueOf(m.getGrupo().getNumerodeGrupo())
                        : "Sin grupo";
                String nombreCiclo = (m.getCicloLectivo() != null)
                        ? m.getCicloLectivo().getNombre()
                        : "Sin ciclo";
                String fechaTexto = (m.getFecha() != null)
                        ? m.getFecha().format(FORMATO_FECHA)
                        : "Sin fecha";

                modeloTabla.addRow(new Object[]{
                    m.getIDMatricula(),
                    nombreMateria,
                    numeroGrupo,
                    nombreCiclo,
                    fechaTexto,
                    m.getEstado()
                });
                encontradas++;
            }
        }

        if (encontradas == 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "El estudiante " + estudiante.getNombre() + " no tiene matrículas registradas.",
                    "Sin resultados",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void regresar() {
        dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtCarnet = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        lblEstudiante = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReporteMatriculas = new javax.swing.JTable();
        btnRegresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Carné");

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        tblReporteMatriculas.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblReporteMatriculas);

        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCarnet, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(btnBuscar))
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnRegresar)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(153, 153, 153)
                        .addComponent(lblEstudiante)))
                .addContainerGap(347, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCarnet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar))
                .addGap(18, 18, 18)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(68, 68, 68)
                        .addComponent(lblEstudiante)
                        .addContainerGap(281, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnRegresar)
                        .addGap(20, 20, 20))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
      buscarMatriculasPorEstudiante();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        regresar();
    }//GEN-LAST:event_btnRegresarActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new JFrameReporteMatriculas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEstudiante;
    private javax.swing.JTable tblReporteMatriculas;
    private javax.swing.JTextField txtCarnet;
    // End of variables declaration//GEN-END:variables
}
