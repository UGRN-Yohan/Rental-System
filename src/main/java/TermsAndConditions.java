
public class TermsAndConditions extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TermsAndConditions.class.getName());

    public TermsAndConditions() {
        initComponents();
        TCScroll.getVerticalScrollBar().setUnitIncrement(13);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        TCScroll = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(425, 300));

        jPanel1.setBackground(new java.awt.Color(79, 146, 143));
        jPanel1.setForeground(new java.awt.Color(79, 146, 143));
        jPanel1.setPreferredSize(new java.awt.Dimension(425, 300));

        TCScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel2.setPreferredSize(new java.awt.Dimension(425, 900));

        jLabel1.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        jLabel1.setText("JeaDyan Residences: Terms And Conditions");

        jLabel2.setText("<html>      <b>1. Booking and Reservations</b>     <ul>         <li>One valid ID and a reservation fee are required to secure <br> a unit.</li>         <li>Bookings are only confirmed once the system issues a  <br>digital confirmation receipt.</li>     </ul>      <b>2. Payment Terms</b>     <ul>         <li>Billing is issued on a prepaid basis. Tenants will receive <br> their monthly bill every 5th of the month, covering <br> the upcoming occupancy period.</li>         <li>The due date for payment is on the 19th day of the same <br> month, or fourteen (14) days after the billing date,  <br>whichever applies.</li>         <li>Accepted payment methods include bank transfers,  <br>credit/debit cards, and integrated e-wallets.</li>         <li>Late payments will incur a 5% weekly surcharge based on <br> the outstanding balance.</li>         <li>For new tenants, prorated charges will apply only to the <br> initial days of occupancy, depending on the  <br>move-in date. Succeeding months will follow  <br>the standard prepaid billing cycle.</li>     </ul>      <b>3. Use of Property</b>     <ul>         <li>Units are for residential purposes only. Commercial  <br>activities are prohibited.</li>     \n<li>Visitors are allowed, but must be accompanied to sign<br> on the lobby's\n visitor form by the occupant and are <br> only allowed to stay one  day and one night.</li>     <li>The number of occupants must not exceed the maximum <br> capacity specified for the room type.</li>       <li>Sub-leasing the unit to third parties is strictly forbidden.</li>     </ul>      <b>4. Maintenance and Damages</b>     <ul>         <li>Tenants are responsible for maintaining the cleanliness <br> of the unit.</li>         <li>Any damages to the property or provided furniture beyond <br> \"normal wear and tear\" will be charged based <br>on the damage.</li>     </ul>      <b>5. Security and Conduct</b>     <ul>         <li>Tenants must adhere to the condominium association’s  <br>house rules regarding noise, trash disposal, and use of  <br>common areas (pool, gym, etc.).</li>         <li>Management reserves the right to terminate the lease for <br> illegal activities or repeated violations of conduct.</li>     </ul>      <b>6. Data Privacy</b>     <ul>         <li>By using this system, you agree that your personal data  <br>(name, contact info, and payment history) will be stored <br> securely for rental management purposes.</li>     </ul>  </html>");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(jLabel1)))
                .addContainerGap(51, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        TCScroll.setViewportView(jPanel2);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TCScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TCScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 288, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    public static void main(String args[]) {

        com.formdev.flatlaf.FlatLightLaf.setup();
        
        java.awt.Color myTeal = new java.awt.Color(79, 146, 143);
        javax.swing.UIManager.put("ScrollBar.track", myTeal);
        javax.swing.UIManager.put("ScrollBar.thumb", java.awt.Color.WHITE);
        
        java.awt.EventQueue.invokeLater(() -> {
        new TermsAndConditions().setVisible(true);
        });

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane TCScroll;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
