package rentalconsole;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import java.awt.Image;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class KonfirmBayar extends javax.swing.JFrame {

   private double totalTagihan; 

    // --- TAMBAHKAN KODE INI JIKA BELUM ADA (Constructor Kosong) ---
    public KonfirmBayar() {
        initComponents();
    }
    // -------------------------------------------------------------

    // Constructor Utama (Yang menerima harga)
    public KonfirmBayar(double totalTagihan) {
        initComponents(); // Jangan dihapus
        this.totalTagihan = totalTagihan;
        
        // Logika lainnya...
        tampilkanQR();
    }
    
    // Method Logic QR
    private void tampilkanQR() {
        String dataQR = "https://link.dana.id/minta?amount=" + (int)totalTagihan;
        
        java.awt.image.BufferedImage qrImage = generateQR(dataQR, 200, 200);

        if (qrImage != null) {
            java.awt.Image dimg = qrImage.getScaledInstance(
                qrLabel.getWidth(),
                qrLabel.getHeight(),
                java.awt.Image.SCALE_SMOOTH
            );
            qrLabel.setIcon(new javax.swing.ImageIcon(dimg));
        }
    }
    
    // Method Helper Library QR
    private java.awt.image.BufferedImage generateQR(String text, int width, int height) {
        com.google.zxing.qrcode.QRCodeWriter qrWriter = new com.google.zxing.qrcode.QRCodeWriter();
        try {
            com.google.zxing.common.BitMatrix matrix = qrWriter.encode(text, com.google.zxing.BarcodeFormat.QR_CODE, width, height);
            return com.google.zxing.client.j2se.MatrixToImageWriter.toBufferedImage(matrix);
        } catch (com.google.zxing.WriterException e) {
            e.printStackTrace();
            return null;
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        qrLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        qrLabel.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        qrLabel.setText("jLabel1");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(qrLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 308, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(137, 137, 137)
                .addComponent(qrLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(161, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new KonfirmBayar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel qrLabel;
    // End of variables declaration//GEN-END:variables
}
