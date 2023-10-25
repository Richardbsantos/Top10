package interfaces;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.Timer;
import java.sql.*;
import Connection.ConectarBd;
import com.sun.glass.events.KeyEvent;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import net.proteanit.sql.DbUtils;

/**
 *
 * @author Richard
 */
public class TelaPrincipal extends javax.swing.JFrame {

    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    /**
     * Creates new form TelaPrincipal
     */
    public TelaPrincipal() {
        setExtendedState(TelaPrincipal.MAXIMIZED_BOTH);
        setUndecorated(true);
        initComponents();
        conexao = ConectarBd.conectabd();

    }

    private void Consulta() {
        String sql = "select * from aluno where senha = ? ";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, txtCatraca.getText());
            rs = pst.executeQuery();
            if (rs.next()) {
                txtid.setText(rs.getString(1));
                txNome.setText(rs.getString(2));
                Image img = Toolkit.getDefaultToolkit().createImage(rs.getString(17));
                ImageIcon imageIcon = new ImageIcon(img);
                jLImagen.setIcon(new ImageIcon(imageIcon.getImage().getScaledInstance(jLImagen.getWidth(), jLImagen.getHeight(), Image.SCALE_DEFAULT)));

            } else {
                JOptionPane.showMessageDialog(null, "não achei");
                txtCatraca.setText(null);

            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }

    }

    private void entrada() {
        String sql = "insert into relatorio ( nome,entrada) values (?,now())";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, txtid.getText());
            int entrada = pst.executeUpdate();
            if (entrada > 0) {
                //  System.out.println("adicionado");
                JOptionPane.showMessageDialog(null, "Lançado com Sucesso!");
                txtid.setText(null);

            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    private void saida() {
        String sql = "update relatorio SET saida = now() where id = ?";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, txtIdr.getText());
            int saida = pst.executeUpdate();
            if (saida > 0) {
                //  System.out.println("adicionado");
                JOptionPane.showMessageDialog(null, "Lançado com Sucesso!");
                txtIdr.setText(null);

            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    private void pesquisarEntrada() {
        String sql = "select relatorio.id,aluno.nome,date_format(relatorio.entrada,'%d/%c/%y as %Hh%i') as entrada,date_format(relatorio.saida,'%d/%c/%y às %Hh%i') as saida from relatorio join aluno\n" +
"on aluno.id_al = relatorio.nome where aluno.id_al like ?";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, txtIdr.getText() + "%");
            rs = pst.executeQuery();
            tb2.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    public void set_ent() {
        int setar = tb2.getSelectedRow();
        txtIdr.setText(tb2.getModel().getValueAt(setar, 0).toString());

    }
   private void limpatabela(){
      int confirma =JOptionPane.showConfirmDialog(null,"Tem certeza que deseja excluir");
        if(confirma==JOptionPane.YES_OPTION){
            String sql="truncate relatorio;";
            try {
               pst=conexao.prepareStatement(sql);
               int apagado = pst.executeUpdate();
               if(apagado>0){
                   JOptionPane.showMessageDialog(null,"Excluido com sucesso");
               }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Aluno vinculado a outra tabela");
            }
        }
   }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jSair = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtCatraca = new javax.swing.JPasswordField();
        jCadastro = new javax.swing.JButton();
        jUsuario = new javax.swing.JButton();
        jConsulta = new javax.swing.JButton();
        jExercicios = new javax.swing.JButton();
        jFinanceiro = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tb2 = new javax.swing.JTable();
        jLUsuario = new javax.swing.JLabel();
        jLData = new javax.swing.JLabel();
        jLHora = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        txNome = new javax.swing.JLabel();
        jLImagen = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        txtIdr = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jAniversario = new javax.swing.JButton();
        Fundo = new javax.swing.JLabel();
        txtid = new javax.swing.JTextField();
        TxIdc = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setLayout(null);

        jSair.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/close.png"))); // NOI18N
        jSair.setToolTipText("Fechar");
        jSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jSairActionPerformed(evt);
            }
        });
        jPanel1.add(jSair);
        jSair.setBounds(1010, 0, 140, 137);

        jLabel1.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 204, 204));
        jLabel1.setText("Portaria");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(600, 180, 219, 30);

        txtCatraca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCatracaActionPerformed(evt);
            }
        });
        txtCatraca.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCatracaKeyPressed(evt);
            }
        });
        jPanel1.add(txtCatraca);
        txtCatraca.setBounds(520, 420, 240, 30);

        jCadastro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/profile.png"))); // NOI18N
        jCadastro.setToolTipText("Cadastrar");
        jCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCadastroActionPerformed(evt);
            }
        });
        jPanel1.add(jCadastro);
        jCadastro.setBounds(110, 0, 140, 137);

        jUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/user.png"))); // NOI18N
        jUsuario.setToolTipText("Usuario");
        jUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jUsuarioActionPerformed(evt);
            }
        });
        jPanel1.add(jUsuario);
        jUsuario.setBounds(260, 0, 140, 137);

        jConsulta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/search.png"))); // NOI18N
        jConsulta.setToolTipText("Consultar");
        jConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jConsultaActionPerformed(evt);
            }
        });
        jPanel1.add(jConsulta);
        jConsulta.setBounds(410, 0, 140, 137);

        jExercicios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/dumbbell-1.png"))); // NOI18N
        jExercicios.setToolTipText("Modalidades");
        jExercicios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jExerciciosActionPerformed(evt);
            }
        });
        jPanel1.add(jExercicios);
        jExercicios.setBounds(560, 0, 140, 137);

        jFinanceiro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/coins.png"))); // NOI18N
        jFinanceiro.setToolTipText("Financeiro");
        jFinanceiro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jFinanceiroActionPerformed(evt);
            }
        });
        jPanel1.add(jFinanceiro);
        jFinanceiro.setBounds(710, 0, 140, 137);

        tb2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Matricula", "Aluno", "Entrada", "Saida"
            }
        ));
        tb2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tb2MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tb2);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(100, 490, 1120, 460);

        jLUsuario.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        jLUsuario.setForeground(new java.awt.Color(51, 255, 255));
        jLUsuario.setText("Usuario");
        jPanel1.add(jLUsuario);
        jLUsuario.setBounds(60, 990, 90, 30);

        jLData.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        jLData.setForeground(new java.awt.Color(0, 204, 204));
        jPanel1.add(jLData);
        jLData.setBounds(1020, 990, 130, 30);

        jLHora.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        jLHora.setForeground(new java.awt.Color(0, 204, 204));
        jLHora.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel1.add(jLHora);
        jLHora.setBounds(1150, 990, 110, 30);

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/icon/search.png"))); // NOI18N
        jButton2.setToolTipText("Procurar aluno");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(770, 420, 40, 30);

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/info.png"))); // NOI18N
        jButton1.setToolTipText("Informaçôes");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(10, 990, 40, 30);

        txNome.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        txNome.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(txNome);
        txNome.setBounds(530, 380, 290, 30);

        jLImagen.setText("jLabel1");
        jPanel1.add(jLImagen);
        jLImagen.setBounds(540, 220, 210, 150);

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/icon/stopwatch.png"))); // NOI18N
        jButton3.setToolTipText("Entrada");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3);
        jButton3.setBounds(460, 420, 50, 30);

        txtIdr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdrActionPerformed(evt);
            }
        });
        txtIdr.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtIdrKeyReleased(evt);
            }
        });
        jPanel1.add(txtIdr);
        txtIdr.setBounds(50, 490, 40, 30);

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/icon/chronometer.png"))); // NOI18N
        jButton4.setToolTipText("Saida");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4);
        jButton4.setBounds(50, 530, 40, 40);

        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/two-circling-arrows.png"))); // NOI18N
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5);
        jButton5.setBounds(1230, 490, 30, 33);

        jAniversario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/man-in-a-party-dancing-with-people.png"))); // NOI18N
        jAniversario.setToolTipText("Aniversariante");
        jAniversario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jAniversarioActionPerformed(evt);
            }
        });
        jPanel1.add(jAniversario);
        jAniversario.setBounds(860, 0, 140, 137);

        Fundo.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        Fundo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/35141-O02IY5 -.jpg"))); // NOI18N
        jPanel1.add(Fundo);
        Fundo.setBounds(-20, 0, 1300, 1030);

        txtid.setEditable(false);
        jPanel1.add(txtid);
        txtid.setBounds(380, 420, 70, 30);

        TxIdc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxIdcActionPerformed(evt);
            }
        });
        jPanel1.add(TxIdc);
        TxIdc.setBounds(50, 450, 40, 20);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1280, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1026, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jSairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jSairActionPerformed

    private void jAniversarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jAniversarioActionPerformed
        AniversarianteDoMes al = new AniversarianteDoMes();
        al.setVisible(true);
        // TODO add your handling code here:
    }//GEN-LAST:event_jAniversarioActionPerformed

    private void jUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jUsuarioActionPerformed
        Registro rt = new Registro();
        rt.setVisible(true);
        // TODO add your handling code here:
    }//GEN-LAST:event_jUsuarioActionPerformed

    private void jCadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCadastroActionPerformed
        Cadastro ct = new Cadastro();
        ct.setVisible(true);
        // TODO add your handling code here:
    }//GEN-LAST:event_jCadastroActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        Date dataSistema = new Date();
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        jLData.setText(formato.format(dataSistema));

        // Hora
        Timer timer = new Timer(1000, new hora());
        timer.start();

        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowOpened

    private void jExerciciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jExerciciosActionPerformed
        CadastroTreino al = new CadastroTreino();
        al.setVisible(true);

    }//GEN-LAST:event_jExerciciosActionPerformed

    private void jConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jConsultaActionPerformed
        SelecConsulta al = new SelecConsulta();
        al.setVisible(true);
        // TODO add your handling code here:
    }//GEN-LAST:event_jConsultaActionPerformed

    private void jFinanceiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jFinanceiroActionPerformed
        Pagamentos al = new Pagamentos();
        al.setVisible(true);
// TODO add your handling code here:
    }//GEN-LAST:event_jFinanceiroActionPerformed

    private void txtCatracaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCatracaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCatracaActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Consulta();

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Informacoes info = new Informacoes();
        info.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        entrada();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void txtIdrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdrActionPerformed
        set_ent();
    }//GEN-LAST:event_txtIdrActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        saida();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void tb2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tb2MouseClicked
        set_ent();
    }//GEN-LAST:event_tb2MouseClicked

    private void txtIdrKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIdrKeyReleased
        pesquisarEntrada();
    }//GEN-LAST:event_txtIdrKeyReleased

    private void TxIdcActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxIdcActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxIdcActionPerformed

    private void txtCatracaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCatracaKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            Consulta();
        }
    }//GEN-LAST:event_txtCatracaKeyPressed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
       limpatabela();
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
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Fundo;
    private javax.swing.JTextField TxIdc;
    private javax.swing.JButton jAniversario;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jCadastro;
    private javax.swing.JButton jConsulta;
    private javax.swing.JButton jExercicios;
    private javax.swing.JButton jFinanceiro;
    private javax.swing.JLabel jLData;
    private javax.swing.JLabel jLHora;
    private javax.swing.JLabel jLImagen;
    public static javax.swing.JLabel jLUsuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton jSair;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton jUsuario;
    private javax.swing.JTable tb2;
    private javax.swing.JLabel txNome;
    private javax.swing.JPasswordField txtCatraca;
    private javax.swing.JTextField txtIdr;
    private javax.swing.JTextField txtid;
    // End of variables declaration//GEN-END:variables

    class hora implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            Calendar now = Calendar.getInstance();
            jLHora.setText(new SimpleDateFormat("HH:mm:ss").format(new Date(System.currentTimeMillis())));

        }
    }
}
