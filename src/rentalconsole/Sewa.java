package rentalconsole;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import java.util.Date;
import javax.swing.JOptionPane;
public class Sewa extends javax.swing.JFrame {
    
    private Connection con; 
    private int idPenyewa;
    private int idAdmin;
    private int idKonsol;
    private int idUser;

    public Sewa(int idUser) { // Constructor utama
        initComponents();
        this.idUser = idUser;
        initCustom();
    }
    
    public Sewa() { initComponents(); } // Constructor default

    private void initCustom() {
        setLocationRelativeTo(null);
        // Pastikan Item ComboBox Kelas tersedia
        // "REGULER" dan "VIP" harus SAMA PERSIS tulisannya dengan ENUM di database
        if (PilihKelas.getItemCount() == 0) {
           PilihKelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Kelas", "REGULER", "VIP" }));
        }
        pesanbtn.addActionListener(evt -> prosesPesan());
    }

 private void prosesPesan() {
    String konsol = PilihKonsol.getSelectedItem().toString(); // PS5 / XBOX / NITENDO
    String kelas  = PilihKelas.getSelectedItem().toString();  // REGULER / VIP
    String durasiStr = Durasi.getSelectedItem().toString();
    java.util.Date tanggal = PilihTanggal.getDate();

    if (konsol.equals("Jenis Konsol") || kelas.equals("Pilih Kelas") ||
        durasiStr.equals("Durasi") || tanggal == null) {
        JOptionPane.showMessageDialog(this, "Data pesanan belum lengkap!");
        return;
    }

    int durasiJam = Integer.parseInt(durasiStr);

    if (simpanSewa(konsol, kelas, tanggal, durasiJam)) {
        // Kurangi stok 1 unit
        if (!ConsoleStockDB.kurangiStok(konsol, kelas, 1)) {
            JOptionPane.showMessageDialog(this, "Warning: stok tidak berhasil dikurangi!");
        }

        // Tutup form dan buka KonfirmBayar atau Dashboard
        new KonfirmBayar().setVisible(true);
        this.dispose();
    }
}

private boolean simpanSewa(String jenisKonsol, String kategori,
                           java.util.Date tgl, int durasiJam) {

    String sql = "INSERT INTO sewa (id_penyewa, id_admin, id_konsol, tanggal_sewa, durasi_jam) "
               + "VALUES (?, ?, ?, ?, ?)";

    try {
        if (con == null || con.isClosed()) {
            con = ConnectorDB.configDB();
        }

        Integer idKonsol = ConsoleStockDB.getIdKonsol(jenisKonsol, kategori);
        if (idKonsol == null) {
            JOptionPane.showMessageDialog(this, "Konsol tidak ditemukan di database!");
            return false;
        }

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idPenyewa);   // isi dari sesi login
        ps.setInt(2, idAdmin);     // isi dari sesi login admin
        ps.setInt(3, idKonsol);
        ps.setTimestamp(4, new java.sql.Timestamp(tgl.getTime()));
        ps.setInt(5, durasiJam);

        ps.executeUpdate();
        return true;

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error Sewa: " + e.getMessage());
        return false;
    }
}
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        evaluatorEllipse2D1 = new org.jdesktop.swing.animation.timing.evaluators.EvaluatorEllipse2D();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        PilihKonsol = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Durasi = new javax.swing.JComboBox<>();
        PilihTanggal = new com.toedter.calendar.JDateChooser();
        PilihKelas = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        pesanbtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jLabel1.setText("Jenis Konsol");

        PilihKonsol.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        PilihKonsol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Jenis Konsol", "PS5", "XBOX", "NITENDO" }));

        jLabel2.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jLabel2.setText("Tanggal");

        jLabel3.setFont(new java.awt.Font("Poppins", 0, 18)); // NOI18N
        jLabel3.setText("Durasi");

        Durasi.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        Durasi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5" }));

        PilihKelas.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        PilihKelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Kelas anda", "Reguler", "VIP" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1)
                    .addComponent(PilihKonsol, 0, 227, Short.MAX_VALUE)
                    .addComponent(jLabel3)
                    .addComponent(Durasi, 0, 227, Short.MAX_VALUE)
                    .addComponent(PilihTanggal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PilihKelas, 0, 227, Short.MAX_VALUE))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PilihKonsol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(2, 2, 2)
                .addComponent(PilihTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Durasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PilihKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Poppins", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("SEVA STATION THE BEST");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        jLabel22.setFont(new java.awt.Font("Montserrat", 1, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/rentalconsole/BG/Group 7.png"))); // NOI18N
        jLabel22.setText("Selamat Datang :)");
        jPanel2.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 6, 320, -1));

        pesanbtn.setBackground(new java.awt.Color(116, 183, 241));
        pesanbtn.setFont(new java.awt.Font("Poppins", 1, 24)); // NOI18N
        pesanbtn.setForeground(new java.awt.Color(255, 255, 255));
        pesanbtn.setText("Pesan");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(104, 104, 104)
                        .addComponent(pesanbtn)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(pesanbtn)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TesLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> Durasi;
    private javax.swing.JComboBox<String> PilihKelas;
    private javax.swing.JComboBox<String> PilihKonsol;
    private com.toedter.calendar.JDateChooser PilihTanggal;
    private org.jdesktop.swing.animation.timing.evaluators.EvaluatorEllipse2D evaluatorEllipse2D1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton pesanbtn;
    // End of variables declaration//GEN-END:variables
}
