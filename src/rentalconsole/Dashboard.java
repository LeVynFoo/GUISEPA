package rentalconsole;
import rentalconsole.ConsoleStockDB;


public class Dashboard extends javax.swing.JFrame {
private int stokPs5Reg;
private int stokXboxReg;
private int stokNitendoReg;

private int stokPs5Vip;
private int stokXboxVip;
private int stokNitendoVip;
    private int idUser;
    // CONSTRUCTOR NORMAL
 public Dashboard() {
    initComponents();
    initStockFromDB();
    updateDashboardView();
}

public Dashboard(int idUser) {
    this.idUser = idUser;
    initComponents();
    initStockFromDB();
    updateDashboardView();
}
    // ===================== LOGIKA STOK ==============================
private void initStockFromDB() {
    // REGULER
    stokPs5Reg     = ConsoleStockDB.getSisaStok("PS5",  "REGULER");
    stokXboxReg    = ConsoleStockDB.getSisaStok("XBOX", "REGULER");
    stokNitendoReg = ConsoleStockDB.getSisaStok("NITENDO", "REGULER");

    // VIP
    stokPs5Vip     = ConsoleStockDB.getSisaStok("PS5",  "VIP");
    stokXboxVip    = ConsoleStockDB.getSisaStok("XBOX", "VIP");
    stokNitendoVip = ConsoleStockDB.getSisaStok("NITENDO", "VIP");
}



private void updateDashboardView() {

    // ====== REGULER ======

    // PS5 REGULER
    psregcount.setText(stokPs5Reg + " Unit");
    jLabel4.setText(stokPs5Reg > 0 ? "Tersedia" : "Habis");

    // XBOX REGULER
    xboxregcount.setText(stokXboxReg + " Unit");
    jLabel6.setText(stokXboxReg > 0 ? "Tersedia" : "Habis");

    // NITENDO REGULER
    nitregcount.setText(stokNitendoReg + " Unit");
    jLabel9.setText(stokNitendoReg > 0 ? "Tersedia" : "Habis");

    // ====== VIP ======

    // PS5 VIP
    psvipcount.setText(stokPs5Vip + " Unit");
    jLabel12.setText(stokPs5Vip > 0 ? "Tersedia" : "Habis");

    // XBOX VIP
    xboxvipcount.setText(stokXboxVip + " Unit");
    jLabel15.setText(stokXboxVip > 0 ? "Tersedia" : "Habis");

    // NITENDO VIP
    jLabel19.setText(stokNitendoVip + " Unit");
    nitvipreg.setText(stokNitendoVip > 0 ? "Tersedia" : "Habis");
}

   private void initActions() {

        // TOMBOL SEWA (gambar keranjang)
     SewaBtn.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        // Logika Baru: Buka form Sewa dan bawa ID User
        Dashboard.this.dispose(); // Tutup dashboard
            new Sewa(idUser).setVisible(true); // Buka Sewa dengan idUser
    }
});

        // TOMBOL KELUAR
        KeluarBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                // Tutup dashboard
                Dashboard.this.dispose();

                // Kembali ke login
                new TesLogin().setVisible(true);
            }
        });

   }
   

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        SewaBtn = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        KeluarBtn = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        XboxReg = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        xboxregcount = new javax.swing.JLabel();
        NitReg = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        nitregcount = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        NitV = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        nitvipreg = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        XboxV = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        xboxvipcount = new javax.swing.JLabel();
        psV = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        psvipcount = new javax.swing.JLabel();
        psreg = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        psregcount = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        SewaBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/rentalconsole/BG/mingcute_basket-line.png"))); // NOI18N
        jPanel3.add(SewaBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 10, -1, -1));

        jLabel23.setFont(new java.awt.Font("Montserrat", 1, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Selamat Datang :)");
        jPanel3.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 90, -1, -1));

        KeluarBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/rentalconsole/BG/mingcute_exit-fill.png"))); // NOI18N
        jPanel3.add(KeluarBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel22.setFont(new java.awt.Font("Montserrat", 1, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/rentalconsole/BG/Group 7.png"))); // NOI18N
        jLabel22.setText("Selamat Datang :)");
        jPanel3.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, -1));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 320, 200));

        jLabel2.setFont(new java.awt.Font("Montserrat", 0, 18)); // NOI18N
        jLabel2.setText("Reguler");

        jLabel21.setFont(new java.awt.Font("Montserrat", 0, 18)); // NOI18N
        jLabel21.setText("VIP");

        XboxReg.setBackground(new java.awt.Color(204, 204, 204));

        jLabel5.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel5.setText("Xbox");

        jLabel6.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel6.setText("Tersedia");

        xboxregcount.setFont(new java.awt.Font("Poppins", 1, 24)); // NOI18N
        xboxregcount.setText("0");

        javax.swing.GroupLayout XboxRegLayout = new javax.swing.GroupLayout(XboxReg);
        XboxReg.setLayout(XboxRegLayout);
        XboxRegLayout.setHorizontalGroup(
            XboxRegLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(XboxRegLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(XboxRegLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, XboxRegLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(xboxregcount)
                .addGap(36, 36, 36))
        );
        XboxRegLayout.setVerticalGroup(
            XboxRegLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(XboxRegLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(jLabel5)
                .addGap(11, 11, 11)
                .addComponent(xboxregcount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addContainerGap())
        );

        NitReg.setBackground(new java.awt.Color(204, 204, 204));

        jLabel9.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel9.setText("Tersedia");

        nitregcount.setFont(new java.awt.Font("Poppins", 1, 24)); // NOI18N
        nitregcount.setText("0");

        jLabel8.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel8.setText("Nitendo");

        javax.swing.GroupLayout NitRegLayout = new javax.swing.GroupLayout(NitReg);
        NitReg.setLayout(NitRegLayout);
        NitRegLayout.setHorizontalGroup(
            NitRegLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(NitRegLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(NitRegLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(jLabel8)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NitRegLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(nitregcount)
                .addGap(36, 36, 36))
        );
        NitRegLayout.setVerticalGroup(
            NitRegLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(NitRegLayout.createSequentialGroup()
                .addGap(2, 2, 2)
                .addComponent(jLabel8)
                .addGap(14, 14, 14)
                .addComponent(nitregcount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addContainerGap())
        );

        NitV.setBackground(new java.awt.Color(204, 204, 204));

        jLabel17.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel17.setText("Tersedia");

        nitvipreg.setFont(new java.awt.Font("Poppins", 1, 24)); // NOI18N
        nitvipreg.setText("0");

        jLabel19.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel19.setText("Nitendo");

        javax.swing.GroupLayout NitVLayout = new javax.swing.GroupLayout(NitV);
        NitV.setLayout(NitVLayout);
        NitVLayout.setHorizontalGroup(
            NitVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(NitVLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel17)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(NitVLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(jLabel19)
                .addContainerGap(13, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NitVLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(nitvipreg)
                .addGap(36, 36, 36))
        );
        NitVLayout.setVerticalGroup(
            NitVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(NitVLayout.createSequentialGroup()
                .addGap(2, 2, 2)
                .addComponent(jLabel19)
                .addGap(14, 14, 14)
                .addComponent(nitvipreg)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addComponent(jLabel17)
                .addContainerGap())
        );

        XboxV.setBackground(new java.awt.Color(204, 204, 204));

        jLabel14.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel14.setText("Xbox");

        jLabel15.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel15.setText("Tersedia");

        xboxvipcount.setFont(new java.awt.Font("Poppins", 1, 24)); // NOI18N
        xboxvipcount.setText("0");

        javax.swing.GroupLayout XboxVLayout = new javax.swing.GroupLayout(XboxV);
        XboxV.setLayout(XboxVLayout);
        XboxVLayout.setHorizontalGroup(
            XboxVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(XboxVLayout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addComponent(jLabel15)
                .addContainerGap(12, Short.MAX_VALUE))
            .addGroup(XboxVLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel14)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, XboxVLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(xboxvipcount)
                .addGap(36, 36, 36))
        );
        XboxVLayout.setVerticalGroup(
            XboxVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(XboxVLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(jLabel14)
                .addGap(11, 11, 11)
                .addComponent(xboxvipcount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addComponent(jLabel15)
                .addContainerGap())
        );

        psV.setBackground(new java.awt.Color(204, 204, 204));

        jLabel11.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel11.setText("PS5");

        jLabel12.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel12.setText("Tersedia");

        psvipcount.setFont(new java.awt.Font("Poppins", 1, 24)); // NOI18N
        psvipcount.setText("0");

        javax.swing.GroupLayout psVLayout = new javax.swing.GroupLayout(psV);
        psV.setLayout(psVLayout);
        psVLayout.setHorizontalGroup(
            psVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(psVLayout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addContainerGap(12, Short.MAX_VALUE))
            .addGroup(psVLayout.createSequentialGroup()
                .addGroup(psVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(psVLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(psvipcount, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, psVLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel11)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        psVLayout.setVerticalGroup(
            psVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(psVLayout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(jLabel11)
                .addGap(9, 9, 9)
                .addComponent(psvipcount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addContainerGap())
        );

        psreg.setBackground(new java.awt.Color(204, 204, 204));

        jLabel13.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel13.setText("PS5");

        jLabel4.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel4.setText("Tersedia");

        psregcount.setFont(new java.awt.Font("Poppins", 1, 24)); // NOI18N
        psregcount.setText("0");

        javax.swing.GroupLayout psregLayout = new javax.swing.GroupLayout(psreg);
        psreg.setLayout(psregLayout);
        psregLayout.setHorizontalGroup(
            psregLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(psregLayout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addContainerGap(12, Short.MAX_VALUE))
            .addGroup(psregLayout.createSequentialGroup()
                .addGroup(psregLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(psregLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(psregcount, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, psregLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel13)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        psregLayout.setVerticalGroup(
            psregLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(psregLayout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(jLabel13)
                .addGap(9, 9, 9)
                .addComponent(psregcount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel21))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(psreg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(psV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(XboxV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(XboxReg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(NitV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(NitReg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(22, 22, 22))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(XboxReg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(NitReg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(psreg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(psV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(XboxV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NitV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(156, 156, 156))
        );

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 320, 370));

        pack();
    }// </editor-fold>//GEN-END:initComponents
public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel KeluarBtn;
    private javax.swing.JPanel NitReg;
    private javax.swing.JPanel NitV;
    private javax.swing.JLabel SewaBtn;
    private javax.swing.JPanel XboxReg;
    private javax.swing.JPanel XboxV;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel nitregcount;
    private javax.swing.JLabel nitvipreg;
    private javax.swing.JPanel psV;
    private javax.swing.JPanel psreg;
    private javax.swing.JLabel psregcount;
    private javax.swing.JLabel psvipcount;
    private javax.swing.JLabel xboxregcount;
    private javax.swing.JLabel xboxvipcount;
    // End of variables declaration//GEN-END:variables
}