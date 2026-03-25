
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTabbedPane;
import javax.swing.UIManager;

public class newMain extends javax.swing.JFrame {
    
    public newMain() {
        
        initComponents();
        
        this.setLocationRelativeTo(null);//To make sure that this project will pop up in the midde of the screen
        
        //To set the scroll speed for each Scroll Panels
        ScrollPanelHome.getVerticalScrollBar().setUnitIncrement(13);//You can update the numbers here however much you like and try to scroll on each Scroll Panels
        ScrollPanelUnits.getVerticalScrollBar().setUnitIncrement(18);
        ScrollPanelGuides.getVerticalScrollBar().setUnitIncrement(15);
        ScrollPanelAboutUs.getVerticalScrollBar().setUnitIncrement(13);
        
        //To customize the background colors of the Tabbed Panels for Jeadyan Main Dashboard
        for (int i = 0; i < JeadyanTabbedUI.getTabCount(); i++) {
            applyCustomTabStyle(JeadyanTabbedUI, i);
        }/*The reason why it is looping is kase it is applying the changes in each tabs. Like in Tab(0)
        or Home Tab, it changes it sa values below, then it goes to Tab(1) or Units Tab, changes that again,
        then goes to Tab(2) or guides tab, etc*/
        this.getContentPane().setBackground(new java.awt.Color(79, 146, 143));
        this.getContentPane().setBackground(new java.awt.Color(79, 146, 143)); //You can change the colors codes here if you want to see what happens
        
        //This one is to customize yung Title bar (Yung merong minimize, exit or X button sa taas) Eh kaso di nag wowork taena, triny ko na lahat AAAAA
        this.getRootPane().putClientProperty("FlatLaf.titleBarBackground", new java.awt.Color(39, 96, 93));
        this.getRootPane().putClientProperty("FlatLaf.titleBarForeground", java.awt.Color.WHITE);
        this.getRootPane().putClientProperty("FlatLaf.titleBarShowIcon", false);

    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LogInButton = new javax.swing.JLabel();
        MainLogo = new javax.swing.JLabel();
        JeadyanTabbedUI = new javax.swing.JTabbedPane();
        PanelHomeBG = new javax.swing.JPanel();
        ScrollPanelHome = new javax.swing.JScrollPane();
        SubPanelHome = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        PanelUnitsBG = new javax.swing.JPanel();
        ScrollPanelUnits = new javax.swing.JScrollPane();
        SubPanelUnits = new javax.swing.JPanel();
        StudioTextButton = new javax.swing.JLabel();
        DropDownStudio = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        OneBedroomTextButton = new javax.swing.JLabel();
        DropDownOneBedroom = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        TwoBedroomTextButton = new javax.swing.JLabel();
        DropDownTwoBedroom = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        ThreeBedroomTextButton = new javax.swing.JLabel();
        DropDownThreeBedroom = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        ViewApplicationForm = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        PanelGuidesBG = new javax.swing.JPanel();
        ScrollPanelGuides = new javax.swing.JScrollPane();
        SubPanelGuides = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel33 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel32 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        PanelAboutUsBG = new javax.swing.JPanel();
        ScrollPanelAboutUs = new javax.swing.JScrollPane();
        SubPanelAboutUs = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel57 = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        jLabel60 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        jLabel65 = new javax.swing.JLabel();
        jLabel66 = new javax.swing.JLabel();
        jLabel67 = new javax.swing.JLabel();
        jLabel68 = new javax.swing.JLabel();
        jLabel69 = new javax.swing.JLabel();
        jLabel70 = new javax.swing.JLabel();
        jLabel71 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel72 = new javax.swing.JLabel();
        PanelContactUsBG = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel74 = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        jLabel75 = new javax.swing.JLabel();
        jLabel76 = new javax.swing.JLabel();
        jLabel77 = new javax.swing.JLabel();
        jLabel78 = new javax.swing.JLabel();
        jLabel79 = new javax.swing.JLabel();
        jLabel80 = new javax.swing.JLabel();
        jLabel81 = new javax.swing.JLabel();
        jLabel82 = new javax.swing.JLabel();
        jLabel83 = new javax.swing.JLabel();
        jLabel84 = new javax.swing.JLabel();
        jLabel85 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(80, 141, 134));
        setPreferredSize(new java.awt.Dimension(935, 580));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        LogInButton.setFont(new java.awt.Font("Serif", 1, 16)); // NOI18N
        LogInButton.setForeground(new java.awt.Color(255, 255, 255));
        LogInButton.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LogInButton.setText("Log  In");
        LogInButton.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        LogInButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogInButtonMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                LogInButtonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                LogInButtonMouseExited(evt);
            }
        });
        getContentPane().add(LogInButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 30, 60, 40));

        MainLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Official  Logo.jpg"))); // NOI18N
        getContentPane().add(MainLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 150, 80));

        JeadyanTabbedUI.setBackground(new java.awt.Color(82, 145, 137));
        JeadyanTabbedUI.setForeground(new java.awt.Color(255, 255, 255));
        JeadyanTabbedUI.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        JeadyanTabbedUI.setFont(new java.awt.Font("Serif", 1, 12)); // NOI18N
        JeadyanTabbedUI.setMinimumSize(new java.awt.Dimension(1100, 155));
        JeadyanTabbedUI.setPreferredSize(new java.awt.Dimension(920, 500));

        PanelHomeBG.setBackground(new java.awt.Color(79, 146, 143));

        ScrollPanelHome.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        ScrollPanelHome.setPreferredSize(new java.awt.Dimension(920, 450));

        SubPanelHome.setMaximumSize(new java.awt.Dimension(0, 0));
        SubPanelHome.setMinimumSize(new java.awt.Dimension(0, 0));
        SubPanelHome.setPreferredSize(new java.awt.Dimension(920, 1230));

        jLabel4.setFont(new java.awt.Font("Serif", 0, 22)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(80, 83, 60));
        jLabel4.setText("Don't miss out on our limited-time offers!");

        jLabel5.setFont(new java.awt.Font("Serif", 1, 44)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(80, 83, 60));
        jLabel5.setText("<html>Check Out Our Latest<br>Promo</html>");

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/MainBG.jpg"))); // NOI18N

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Promo.jpg"))); // NOI18N

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/District.jpg"))); // NOI18N

        jPanel11.setBackground(new java.awt.Color(39, 96, 93));
        jPanel11.setPreferredSize(new java.awt.Dimension(585, 287));

        jLabel8.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("<html><center>\nJeaDyan Residence is located within the Philippines’ main business district.<br>\nNestled within the Makati Southwest Gateway, a special mixed-use zone,<br>\nFortis Residences serves as gateway to Makati City's commercial and<br>\nbusiness hubs.</center></html>");

        jLabel9.setFont(new java.awt.Font("Serif", 1, 30)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("<html><center>Your Gateway to Makati's<br>Premier Business District</center></html>");

        jLabel10.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/CustomButton1.jpg"))); // NOI18N
        jLabel10.setText("Log In To Start Your Journey!");
        jLabel10.setFocusable(false);
        jLabel10.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(111, 111, 111)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(160, 160, 160)
                        .addComponent(jLabel10)))
                .addContainerGap(97, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout SubPanelHomeLayout = new javax.swing.GroupLayout(SubPanelHome);
        SubPanelHome.setLayout(SubPanelHomeLayout);
        SubPanelHomeLayout.setHorizontalGroup(
            SubPanelHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SubPanelHomeLayout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(SubPanelHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(SubPanelHomeLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel4)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(131, 131, 131))
            .addGroup(SubPanelHomeLayout.createSequentialGroup()
                .addComponent(jLabel6)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, SubPanelHomeLayout.createSequentialGroup()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        SubPanelHomeLayout.setVerticalGroup(
            SubPanelHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SubPanelHomeLayout.createSequentialGroup()
                .addComponent(jLabel6)
                .addGroup(SubPanelHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(SubPanelHomeLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(SubPanelHomeLayout.createSequentialGroup()
                        .addGap(126, 126, 126)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel7))))
        );

        ScrollPanelHome.setViewportView(SubPanelHome);

        javax.swing.GroupLayout PanelHomeBGLayout = new javax.swing.GroupLayout(PanelHomeBG);
        PanelHomeBG.setLayout(PanelHomeBGLayout);
        PanelHomeBGLayout.setHorizontalGroup(
            PanelHomeBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPanelHome, javax.swing.GroupLayout.PREFERRED_SIZE, 920, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        PanelHomeBGLayout.setVerticalGroup(
            PanelHomeBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelHomeBGLayout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addComponent(ScrollPanelHome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        JeadyanTabbedUI.addTab("Home", PanelHomeBG);

        PanelUnitsBG.setBackground(new java.awt.Color(79, 146, 143));
        PanelUnitsBG.setPreferredSize(new java.awt.Dimension(920, 462));

        ScrollPanelUnits.setPreferredSize(new java.awt.Dimension(920, 455));

        SubPanelUnits.setPreferredSize(new java.awt.Dimension(985, 2250));

        StudioTextButton.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        StudioTextButton.setForeground(new java.awt.Color(80, 83, 60));
        StudioTextButton.setText("• STUDIO TYPE UNITS  >");

        DropDownStudio.setPreferredSize(new java.awt.Dimension(841, 420));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/StudioTypeUnits.jpg"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel2.setText("<html><br> <br> ₱20,989<br><br> 50 sqm<br><br> 24h Security, Fire Exit,<br>Sprinklers, Mailbox<br> <br> Metered Utilities,<br>Garbage Room<br> <br> Lobby, Elevators,<br>Perimeter Fence<br> <br> Open Lawn, Picnic<br>Grove<br> <br>Water Station, Parking<br>");

        jLabel11.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel11.setText("<html><b>Details:</b><br> <br> Price<br><br> Size<br><br> Safety & Essentials<br> <br><br> Utility Access<br> <br><br> Building Access<br> <br><br> Basic Amenities<br> <br><br> Add-ons Available<br>");

        javax.swing.GroupLayout DropDownStudioLayout = new javax.swing.GroupLayout(DropDownStudio);
        DropDownStudio.setLayout(DropDownStudioLayout);
        DropDownStudioLayout.setHorizontalGroup(
            DropDownStudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, DropDownStudioLayout.createSequentialGroup()
                .addContainerGap(169, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(jLabel1)
                .addContainerGap())
            .addGroup(DropDownStudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(DropDownStudioLayout.createSequentialGroup()
                    .addGap(29, 29, 29)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(665, Short.MAX_VALUE)))
        );
        DropDownStudioLayout.setVerticalGroup(
            DropDownStudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DropDownStudioLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(DropDownStudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(32, Short.MAX_VALUE))
            .addGroup(DropDownStudioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(DropDownStudioLayout.createSequentialGroup()
                    .addGap(27, 27, 27)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(28, Short.MAX_VALUE)))
        );

        OneBedroomTextButton.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        OneBedroomTextButton.setForeground(new java.awt.Color(80, 83, 60));
        OneBedroomTextButton.setText("• ONE BEDROOM UNITS  >");

        DropDownOneBedroom.setPreferredSize(new java.awt.Dimension(841, 420));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/1BedroomUnits.jpg"))); // NOI18N

        jLabel13.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel13.setText("<html><br> <br> ₱50,359<br><br> 91 sqm<br><br> 24h Security, Fire Exit,<br>Sprinklers, Mailbox<br> <br> Metered Utilities,<br>Garbage Room<br> <br> Lobby, Elevators,<br>Perimeter Fence<br> <br> Open Lawn, Picnic<br>Grove, Gym, <br>Basketball Court<br> <br>Water Station, Parking<br>");

        jLabel14.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel14.setText("<html><b>Details:</b><br> <br> Price<br><br> Size<br><br> Safety & Essentials<br> <br><br> Utility Access<br> <br><br> Building Access<br> <br><br> Basic Amenities<br><br> <br><br> Add-ons Available<br>");

        javax.swing.GroupLayout DropDownOneBedroomLayout = new javax.swing.GroupLayout(DropDownOneBedroom);
        DropDownOneBedroom.setLayout(DropDownOneBedroomLayout);
        DropDownOneBedroomLayout.setHorizontalGroup(
            DropDownOneBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, DropDownOneBedroomLayout.createSequentialGroup()
                .addContainerGap(173, Short.MAX_VALUE)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jLabel12)
                .addContainerGap())
            .addGroup(DropDownOneBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(DropDownOneBedroomLayout.createSequentialGroup()
                    .addGap(29, 29, 29)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(665, Short.MAX_VALUE)))
        );
        DropDownOneBedroomLayout.setVerticalGroup(
            DropDownOneBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DropDownOneBedroomLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(DropDownOneBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(13, Short.MAX_VALUE))
            .addGroup(DropDownOneBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(DropDownOneBedroomLayout.createSequentialGroup()
                    .addGap(27, 27, 27)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(28, Short.MAX_VALUE)))
        );

        TwoBedroomTextButton.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        TwoBedroomTextButton.setForeground(new java.awt.Color(80, 83, 60));
        TwoBedroomTextButton.setText("• TWO BEDROOM UNITS  >");

        DropDownTwoBedroom.setPreferredSize(new java.awt.Dimension(841, 520));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/2BedroomUnits.jpg"))); // NOI18N

        jLabel16.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel16.setText("<html><br> <br> ₱65,229<br><br> ~100 sqm<br><br> 24h Security, Fire Exit,<br>Sprinklers, Mailbox<br> <br> Metered Utilities, <br>Garbage Room, Phone <br> Line<br> <br> Lobby, Elevators,<br>Perimeter Fence<br> <br> Open Lawn, Picnic<br>Grove, Gym, <br>Basketball Court, Sky<br> Lounge<br> <br>Sky Deck Pool & <br>Shower <br><br>Water Station, Parking<br>");

        jLabel17.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel17.setText("<html><b>Details:</b><br> <br> Price<br><br> Size<br><br> Safety & Essentials<br> <br><br> Utility Access<br> <br> <br><br> Building Access<br> <br><br> Basic Amenities<br><br> <br> <br><br>Premium Features <br> <br> <br>  Add-ons Available<br>");

        javax.swing.GroupLayout DropDownTwoBedroomLayout = new javax.swing.GroupLayout(DropDownTwoBedroom);
        DropDownTwoBedroom.setLayout(DropDownTwoBedroomLayout);
        DropDownTwoBedroomLayout.setHorizontalGroup(
            DropDownTwoBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, DropDownTwoBedroomLayout.createSequentialGroup()
                .addContainerGap(177, Short.MAX_VALUE)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60)
                .addComponent(jLabel15)
                .addGap(28, 28, 28))
            .addGroup(DropDownTwoBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(DropDownTwoBedroomLayout.createSequentialGroup()
                    .addGap(29, 29, 29)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(665, Short.MAX_VALUE)))
        );
        DropDownTwoBedroomLayout.setVerticalGroup(
            DropDownTwoBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DropDownTwoBedroomLayout.createSequentialGroup()
                .addGroup(DropDownTwoBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(DropDownTwoBedroomLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(DropDownTwoBedroomLayout.createSequentialGroup()
                        .addGap(101, 101, 101)
                        .addComponent(jLabel15)))
                .addContainerGap(33, Short.MAX_VALUE))
            .addGroup(DropDownTwoBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(DropDownTwoBedroomLayout.createSequentialGroup()
                    .addGap(27, 27, 27)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(33, Short.MAX_VALUE)))
        );

        ThreeBedroomTextButton.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        ThreeBedroomTextButton.setForeground(new java.awt.Color(80, 83, 60));
        ThreeBedroomTextButton.setText("• THREE BEDROOM UNITS  >");

        DropDownThreeBedroom.setPreferredSize(new java.awt.Dimension(841, 520));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/3BedroomUnits.jpg"))); // NOI18N

        jLabel19.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel19.setText("<html><br> <br> ₱70,119<br><br> ~152.50 sqm<br><br> 24h Security, Fire Exit,<br>Sprinklers, Mailbox<br> <br> Metered Utilities, <br>Garbage Room, Phone <br> Line<br> <br> Lobby, Elevators,<br>Perimeter Fence<br> <br>All Basic + Sky<br> Promenade &<br> Landscaped Atriums<br> <br>  Sky Deck Pool, Shower,<br> & Private Deck Utility<br> Area <br><br>Water Station, Parking<br>");

        jLabel20.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel20.setText("<html><b>Details:</b><br> <br> Price<br><br> Size<br><br> Safety & Essentials<br> <br><br> Utility Access<br> <br> <br><br> Building Access<br> <br><br> Basic Amenities<br><br> <br> <br>Premium Features <br><br> <br> <br>  Add-ons Available<br>");

        javax.swing.GroupLayout DropDownThreeBedroomLayout = new javax.swing.GroupLayout(DropDownThreeBedroom);
        DropDownThreeBedroom.setLayout(DropDownThreeBedroomLayout);
        DropDownThreeBedroomLayout.setHorizontalGroup(
            DropDownThreeBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, DropDownThreeBedroomLayout.createSequentialGroup()
                .addContainerGap(173, Short.MAX_VALUE)
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57)
                .addComponent(jLabel18)
                .addGap(31, 31, 31))
            .addGroup(DropDownThreeBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(DropDownThreeBedroomLayout.createSequentialGroup()
                    .addGap(29, 29, 29)
                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(665, Short.MAX_VALUE)))
        );
        DropDownThreeBedroomLayout.setVerticalGroup(
            DropDownThreeBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DropDownThreeBedroomLayout.createSequentialGroup()
                .addGroup(DropDownThreeBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(DropDownThreeBedroomLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(DropDownThreeBedroomLayout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addComponent(jLabel18)))
                .addContainerGap(20, Short.MAX_VALUE))
            .addGroup(DropDownThreeBedroomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(DropDownThreeBedroomLayout.createSequentialGroup()
                    .addGap(27, 27, 27)
                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(20, Short.MAX_VALUE)))
        );

        jPanel1.setBackground(new java.awt.Color(39, 96, 93));

        ViewApplicationForm.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        ViewApplicationForm.setForeground(new java.awt.Color(255, 255, 255));
        ViewApplicationForm.setText("<html><u>Click Here To Fill Up Application Form ↓");
        ViewApplicationForm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ViewApplicationFormMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ViewApplicationFormMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ViewApplicationFormMouseExited(evt);
            }
        });

        jLabel22.setFont(new java.awt.Font("Serif", 1, 24)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Already Made  Up Your Mind?");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(132, 132, 132)
                .addComponent(jLabel22)
                .addGap(18, 18, 18)
                .addComponent(ViewApplicationForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(48, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(ViewApplicationForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(46, 46, 46))
        );

        javax.swing.GroupLayout SubPanelUnitsLayout = new javax.swing.GroupLayout(SubPanelUnits);
        SubPanelUnits.setLayout(SubPanelUnitsLayout);
        SubPanelUnitsLayout.setHorizontalGroup(
            SubPanelUnitsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SubPanelUnitsLayout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(SubPanelUnitsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(DropDownThreeBedroom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ThreeBedroomTextButton)
                    .addComponent(DropDownTwoBedroom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TwoBedroomTextButton)
                    .addComponent(DropDownOneBedroom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(OneBedroomTextButton)
                    .addComponent(StudioTextButton)
                    .addComponent(DropDownStudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(95, Short.MAX_VALUE))
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        SubPanelUnitsLayout.setVerticalGroup(
            SubPanelUnitsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SubPanelUnitsLayout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(StudioTextButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DropDownStudio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(OneBedroomTextButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DropDownOneBedroom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(TwoBedroomTextButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DropDownTwoBedroom, javax.swing.GroupLayout.PREFERRED_SIZE, 535, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(ThreeBedroomTextButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DropDownThreeBedroom, javax.swing.GroupLayout.PREFERRED_SIZE, 522, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        ScrollPanelUnits.setViewportView(SubPanelUnits);

        javax.swing.GroupLayout PanelUnitsBGLayout = new javax.swing.GroupLayout(PanelUnitsBG);
        PanelUnitsBG.setLayout(PanelUnitsBGLayout);
        PanelUnitsBGLayout.setHorizontalGroup(
            PanelUnitsBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelUnitsBGLayout.createSequentialGroup()
                .addComponent(ScrollPanelUnits, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        PanelUnitsBGLayout.setVerticalGroup(
            PanelUnitsBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelUnitsBGLayout.createSequentialGroup()
                .addGap(0, 10, Short.MAX_VALUE)
                .addComponent(ScrollPanelUnits, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        JeadyanTabbedUI.addTab("Units", PanelUnitsBG);

        PanelGuidesBG.setBackground(new java.awt.Color(79, 146, 143));

        ScrollPanelGuides.setPreferredSize(new java.awt.Dimension(920, 550));

        SubPanelGuides.setBackground(new java.awt.Color(39, 96, 93));
        SubPanelGuides.setPreferredSize(new java.awt.Dimension(920, 2600));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel36.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(80, 83, 60));
        jLabel36.setText("♦ Site Development Plan ");

        jLabel37.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel37.setText("<html><center>Welcome to JeaDyan Residences, where<br>  modern living meets the vibrant energy of the city.<br>  We are delighted to have you here! Whether you<br>  are searching for your first home or a premier <br> investment, our doors are open to help you find a<br>  space that truly resonates with your lifestyle. Step<br>  inside, explore our curated unit types, and let us help<br>  you envision your future in the heart of the metro.<br></center></html>");

        jLabel38.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ATEntrance.jpg"))); // NOI18N

        jPanel5.setBackground(new java.awt.Color(39, 96, 93));

        jLabel33.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(255, 255, 255));
        jLabel33.setText("Your Roadmap to Residences");

        jLabel35.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ATOpen.jpg"))); // NOI18N

        jLabel34.setFont(new java.awt.Font("Serif", 1, 20)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(255, 255, 255));
        jLabel34.setText("Discover where convenience meets luxury");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel34)
                    .addComponent(jLabel33))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel35, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel35)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jLabel33)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel34)))
                .addGap(0, 22, Short.MAX_VALUE))
        );

        jLabel39.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ATMap.jpg"))); // NOI18N

        jLabel40.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(80, 83, 60));
        jLabel40.setText("♦ Site Main Building ");

        jLabel41.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ATBuilding.jpg"))); // NOI18N

        jLabel42.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(80, 83, 60));
        jLabel42.setText("♦ Entrance ");

        jLabel43.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ATGarden.jpg"))); // NOI18N

        jLabel44.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(80, 83, 60));
        jLabel44.setText("♦ Garden");

        jLabel45.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ATLobby.jpg"))); // NOI18N

        jLabel46.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(80, 83, 60));
        jLabel46.setText("♦ Lobby");

        jLabel47.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ATLounge.jpg"))); // NOI18N

        jLabel48.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(80, 83, 60));
        jLabel48.setText("♦ Lounge");

        jLabel49.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(80, 83, 60));
        jLabel49.setText("♦ Pool");

        jLabel50.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IncPool.jpg"))); // NOI18N

        jLabel51.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IncRoofPool.jpg"))); // NOI18N

        jLabel52.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel52.setForeground(new java.awt.Color(80, 83, 60));
        jLabel52.setText("♦ Rooftop VIP Pool");

        jLabel53.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IncRooftop.jpg"))); // NOI18N

        jLabel54.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel54.setForeground(new java.awt.Color(80, 83, 60));
        jLabel54.setText("♦ Rooftop  Park");

        jLabel55.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel55.setForeground(new java.awt.Color(80, 83, 60));
        jLabel55.setText("♦ Sports Field");

        jLabel56.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IncSpots.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 948, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(141, 141, 141)
                        .addComponent(jLabel36))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel53)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(286, 286, 286)
                                .addComponent(jLabel54))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(263, 263, 263)
                                .addComponent(jLabel52))
                            .addComponent(jLabel51)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGap(158, 158, 158)
                                    .addComponent(jLabel48)
                                    .addGap(362, 362, 362)
                                    .addComponent(jLabel49))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel47)
                                    .addGap(54, 54, 54)
                                    .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGap(139, 139, 139)
                                    .addComponent(jLabel55)
                                    .addGap(339, 339, 339)
                                    .addComponent(jLabel44))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel56)
                                    .addGap(58, 58, 58)
                                    .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                    .addGap(82, 82, 82)
                                    .addComponent(jLabel40)
                                    .addGap(325, 325, 325)
                                    .addComponent(jLabel46)
                                    .addGap(160, 160, 160)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jLabel41)
                                .addGap(90, 90, 90)
                                .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 394, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(406, 406, 406)
                        .addComponent(jLabel42))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(189, 189, 189)
                        .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, 583, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(169, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(405, 405, 405)
                    .addComponent(jLabel39)
                    .addContainerGap(273, Short.MAX_VALUE)))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(61, 61, 61)
                .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(jLabel36)
                .addGap(33, 33, 33)
                .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel42)
                .addGap(42, 42, 42)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel46))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel41)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel40)))
                .addGap(48, 48, 48)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel43, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel56, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel44)
                    .addComponent(jLabel55))
                .addGap(34, 34, 34)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel48)
                    .addComponent(jLabel49))
                .addGap(32, 32, 32)
                .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel54)
                .addGap(36, 36, 36)
                .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel52)
                .addContainerGap(24, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(181, 181, 181)
                    .addComponent(jLabel39)
                    .addContainerGap(1753, Short.MAX_VALUE)))
        );

        jPanel4.setBackground(new java.awt.Color(39, 96, 93));

        jLabel23.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Prices");

        jLabel27.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("<html>Studio Unit  - 50sqm ₱20,989<br> 1-Bedroom Unit - 91sqm. ₱50,359<br> 2-Bedroom (Inner Unit) - approx. 100sqm. ₱65,229<br> 3-Bedroom (Inner Unit) - approx. 152.50sqm. ₱70,119<html> ");

        jLabel24.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Payment Plans");

        jLabel28.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("<html>Advanced Payment<br> Full Monthly Payment <br> Full Annual Payment <br> Other plans can be inquired<br> <html> ");

        jLabel25.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Payment Modes");

        jLabel30.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setText("<html>Cash Payment <br>  Online Banks Payment (2.5% Discount) <br> Debit/Credit Card Payment  (5% Discount) <br>  <html> ");

        jLabel29.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setText("Special Discounts (12%)");

        jLabel26.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("<html>Front Liners <br> Senior Citizen <br> Person with Disabilities<br>  Teachers <br> Veterans <br>  <html> ");

        jPanel2.setBackground(new java.awt.Color(39, 96, 93));

        jLabel32.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(255, 255, 255));
        jLabel32.setText("<html>24-hour Security<br>\nDeck Utility/ Service Area<br>\nReception Lobby<br>\nSky Deck Pool & Pool Shower Area<br>\nSky Lounge<br>\nSky Promenade <br>\nFitness Gym<br>\nBasketball Court<br>\nConvenience Store<br>\nOpen Lawn/Picnic Grove<br>\nPerimeter Fence<br>\nProvision for CCTV & CATV Cameras<br>\nStandby Electric Generator<br>\nFire Alarm & Automatic Sprinkler System<br>\nFire Cabinets<br>\nFire Exit<br>\nLandscaped Atriums<br>\nMailbox Area<br>\nPassenger Elevators<br>\nProvision for Phone Line <br>\nGarbage Rooms <br>\nMetered Utilities (not included bills)<br>\n<html> ");

        jLabel31.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(255, 255, 255));
        jLabel31.setText("Inclusions");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel31)))
                .addContainerGap(134, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel31)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel25)
                    .addComponent(jLabel24)
                    .addComponent(jLabel29)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel23)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(122, 122, 122)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 25, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel24)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel25)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel29)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout SubPanelGuidesLayout = new javax.swing.GroupLayout(SubPanelGuides);
        SubPanelGuides.setLayout(SubPanelGuidesLayout);
        SubPanelGuidesLayout.setHorizontalGroup(
            SubPanelGuidesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SubPanelGuidesLayout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(SubPanelGuidesLayout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        SubPanelGuidesLayout.setVerticalGroup(
            SubPanelGuidesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SubPanelGuidesLayout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        ScrollPanelGuides.setViewportView(SubPanelGuides);

        javax.swing.GroupLayout PanelGuidesBGLayout = new javax.swing.GroupLayout(PanelGuidesBG);
        PanelGuidesBG.setLayout(PanelGuidesBGLayout);
        PanelGuidesBGLayout.setHorizontalGroup(
            PanelGuidesBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPanelGuides, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        PanelGuidesBGLayout.setVerticalGroup(
            PanelGuidesBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelGuidesBGLayout.createSequentialGroup()
                .addGap(0, 13, Short.MAX_VALUE)
                .addComponent(ScrollPanelGuides, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        JeadyanTabbedUI.addTab("Guides", PanelGuidesBG);

        PanelAboutUsBG.setBackground(new java.awt.Color(79, 146, 143));

        ScrollPanelAboutUs.setPreferredSize(new java.awt.Dimension(920, 548));

        SubPanelAboutUs.setPreferredSize(new java.awt.Dimension(920, 1385));

        jPanel6.setBackground(new java.awt.Color(215, 233, 229));

        jLabel57.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel57.setForeground(new java.awt.Color(39, 96, 93));
        jLabel57.setText("About Us");

        jLabel58.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel58.setForeground(new java.awt.Color(39, 96, 93));
        jLabel58.setText("<html>Our community offers a curated living experience that seamlessly blends modern<br>  architectural elegance with world-class convenience for the modern achiever.");

        jLabel60.setIcon(new javax.swing.ImageIcon(getClass().getResource("/About1.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel57))
                .addGap(18, 18, 18)
                .addComponent(jLabel60)
                .addGap(43, 43, 43))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel60))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(jLabel57)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        jLabel59.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel59.setForeground(new java.awt.Color(39, 96, 93));
        jLabel59.setText("Our Mission");

        jLabel61.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel61.setForeground(new java.awt.Color(39, 96, 93));
        jLabel61.setText("<html>At JeaDyan Residence, we redefine urban living by blending comfort,<br>\n security, and convenience. Our goal is to provide a seamless rental experience<br>\n through our integrated digital system, ensuring that finding your next home<br>\n is as easy as a few clicks.<br>");

        jLabel62.setIcon(new javax.swing.ImageIcon(getClass().getResource("/About2.jpg"))); // NOI18N

        jLabel63.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel63.setForeground(new java.awt.Color(39, 96, 93));
        jLabel63.setText("<html><div style=text-align: right>Located in the heart of the city, our condominium offers premium<br>\n studio and multi-bedroom units designed for modern professionals<br>\n and families. Every room is crafted with high-quality finishes and optimized<br>\n space to give you the sanctuary you deserve.\n");

        jLabel64.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel64.setForeground(new java.awt.Color(39, 96, 93));
        jLabel64.setText("The Property");

        jLabel65.setIcon(new javax.swing.ImageIcon(getClass().getResource("/About3.jpg"))); // NOI18N

        jLabel66.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel66.setForeground(new java.awt.Color(39, 96, 93));
        jLabel66.setText("<html>Prime Location: Minutes away from major business districts, malls, and<br>\n transport hubs. Top-Tier Amenities: 24/7 security, high-speed elevators, an<br>\n infinity pool, and a fully equipped fitness center. Digital Convenience: Manage<br>\n your rentals, view available dates, and settle payments entirely online through <br>\nour platform.\n");

        jLabel67.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel67.setForeground(new java.awt.Color(39, 96, 93));
        jLabel67.setText("Why  Choose Us?");

        jLabel68.setIcon(new javax.swing.ImageIcon(getClass().getResource("/About4.jpg"))); // NOI18N

        jLabel69.setIcon(new javax.swing.ImageIcon(getClass().getResource("/About5.jpg"))); // NOI18N

        jLabel70.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel70.setForeground(new java.awt.Color(39, 96, 93));
        jLabel70.setText("<html><div style=text-align: right>Transparency: No hidden fees. What you see on our 'Prices' page is what you pay.<br>\nSecurity: Your safety and data privacy are our top priorities.<br>\nCommunity: We foster a respectful and vibrant environment for all our residents.\n");

        jLabel71.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel71.setForeground(new java.awt.Color(39, 96, 93));
        jLabel71.setText("Our Values");

        jPanel7.setBackground(new java.awt.Color(215, 233, 229));

        jLabel72.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel72.setForeground(new java.awt.Color(39, 96, 93));
        jLabel72.setText("<html><center>At JeaDyan, we believe your home should be as unique as your journey. Whether you require a tailored financing<br> structure or a private tour of our grounds, our team is here to ensure your transition into premier living is seamless and sophisticated.\n");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(jLabel72, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addComponent(jLabel72, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );

        javax.swing.GroupLayout SubPanelAboutUsLayout = new javax.swing.GroupLayout(SubPanelAboutUs);
        SubPanelAboutUs.setLayout(SubPanelAboutUsLayout);
        SubPanelAboutUsLayout.setHorizontalGroup(
            SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, SubPanelAboutUsLayout.createSequentialGroup()
                .addContainerGap(211, Short.MAX_VALUE)
                .addGroup(SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(SubPanelAboutUsLayout.createSequentialGroup()
                            .addComponent(jLabel62)
                            .addGap(18, 18, 18)
                            .addGroup(SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel61, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel59)))
                        .addGroup(SubPanelAboutUsLayout.createSequentialGroup()
                            .addGroup(SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel64)
                                .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(18, 18, 18)
                            .addComponent(jLabel65, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addGroup(SubPanelAboutUsLayout.createSequentialGroup()
                            .addComponent(jLabel68)
                            .addGap(26, 26, 26)
                            .addGroup(SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel66, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel67))))
                    .addGroup(SubPanelAboutUsLayout.createSequentialGroup()
                        .addGroup(SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel71)
                            .addComponent(jLabel70, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel69)))
                .addGap(45, 45, 45))
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        SubPanelAboutUsLayout.setVerticalGroup(
            SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SubPanelAboutUsLayout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addGroup(SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(SubPanelAboutUsLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel59)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel61, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel62))
                .addGap(60, 60, 60)
                .addGroup(SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(SubPanelAboutUsLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel64)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel65))
                .addGap(75, 75, 75)
                .addGroup(SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(SubPanelAboutUsLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel67)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel66, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel68))
                .addGap(76, 76, 76)
                .addGroup(SubPanelAboutUsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(SubPanelAboutUsLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel71)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel70, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel69))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        ScrollPanelAboutUs.setViewportView(SubPanelAboutUs);

        javax.swing.GroupLayout PanelAboutUsBGLayout = new javax.swing.GroupLayout(PanelAboutUsBG);
        PanelAboutUsBG.setLayout(PanelAboutUsBGLayout);
        PanelAboutUsBGLayout.setHorizontalGroup(
            PanelAboutUsBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPanelAboutUs, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        PanelAboutUsBGLayout.setVerticalGroup(
            PanelAboutUsBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelAboutUsBGLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(ScrollPanelAboutUs, javax.swing.GroupLayout.PREFERRED_SIZE, 458, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        JeadyanTabbedUI.addTab("About Us", PanelAboutUsBG);

        PanelContactUsBG.setBackground(new java.awt.Color(79, 146, 143));
        PanelContactUsBG.setPreferredSize(new java.awt.Dimension(1100, 505));

        jPanel8.setBackground(new java.awt.Color(79, 146, 143));

        jLabel74.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ContactUss.jpg"))); // NOI18N

        jLabel73.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel73.setForeground(new java.awt.Color(39, 96, 93));
        jLabel73.setText("Southwest Gateway, Makati City, Philippines");

        jLabel75.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel75.setForeground(new java.awt.Color(39, 96, 93));
        jLabel75.setText("(0999) 802 6393");

        jLabel76.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel76.setForeground(new java.awt.Color(39, 96, 93));
        jLabel76.setText("(02) 8350-JEAD");

        jLabel77.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel77.setForeground(new java.awt.Color(39, 96, 93));
        jLabel77.setText("@JeaDyan.Residence ");

        jLabel78.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel78.setForeground(new java.awt.Color(39, 96, 93));
        jLabel78.setText("jeadyanresidences@gmail.com ");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel74)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel73))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(jLabel75))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel77)
                            .addComponent(jLabel76)
                            .addComponent(jLabel78))))
                .addContainerGap(148, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel74))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLabel73)
                        .addGap(16, 16, 16)
                        .addComponent(jLabel75)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel76)
                        .addGap(17, 17, 17)
                        .addComponent(jLabel77)
                        .addGap(17, 17, 17)
                        .addComponent(jLabel78)))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel79.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel79.setForeground(new java.awt.Color(39, 96, 93));
        jLabel79.setText("Direct Inquiry:  inquiry@jeadyanresidences.com");

        jLabel80.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        jLabel80.setForeground(new java.awt.Color(39, 96, 93));
        jLabel80.setText("Want To Connect With Us Directly?");

        jLabel81.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel81.setForeground(new java.awt.Color(39, 96, 93));
        jLabel81.setText("or");

        jLabel82.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        jLabel82.setForeground(new java.awt.Color(39, 96, 93));
        jLabel82.setText("<html><u>Request a Live Private Consultation ↓");

        jLabel83.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel83.setForeground(new java.awt.Color(39, 96, 93));
        jLabel83.setText("2026 Cavite State University | Imus, Cavite, Philippines");

        jLabel84.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel84.setForeground(new java.awt.Color(39, 96, 93));
        jLabel84.setText("BSCS 1-C | Computer Programming 2");

        jLabel85.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel85.setForeground(new java.awt.Color(39, 96, 93));
        jLabel85.setText("Group JeaDyan");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel85)
                    .addComponent(jLabel84)
                    .addComponent(jLabel83)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addGap(34, 34, 34)
                                .addComponent(jLabel80))
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addGap(83, 83, 83)
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel79, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                                        .addComponent(jLabel81)
                                        .addGap(127, 127, 127))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                                        .addComponent(jLabel82, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(23, 23, 23)))))))
                .addContainerGap(221, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(93, 93, 93)
                .addComponent(jLabel83)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel84)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel85)
                .addGap(28, 28, 28))
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(77, 77, 77)
                .addComponent(jLabel80)
                .addGap(37, 37, 37)
                .addComponent(jLabel79)
                .addGap(18, 18, 18)
                .addComponent(jLabel81)
                .addGap(18, 18, 18)
                .addComponent(jLabel82, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout PanelContactUsBGLayout = new javax.swing.GroupLayout(PanelContactUsBG);
        PanelContactUsBG.setLayout(PanelContactUsBGLayout);
        PanelContactUsBGLayout.setHorizontalGroup(
            PanelContactUsBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        PanelContactUsBGLayout.setVerticalGroup(
            PanelContactUsBGLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelContactUsBGLayout.createSequentialGroup()
                .addGap(0, 9, Short.MAX_VALUE)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        JeadyanTabbedUI.addTab("Contact Us", PanelContactUsBG);

        getContentPane().add(JeadyanTabbedUI, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, -1, 540));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void LogInButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogInButtonMouseClicked
    /*When LogIn textfield is Clicked, it will open Login_Form.java (You can set this mouse clicked events via 
    rightclicking textfields, click on events, and click on mouse and mouse clicked OR ALTERNATIVELY you could
    go to the textfield's properties, click on events on the very top, and set the events you want to set)*/
    Login_Form loginWindow = new Login_Form();
    loginWindow.setVisible(true);
    loginWindow.setLocationRelativeTo(null);//Again, this sets the loaded JFrames to the middle of the screen
    }//GEN-LAST:event_LogInButtonMouseClicked

    private void ViewApplicationFormMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ViewApplicationFormMouseClicked
    //When ViewApplicationForm text field is clicked, it will open ApplicationForm.java             
    ApplicationForm appForm = new ApplicationForm();
    appForm.setVisible(true);
    appForm.setLocationRelativeTo(null);
    }//GEN-LAST:event_ViewApplicationFormMouseClicked

    private void LogInButtonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogInButtonMouseEntered
    //Mouse Hover Code for Log In TextField, changes the look of our textfield when mouse hovers into it
    LogInButton.setOpaque(true); 
    LogInButton.setBackground(new java.awt.Color(50, 100, 95));
    }//GEN-LAST:event_LogInButtonMouseEntered

    private void LogInButtonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogInButtonMouseExited
    //Mouse Hover Code for Log In TextField, changes the look of our textfield back to original color when mouse hovers out of it
    LogInButton.setBackground(new java.awt.Color(79, 146, 143));
    }//GEN-LAST:event_LogInButtonMouseExited

    private void ViewApplicationFormMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ViewApplicationFormMouseEntered
    //Again, Mouse Hover Code for View Application TextField, changes the look of our textfield when mouse hovers into it
    ViewApplicationForm.setOpaque(true); 
    ViewApplicationForm.setBackground(new java.awt.Color(79, 146, 143)); 
    }//GEN-LAST:event_ViewApplicationFormMouseEntered

    private void ViewApplicationFormMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ViewApplicationFormMouseExited
    //Mouse Hover Code for View Application TextField, changes the look of our textfield back to original color when mouse hovers out of it
    ViewApplicationForm.setBackground(new java.awt.Color(39, 96, 93)); 
    }//GEN-LAST:event_ViewApplicationFormMouseExited

    private void applyCustomTabStyle(JTabbedPane tabs, int index) {
        
        /*This part changes a lot of the things in the Tabbed Panel's texts, such as colors, 
        fonts styles, size, padding (Yes, the padding, margin, border we learned in HTML)to make sure it is consistent*/
        JLabel lbl = new JLabel(tabs.getTitleAt(index));
        lbl.setFont(new java.awt.Font("Serif", java.awt.Font.BOLD, 15));
        lbl.setForeground(java.awt.Color.WHITE);//Tabbed Panel's Text Color
        lbl.setBorder(new javax.swing.border.EmptyBorder(25, 18, 10, 18)); //padding or border of the tabbed panes, these numbers go Top, Left, Bottom, Right padding. Try and experiment with it
        tabs.setTabComponentAt(index, lbl);//This makes sure that the style above OVERWRITES or mangingibabaw kaysa sa kung ano man sinet-up nating font styles manually sa JFrame Design
    }
    
  public static void main(String args[]) {
      
    //This whole part changes the Panel's many many styles
      
    com.formdev.flatlaf.FlatLightLaf.setup(); /*This is a Library or Add-ons, this initiates and tells the program na iba ang gagamitin nateng design compared
    sa built in TabbedPane design sa JFrame and other types of designs such as Scroll bar design*/
    
    /*Just like sa HTML again, this adjusts yung colors, borders, margins, padding, ng mga tabbed panes. This is not an option sa JFrame TabbedPane
    Design Properties kaya we need to load a different Library to set this up*/
    javax.swing.UIManager.put("TabbedPane.minimumTabWidth", 120); 
    javax.swing.UIManager.put("TabbedPane.tabMargins", new java.awt.Insets(10, 40, 10, 40));
    javax.swing.UIManager.put("TabbedPane.tabAreaInsets", new java.awt.Insets(0, 180, 0, 0));//You can see the 180 margin to the left, that is because meron dyang Logo ng condo
    
    /*This changes the mouse hover color ng each specific tabs. Para each time the mouse hovers sa title of the pane, it changes color.
    The reason why this is nandito and hindi ako gumawa ng mouseEntered or mouseExited event, is because ibang background color ang nachachange
    sa ganoong paraan, try nyo i set up un makikita nyo sinasabi ko. This feature na "change this background color of this one specific tabbed 
    pane to ganito" is only available by setting up library such as yung FlatLightLaf */
    java.awt.Color myTeal = new java.awt.Color(79, 146, 143);
    javax.swing.UIManager.put("TabbedPane.underlineColor", new java.awt.Color(255, 255, 255));
    javax.swing.UIManager.put("TabbedPane.selectedSeparatorHeight", 4);
    javax.swing.UIManager.put("TabbedPane.selectedBackground", myTeal);
    javax.swing.UIManager.put("TabbedPane.hoverColor", new java.awt.Color(50, 100, 95));
    javax.swing.UIManager.put("TabbedPane.focusColor", new java.awt.Color(0, 0, 0, 0));
    javax.swing.UIManager.put("TabbedPane.contentAreaColor", myTeal);
    
    //This is to customize yung ScrollBar sa gilid, panget kase yung built in scroll bar hahaha
    UIManager.put("ScrollBar.track", myTeal);
    UIManager.put("ScrollBar.thumb", new java.awt.Color(255, 255, 255));

    JFrame.setDefaultLookAndFeelDecorated(true);//para lang to mag run lahat ng sinet up nateng designs
    
    java.awt.EventQueue.invokeLater(() -> {
        new newMain().setVisible(true);
    });
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel DropDownOneBedroom;
    private javax.swing.JPanel DropDownStudio;
    private javax.swing.JPanel DropDownThreeBedroom;
    private javax.swing.JPanel DropDownTwoBedroom;
    private javax.swing.JTabbedPane JeadyanTabbedUI;
    private javax.swing.JLabel LogInButton;
    private javax.swing.JLabel MainLogo;
    private javax.swing.JLabel OneBedroomTextButton;
    private javax.swing.JPanel PanelAboutUsBG;
    private javax.swing.JPanel PanelContactUsBG;
    private javax.swing.JPanel PanelGuidesBG;
    private javax.swing.JPanel PanelHomeBG;
    private javax.swing.JPanel PanelUnitsBG;
    private javax.swing.JScrollPane ScrollPanelAboutUs;
    private javax.swing.JScrollPane ScrollPanelGuides;
    private javax.swing.JScrollPane ScrollPanelHome;
    private javax.swing.JScrollPane ScrollPanelUnits;
    private javax.swing.JLabel StudioTextButton;
    private javax.swing.JPanel SubPanelAboutUs;
    private javax.swing.JPanel SubPanelGuides;
    private javax.swing.JPanel SubPanelHome;
    private javax.swing.JPanel SubPanelUnits;
    private javax.swing.JLabel ThreeBedroomTextButton;
    private javax.swing.JLabel TwoBedroomTextButton;
    private javax.swing.JLabel ViewApplicationForm;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel jLabel79;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel80;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel jLabel84;
    private javax.swing.JLabel jLabel85;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    // End of variables declaration//GEN-END:variables


}
