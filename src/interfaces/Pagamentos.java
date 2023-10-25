package interfaces;

import java.sql.*;
import Connection.ConectarBd;
import javax.swing.JOptionPane;
import net.proteanit.sql.DbUtils;

/**
 *
 * @author Richard
 */
public class Pagamentos extends javax.swing.JFrame {

    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    /**
     * Creates new form Pagamentos
     */
    public Pagamentos() {
        initComponents();
        conexao = ConectarBd.conectabd();
    }

    private void pesquisarCli() {
        String sql = "select id_al as Id,nome as aluno,fone,Senha,pagamento as vencimento from aluno where nome like ?";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, jPesquisar.getText() + "%");
            rs = pst.executeQuery();
            tbAlu.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    public void set_cap() {
        int setar = tbAlu.getSelectedRow();
        jId.setText(tbAlu.getModel().getValueAt(setar, 0).toString());
        txtVen.setText(tbAlu.getModel().getValueAt(setar, 4).toString());
    }

    private void lanca() {
        String sql = "insert into financeiro (id_al,vencimento,dt_pg,valor,situacao,valor_pg) values(?,?,?,?,?,?)";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, jId.getText());
            pst.setString(2, txtVen.getText());
            pst.setString(3, txtDtpg.getText());
            pst.setString(4, txtValor.getText());
            pst.setString(5, cboSitu.getSelectedItem().toString());
            pst.setString(6, txtPg.getText());
            int lanca = pst.executeUpdate();
            if (lanca > 0) {
                //  System.out.println("adicionado");
                JOptionPane.showMessageDialog(null, "Lançado com Sucesso!");
                txtVen.setText(null);
                txtDtpg.setText(null);
                txtValor.setText(null);
                txtPg.setText(null);

            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    private void pesquisarPg() {
        String sql = "select financeiro.id_f as id,aluno.nome ,financeiro.vencimento,financeiro.dt_pg as pagamento,financeiro.valor,financeiro.situacao,financeiro.valor_pg as pago  from financeiro  join aluno \n" +
"on aluno.id_al =  financeiro.id_al where aluno.id_al like ?";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, jId.getText() + "%");
            rs = pst.executeQuery();
            tbPg.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    public void set_pg() {
        int setar = tbPg.getSelectedRow();
        txtIdI.setText(tbPg.getModel().getValueAt(setar, 0).toString());
        txtVen.setText(tbPg.getModel().getValueAt(setar, 2).toString());
        txtDtpg.setText(tbPg.getModel().getValueAt(setar, 3).toString());
        txtValor.setText(tbPg.getModel().getValueAt(setar, 4).toString());
        txtPg.setText(tbPg.getModel().getValueAt(setar, 6).toString());
    }

    private void alterar() {
        String sql = "update financeiro set vencimento=?,dt_pg=?,valor=?,situacao=?,valor_pg=? where id_al=? ";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, txtVen.getText());
            pst.setString(2, txtDtpg.getText());
            pst.setString(3, txtValor.getText());
            pst.setString(4, cboSitu.getSelectedItem().toString());
            pst.setString(5, txtPg.getText());
            pst.setString(6, jId.getText());

            int adicionar = pst.executeUpdate();
            if (adicionar > 0) {

                JOptionPane.showMessageDialog(null, "Alterado com Sucesso!");
                txtVen.setText(null);
                txtDtpg.setText(null);
                txtValor.setText(null);
                txtPg.setText(null);

            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    private void remover() {

        int confirma = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir");
        if (confirma == JOptionPane.YES_OPTION) {
            String sql = "delete from financeiro where id_f = ?";
            try {
                pst = conexao.prepareStatement(sql);
                pst.setString(1, txtIdI.getText());
                int apagado = pst.executeUpdate();
                if (apagado > 0) {
                    JOptionPane.showMessageDialog(null, "Excluido com sucesso");
                    txtVen.setText(null);
                    txtDtpg.setText(null);
                    txtValor.setText(null);
                    txtPg.setText(null);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);

            }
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
        jPesquisar = new javax.swing.JTextField();
        jId = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbAlu = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbPg = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cboSitu = new javax.swing.JComboBox<>();
        txtPg = new javax.swing.JTextField();
        txtValor = new javax.swing.JTextField();
        txtDtpg = new javax.swing.JFormattedTextField();
        txtVen = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        txtIdI = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Financeiro");

        jPanel1.setLayout(null);

        jPesquisar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jPesquisarKeyReleased(evt);
            }
        });
        jPanel1.add(jPesquisar);
        jPesquisar.setBounds(20, 30, 400, 30);

        jId.setBackground(new java.awt.Color(204, 204, 204));
        jId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jIdActionPerformed(evt);
            }
        });
        jId.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jIdKeyReleased(evt);
            }
        });
        jPanel1.add(jId);
        jId.setBounds(540, 30, 40, 30);

        jLabel11.setFont(new java.awt.Font("Comic Sans MS", 1, 12)); // NOI18N
        jLabel11.setText("*Id");
        jPanel1.add(jLabel11);
        jLabel11.setBounds(500, 40, 30, 18);

        tbAlu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "aluno", "fone", "vencimento"
            }
        ));
        tbAlu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbAluMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbAlu);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(20, 70, 690, 190);

        tbPg.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbPg.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPgMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbPg);

        jPanel1.add(jScrollPane2);
        jScrollPane2.setBounds(20, 580, 690, 210);

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/icon/search.png"))); // NOI18N
        jPanel1.add(jButton4);
        jButton4.setBounds(440, 30, 40, 33);

        jLabel1.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        jLabel1.setText("Historico de mensalidades");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(250, 550, 180, 17);

        jLabel2.setFont(new java.awt.Font("Comic Sans MS", 1, 11)); // NOI18N
        jLabel2.setText("Vencimento");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(70, 330, 80, 20);

        jLabel5.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        jLabel5.setText("Efetuar Pagamento");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(270, 280, 129, 21);

        jLabel3.setFont(new java.awt.Font("Comic Sans MS", 1, 11)); // NOI18N
        jLabel3.setText("Data pagamento");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(180, 330, 100, 20);

        jLabel4.setFont(new java.awt.Font("Comic Sans MS", 1, 11)); // NOI18N
        jLabel4.setText("Valor");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(300, 330, 50, 20);

        jLabel7.setFont(new java.awt.Font("Comic Sans MS", 1, 11)); // NOI18N
        jLabel7.setText("Valor Pago");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(510, 330, 70, 20);

        jLabel6.setFont(new java.awt.Font("Comic Sans MS", 1, 11)); // NOI18N
        jLabel6.setText("Situação");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(410, 330, 60, 20);

        cboSitu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pago", "Pendente" }));
        jPanel1.add(cboSitu);
        cboSitu.setBounds(410, 360, 90, 30);

        txtPg.setText("0");
        txtPg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPgActionPerformed(evt);
            }
        });
        jPanel1.add(txtPg);
        txtPg.setBounds(510, 360, 70, 30);

        txtValor.setText("0");
        txtValor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtValorActionPerformed(evt);
            }
        });
        jPanel1.add(txtValor);
        txtValor.setBounds(300, 360, 90, 30);

        try {
            txtDtpg.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("## /## /####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        txtDtpg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDtpgActionPerformed(evt);
            }
        });
        jPanel1.add(txtDtpg);
        txtDtpg.setBounds(180, 360, 90, 30);

        txtVen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtVenActionPerformed(evt);
            }
        });
        jPanel1.add(txtVen);
        txtVen.setBounds(70, 360, 80, 30);

        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/icon/file.png"))); // NOI18N
        jButton5.setToolTipText("Alterar");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5);
        jButton5.setBounds(230, 450, 100, 80);

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/icon/save.png"))); // NOI18N
        jButton1.setToolTipText("Lançar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(110, 450, 100, 80);

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/icon/printer.png"))); // NOI18N
        jButton3.setToolTipText("Imprimir");
        jPanel1.add(jButton3);
        jButton3.setBounds(350, 450, 100, 80);

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/icon/file-1.png"))); // NOI18N
        jButton2.setToolTipText("Excluir");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(470, 450, 100, 80);

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/iOS8_wallp_iPad.jpg"))); // NOI18N
        jPanel1.add(jLabel8);
        jLabel8.setBounds(0, 0, 760, 830);
        jPanel1.add(txtIdI);
        txtIdI.setBounds(10, 360, 50, 30);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 746, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 812, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jIdKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jIdKeyReleased
        pesquisarPg();
    }//GEN-LAST:event_jIdKeyReleased

    private void jIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jIdActionPerformed

    private void jPesquisarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jPesquisarKeyReleased

        pesquisarCli();
    }//GEN-LAST:event_jPesquisarKeyReleased

    private void txtDtpgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDtpgActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDtpgActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        remover();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtVenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtVenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtVenActionPerformed

    private void txtValorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtValorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtValorActionPerformed

    private void txtPgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPgActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPgActionPerformed

    private void tbAluMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbAluMouseClicked
        set_cap();
    }//GEN-LAST:event_tbAluMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        lanca();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void tbPgMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPgMouseClicked
        set_pg();
    }//GEN-LAST:event_tbPgMouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        alterar();
    }//GEN-LAST:event_jButton5ActionPerformed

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
            java.util.logging.Logger.getLogger(Pagamentos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Pagamentos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Pagamentos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Pagamentos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Pagamentos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cboSitu;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JTextField jId;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jPesquisar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tbAlu;
    private javax.swing.JTable tbPg;
    private javax.swing.JFormattedTextField txtDtpg;
    private javax.swing.JTextField txtIdI;
    private javax.swing.JTextField txtPg;
    private javax.swing.JTextField txtValor;
    private javax.swing.JTextField txtVen;
    // End of variables declaration//GEN-END:variables
}
