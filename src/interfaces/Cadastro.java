
package interfaces;
import Connection.ConectarBd;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.MessageFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JTable;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.sql.*;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import net.proteanit.sql.DbUtils; 
/**
 *
 * @author Richard
 */
public class Cadastro extends javax.swing.JFrame {
    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    String filename ;
   
   
    /**
     * Creates new form Cadastro
     */
    public Cadastro() {
        initComponents();
        conexao = ConectarBd.conectabd();
            
    }
private void adicionar() {
        System.out.println(filename);
        String sql = "insert into aluno (nome,endereco,bairro,cidade,uf,cep,fone,celular,estatus,email,sexo,dtaniversario,pagamento,senha,foto) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            pst = conexao.prepareStatement(sql);
            
            pst.setString(1, txtNome.getText());
            pst.setString(2,txtEnde.getText());
            pst.setString(3,txtBairro.getText());
            pst.setString(4, txtCidade.getText());
            pst.setString(5, coUf.getSelectedItem().toString());
            pst.setString(6, txtCep.getText());
            pst.setString(7, txtFone.getText());
            pst.setString(8, txtCelular.getText());
            pst.setString(9, coSt.getSelectedItem().toString());
            pst.setString(10, txtEmail.getText());
            pst.setString(11, coSexo.getSelectedItem().toString());
            pst.setString(12, txtData.getText());
            pst.setString(13, txtVencimento.getText());
            pst.setString(14, txtSenha.getText());
            pst.setString(15,filename);
            int adicionar = pst.executeUpdate();
            if (adicionar > 0) {
                //  System.out.println("adicionado");
                JOptionPane.showMessageDialog(null, "Adicionado com Sucesso!");
                txtNome.setText(null);
                txtEnde.setText(null);
                txtBairro.setText(null);
                txtCidade.setText(null);
                txtCep.setText(null);
                txtFone.setText(null);
                txtCelular.setText(null);
                txtEmail.setText(null);
                txtData.setText(null);
                txtVencimento.setText(null);
                txtSenha.setText(null);

            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    private void consultar(){
        String sql= "select * from aluno where id_al=? or nome like ? ";
        try {
          pst = conexao.prepareStatement(sql);
          pst.setString(1, txtId.getText());
          pst.setString(2, txtNome.getText());
          rs = pst.executeQuery();
            if (rs.next()) {
            txtId.setText(rs.getString(1));
            txtNome.setText(rs.getString(2));
            txtEnde.setText(rs.getString(3));
            txtBairro.setText(rs.getString(4));
            txtCidade.setText(rs.getString(5));
            coUf.setSelectedItem(rs.getString(6));
            txtCep.setText(rs.getString(7));
            txtFone.setText(rs.getString(8));
            txtCelular.setText(rs.getString(9));
            coSt.setSelectedItem(rs.getString(10));
            txtEmail.setText(rs.getString(11));
            coSexo.setSelectedItem(rs.getString(12));
            txtData.setText(rs.getString(13));
            txtVencimento.setText(rs.getString(14));
            txtSenha.setText(rs.getString(15));
            Image img = Toolkit.getDefaultToolkit().createImage(rs.getString(17));
            ImageIcon imageIcon = new ImageIcon(img);
            jLImagen.setIcon(new ImageIcon(imageIcon.getImage().getScaledInstance(jLImagen.getWidth(), jLImagen.getHeight(), Image.SCALE_DEFAULT)));
                       
            
            } else {
                JOptionPane.showMessageDialog(null, "não achei");
            txtId.setText(null);
            txtNome.setText(null);
            txtEnde.setText(null);
            txtBairro.setText(null);
            txtCidade.setText(null);
            txtCep.setText(null);
            txtFone.setText(null);
            txtCelular.setText(null);
            txtEmail.setText(null);
            txtData.setText(null);
            txtVencimento.setText(null);
            txtSenha.setText(null);
            }
          
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    private void alterar(){
         System.out.println(filename);
        String sql ="update aluno set nome=?,endereco=?,bairro=?,cidade=?,uf=?,cep=?,fone=?,celular=?,estatus=?,email=?,sexo=?,dtaniversario=?,pagamento=?,senha=?,foto=? where id_al=? ";
        try {
            pst=conexao.prepareStatement(sql);
            pst.setString(1,txtNome.getText());
            pst.setString(2,txtEnde.getText());
            pst.setString(3,txtBairro.getText());
            pst.setString(4,txtCidade.getText());
            pst.setString(5,coUf.getSelectedItem().toString());
            pst.setString(6,txtCep.getText());
            pst.setString(7,txtFone.getText());
            pst.setString(8,txtCelular.getText());
            pst.setString(9,coSt.getSelectedItem().toString());
            pst.setString(10,txtEmail.getText());
            pst.setString(11,coSexo.getSelectedItem().toString());
            pst.setString(12,txtData.getText());
            pst.setString(13,txtVencimento.getText());
            pst.setString(14,txtSenha.getText());
            pst.setString(15,filename);
            pst.setString(16,txtId.getText());
              int adicionar = pst.executeUpdate();
            if (adicionar > 0) {
                
                JOptionPane.showMessageDialog(null, "Alterado com Sucesso!");
                txtNome.setText(null);
                txtEnde.setText(null);
                txtBairro.setText(null);
                txtCidade.setText(null);
                txtCep.setText(null);
                txtFone.setText(null);
                txtCelular.setText(null);
                txtEmail.setText(null);
                txtData.setText(null);
                txtVencimento.setText(null);
                txtSenha.setText(null);

            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    private void remover(){
        
        int confirma =JOptionPane.showConfirmDialog(null,"Tem certeza que deseja excluir");
        if(confirma==JOptionPane.YES_OPTION){
            String sql="delete from aluno where id_al=?";
            try {
               pst=conexao.prepareStatement(sql);
               pst.setString(1,txtId.getText());
               int apagado = pst.executeUpdate();
               if(apagado>0){
                   JOptionPane.showMessageDialog(null,"Excluido com sucesso");
               }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Aluno vinculado a outra tabela");
            }
        }
    }
    private void pesquisa(){
        String sql = "select id_al as Id,nome as aluno,endereco,bairro,cidade,uf,cep,fone,celular,estatus as situação,email,"
                + "sexo,dtaniversario as Aniversario,pagamento as vencimento,senha,dtcadastro,foto from aluno where nome like ?"; 
        try {
            pst=conexao.prepareStatement(sql);
            pst.setString(1,jConn.getText() + "%");
            rs=pst.executeQuery();
           // biblioteca rs2xml.jar para preencher
           jT2.setModel(DbUtils.resultSetToTableModel(rs));
                     
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    
    public void set_cap(){
        int setar = jT2.getSelectedRow();
            txtId.setText(jT2.getModel().getValueAt(setar, 0).toString());
            txtNome.setText(jT2.getModel().getValueAt(setar, 1).toString());
            txtEnde.setText(jT2.getModel().getValueAt(setar, 2).toString());
            txtBairro.setText(jT2.getModel().getValueAt(setar, 3).toString());
            txtCidade.setText(jT2.getModel().getValueAt(setar, 4).toString());
            coUf.setSelectedItem(jT2.getModel().getValueAt(setar, 5).toString());
            txtCep.setText(jT2.getModel().getValueAt(setar, 6).toString());
            txtFone.setText(jT2.getModel().getValueAt(setar, 7).toString());
            txtCelular.setText(jT2.getModel().getValueAt(setar, 8).toString());
            coSt.setSelectedItem(jT2.getModel().getValueAt(setar, 9).toString());
            txtEmail.setText(jT2.getModel().getValueAt(setar, 10).toString());
            coSexo.setSelectedItem(jT2.getModel().getValueAt(setar, 11).toString());
            txtData.setText(jT2.getModel().getValueAt(setar, 12).toString());
            txtVencimento.setText(jT2.getModel().getValueAt(setar, 13).toString());
            txtSenha.setText(jT2.getModel().getValueAt(setar, 14).toString());
            Image img = Toolkit.getDefaultToolkit().createImage(jT2.getModel().getValueAt(setar, 16).toString());
            ImageIcon imageIcon = new ImageIcon(img);
            jLImagen.setIcon(new ImageIcon(imageIcon.getImage().getScaledInstance(jLImagen.getWidth(), jLImagen.getHeight(), Image.SCALE_DEFAULT)));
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
        jLabel3 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtData = new javax.swing.JFormattedTextField();
        txtEnde = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        coSt = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        jT2 = new javax.swing.JTable();
        txtBairro = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtCidade = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        coUf = new javax.swing.JComboBox<>();
        txtCep = new javax.swing.JFormattedTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtFone = new javax.swing.JFormattedTextField();
        jLabel12 = new javax.swing.JLabel();
        txtCelular = new javax.swing.JFormattedTextField();
        jLabel13 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        coSexo = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        txtVencimento = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtSenha = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jSalvar = new javax.swing.JButton();
        Baplicar = new javax.swing.JButton();
        jExcluir = new javax.swing.JButton();
        jConsultar = new javax.swing.JButton();
        jLImagen = new javax.swing.JLabel();
        jEditarC = new javax.swing.JButton();
        txtId = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jConn = new javax.swing.JTextField();
        Fundo = new javax.swing.JLabel();
        jTextFieldpath = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Cadastro de Alunos");
        setUndecorated(true);
        setResizable(false);

        jPanel1.setLayout(null);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("*Nome");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(30, 80, 40, 14);

        txtNome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNomeActionPerformed(evt);
            }
        });
        jPanel1.add(txtNome);
        txtNome.setBounds(30, 100, 410, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Data de Nascimento");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(450, 80, 113, 14);

        try {
            txtData.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("     ##/ ## /####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        jPanel1.add(txtData);
        txtData.setBounds(450, 100, 100, 30);
        jPanel1.add(txtEnde);
        txtEnde.setBounds(30, 160, 410, 32);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Endereço");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(30, 140, 52, 14);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Status");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(450, 140, 37, 14);

        coSt.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        coSt.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione", "Ativo", "Inativo" }));
        jPanel1.add(coSt);
        coSt.setBounds(450, 160, 90, 20);

        jT2.setModel(new javax.swing.table.DefaultTableModel(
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
        jT2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jT2MouseClicked(evt);
            }
        });
        jT2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jT2KeyReleased(evt);
            }
        });
        jScrollPane2.setViewportView(jT2);

        jPanel1.add(jScrollPane2);
        jScrollPane2.setBounds(20, 540, 1070, 140);
        jPanel1.add(txtBairro);
        txtBairro.setBounds(30, 220, 410, 30);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Bairro");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(30, 200, 34, 14);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Cidade");
        jPanel1.add(jLabel8);
        jLabel8.setBounds(30, 250, 38, 14);
        jPanel1.add(txtCidade);
        txtCidade.setBounds(30, 270, 282, 30);

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Uf");
        jPanel1.add(jLabel9);
        jLabel9.setBounds(320, 250, 20, 14);

        coUf.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        coUf.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione", "AC\t", "AL\t", "AP\t", "AM\t", "BA\t", "CE\t", "DF\t", "ES\t", "GO\t", "MA\t", "MT\t", "MS\t", "MG\t", "PA\t", "PB\t", "PR\t", "PE\t", "PI\t", "RJ\t", "RN\t", "RS\t", "RO\t", "RR\t", "SC\t", "SP\t", "SE\t", "TO" }));
        jPanel1.add(coUf);
        coUf.setBounds(320, 270, 90, 20);

        try {
            txtCep.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("  #####-###")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        txtCep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCepActionPerformed(evt);
            }
        });
        jPanel1.add(txtCep);
        txtCep.setBounds(30, 330, 85, 29);

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Cep");
        jPanel1.add(jLabel10);
        jLabel10.setBounds(30, 310, 21, 14);

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Fone");
        jPanel1.add(jLabel11);
        jLabel11.setBounds(130, 310, 27, 14);

        try {
            txtFone.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter(" ( ## ) #### - ####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        jPanel1.add(txtFone);
        txtFone.setBounds(130, 330, 110, 30);

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("*Celular");
        jPanel1.add(jLabel12);
        jLabel12.setBounds(250, 310, 50, 14);

        try {
            txtCelular.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter(" ( ## )9#### - ####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        jPanel1.add(txtCelular);
        txtCelular.setBounds(250, 330, 120, 30);

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Email");
        jPanel1.add(jLabel13);
        jLabel13.setBounds(30, 370, 30, 14);

        txtEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailActionPerformed(evt);
            }
        });
        jPanel1.add(txtEmail);
        txtEmail.setBounds(30, 390, 285, 30);

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("*Sexo");
        jPanel1.add(jLabel14);
        jLabel14.setBounds(330, 370, 40, 14);

        coSexo.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        coSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione", "M", "F" }));
        coSexo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                coSexoActionPerformed(evt);
            }
        });
        jPanel1.add(coSexo);
        coSexo.setBounds(330, 390, 90, 20);

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Vencimento");
        jPanel1.add(jLabel15);
        jLabel15.setBounds(30, 430, 67, 14);
        jPanel1.add(txtVencimento);
        txtVencimento.setBounds(30, 450, 60, 30);

        jLabel16.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Senha de Acesso");
        jPanel1.add(jLabel16);
        jLabel16.setBounds(120, 430, 95, 14);

        txtSenha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSenhaActionPerformed(evt);
            }
        });
        jPanel1.add(txtSenha);
        txtSenha.setBounds(120, 450, 103, 30);

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jButton2.setText("Sair");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(20, 700, 90, 30);

        jSalvar.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jSalvar.setText("Salvar");
        jSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jSalvarActionPerformed(evt);
            }
        });
        jPanel1.add(jSalvar);
        jSalvar.setBounds(130, 700, 90, 30);

        Baplicar.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        Baplicar.setText("Aplicar");
        Baplicar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BaplicarActionPerformed(evt);
            }
        });
        jPanel1.add(Baplicar);
        Baplicar.setBounds(670, 390, 138, 35);

        jExcluir.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jExcluir.setText("Excluir");
        jExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jExcluirActionPerformed(evt);
            }
        });
        jPanel1.add(jExcluir);
        jExcluir.setBounds(460, 700, 90, 30);

        jConsultar.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jConsultar.setText("Consulta");
        jConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jConsultarActionPerformed(evt);
            }
        });
        jPanel1.add(jConsultar);
        jConsultar.setBounds(350, 700, 90, 30);

        jLImagen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/sem-imagem.jpg"))); // NOI18N
        jPanel1.add(jLImagen);
        jLImagen.setBounds(590, 70, 309, 312);

        jEditarC.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jEditarC.setText("Editar");
        jEditarC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jEditarCActionPerformed(evt);
            }
        });
        jPanel1.add(jEditarC);
        jEditarC.setBounds(240, 700, 90, 30);

        txtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdActionPerformed(evt);
            }
        });
        jPanel1.add(txtId);
        txtId.setBounds(30, 40, 60, 30);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Id");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(30, 24, 12, 20);

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/icon/search.png"))); // NOI18N
        jPanel1.add(jButton1);
        jButton1.setBounds(950, 480, 57, 30);

        jConn.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jConnKeyReleased(evt);
            }
        });
        jPanel1.add(jConn);
        jConn.setBounds(520, 480, 420, 30);

        Fundo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/35141-O02IY5 - Cópia.jpg"))); // NOI18N
        jPanel1.add(Fundo);
        Fundo.setBounds(0, 0, 1120, 770);
        jPanel1.add(jTextFieldpath);
        jTextFieldpath.setBounds(860, 350, 160, 20);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 765, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeActionPerformed

    private void txtCepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCepActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCepActionPerformed

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEmailActionPerformed

    private void coSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_coSexoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_coSexoActionPerformed

    private void txtSenhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSenhaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSenhaActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        this.dispose();
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void BaplicarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BaplicarActionPerformed
        JFileChooser arquivo =  new JFileChooser();
        arquivo.setDialogTitle("Selecionar foto");
        arquivo.setFileSelectionMode(JFileChooser.FILES_ONLY);
        
        FileNameExtensionFilter filter = new FileNameExtensionFilter("imagem","png","jpg");
        arquivo.setFileFilter(filter);

        int opc = arquivo.showOpenDialog(this);
        if (opc == JFileChooser.APPROVE_OPTION){
            File file = new File("Caminho");
            file = arquivo.getSelectedFile();//recebe caminho
            filename = file.getAbsolutePath();
           // jTextFieldpath.setText(filename);
            ImageIcon imagem = new ImageIcon(arquivo.getSelectedFile().getPath());
            jLImagen.setIcon(new ImageIcon(imagem.getImage().getScaledInstance(jLImagen.getWidth(), jLImagen.getHeight(), Image.SCALE_DEFAULT)));
      
            URL url;
            try {
                BufferedImage image = null;
                image = ImageIO.read(file);
                ImageIO.write(image, "jpg",new File("C:\\foto\\"+file.getName()));
                filename = ("C:\\foto\\"+file.getName());
            } catch (MalformedURLException ex) {
                Logger.getLogger(Cadastro.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(Cadastro.class.getName()).log(Level.SEVERE, null, ex);
            }            
            // TODO add your handling code here:
    }//GEN-LAST:event_BaplicarActionPerformed
    }
    private void jSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jSalvarActionPerformed
    adicionar();
        // TODO add your handling code here:
    }//GEN-LAST:event_jSalvarActionPerformed

    private void jConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jConsultarActionPerformed
    consultar();
// TODO add your handling code here:
    }//GEN-LAST:event_jConsultarActionPerformed

    private void jEditarCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jEditarCActionPerformed
   alterar();
    }//GEN-LAST:event_jEditarCActionPerformed

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void jExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jExcluirActionPerformed
    remover();
    }//GEN-LAST:event_jExcluirActionPerformed

    private void jT2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jT2KeyReleased
        // TODO add your handling code here:
       
    }//GEN-LAST:event_jT2KeyReleased

    private void jConnKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jConnKeyReleased
        // TODO add your handling code here:
        pesquisa();
    }//GEN-LAST:event_jConnKeyReleased

    private void jT2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jT2MouseClicked
        // TODO add your handling code here:
        set_cap();
    }//GEN-LAST:event_jT2MouseClicked
    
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
            java.util.logging.Logger.getLogger(Cadastro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Cadastro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Cadastro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Cadastro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Cadastro().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Baplicar;
    private javax.swing.JLabel Fundo;
    private javax.swing.JComboBox<String> coSexo;
    private javax.swing.JComboBox<String> coSt;
    private javax.swing.JComboBox<String> coUf;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JTextField jConn;
    private javax.swing.JButton jConsultar;
    private javax.swing.JButton jEditarC;
    private javax.swing.JButton jExcluir;
    private javax.swing.JLabel jLImagen;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton jSalvar;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jT2;
    private javax.swing.JTextField jTextFieldpath;
    private javax.swing.JTextField txtBairro;
    private javax.swing.JFormattedTextField txtCelular;
    private javax.swing.JFormattedTextField txtCep;
    private javax.swing.JTextField txtCidade;
    private javax.swing.JFormattedTextField txtData;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtEnde;
    private javax.swing.JFormattedTextField txtFone;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtSenha;
    private javax.swing.JTextField txtVencimento;
    // End of variables declaration//GEN-END:variables
 private static class MessegeFormat {

        public MessegeFormat(String tabela) {
        }

        private MessegeFormat() {
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }

    private static class MessegeFormt {

        public MessegeFormt() {
        }
    }

    private static class JTableImprimir {

        private static void print(JTable.PrintMode printMode, MessageFormat messageFormat, MessageFormat messageFormat0) {
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }

        public JTableImprimir() {
        }
    }
}
