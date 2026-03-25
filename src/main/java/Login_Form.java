
public class Login_Form extends javax.swing.JFrame {

    public Login_Form() {
        initComponents();

        //Hide the signup panel immediately
        signup_panel.setVisible(false);

        //This sets the Login panel to be visible at first
        Login_Panel.setVisible(true);

        //To make sure the Background Panel starts at the left 
        Background.setLocation(0, 0);
        
        // Placeholders
        LogInEmail.putClientProperty("JTextField.placeholderText", "Email");        
        LogInPassword.putClientProperty("JTextField.placeholderText", "Password");        
        SignUpName.putClientProperty("JTextField.placeholderText", "Full Name");
        SignUpEmail.putClientProperty("JTextField.placeholderText", "Email Address");
        SignUpPassword.putClientProperty("JTextField.placeholderText", "Password");
        SignUpConfirmPassword.putClientProperty("JTextField.placeholderText", "Confirm Password");
        
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Login_Panel = new javax.swing.JPanel();
        Title_label = new javax.swing.JLabel();
        LogInEmail = new javax.swing.JTextField();
        LogInPassword = new javax.swing.JPasswordField();
        login_button = new javax.swing.JButton();
        login_label = new javax.swing.JLabel();
        signup_label1 = new javax.swing.JLabel();
        signu_label2 = new javax.swing.JLabel();
        Background = new javax.swing.JPanel();
        signup_panel = new javax.swing.JPanel();
        Title_label1 = new javax.swing.JLabel();
        signin_label = new javax.swing.JLabel();
        SignUp_label = new javax.swing.JLabel();
        signIn_label1 = new javax.swing.JLabel();
        signUp_button = new javax.swing.JButton();
        SignUpName = new javax.swing.JTextField();
        SignUpEmail = new javax.swing.JTextField();
        SignUpPassword = new javax.swing.JPasswordField();
        SignUpConfirmPassword = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Login_Panel.setBackground(new java.awt.Color(79, 146, 143));
        Login_Panel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Title_label.setFont(new java.awt.Font("Serif", 0, 36)); // NOI18N
        Title_label.setForeground(new java.awt.Color(255, 255, 255));
        Title_label.setText("JeaDyan Residence");
        Login_Panel.add(Title_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, -1, -1));

        LogInEmail.setToolTipText("");
        LogInEmail.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                LogInEmailFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                LogInEmailFocusLost(evt);
            }
        });
        LogInEmail.addActionListener(this::LogInEmailActionPerformed);
        Login_Panel.add(LogInEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 160, 191, 30));

        LogInPassword.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                LogInPasswordFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                LogInPasswordFocusLost(evt);
            }
        });
        LogInPassword.addActionListener(this::LogInPasswordActionPerformed);
        Login_Panel.add(LogInPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 210, 191, 30));

        login_button.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        login_button.setText("Login");
        login_button.addActionListener(this::login_buttonActionPerformed);
        Login_Panel.add(login_button, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 270, 191, 49));

        login_label.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        login_label.setForeground(new java.awt.Color(255, 255, 255));
        login_label.setText("User Login");
        Login_Panel.add(login_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 110, -1, -1));

        signup_label1.setBackground(new java.awt.Color(255, 51, 102));
        signup_label1.setText("Don't have an account?");
        Login_Panel.add(signup_label1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 340, 140, -1));

        signu_label2.setBackground(new java.awt.Color(255, 51, 102));
        signu_label2.setForeground(new java.awt.Color(0, 0, 204));
        signu_label2.setText("Sign up");
        signu_label2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                signu_label2MouseClicked(evt);
            }
        });
        Login_Panel.add(signu_label2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 340, 50, -1));

        getContentPane().add(Login_Panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 0, 400, 500));

        Background.setBackground(new java.awt.Color(82, 128, 129));
        Background.setForeground(new java.awt.Color(0, 102, 204));

        signup_panel.setBackground(new java.awt.Color(79, 146, 143));

        Title_label1.setFont(new java.awt.Font("Serif", 0, 36)); // NOI18N
        Title_label1.setForeground(new java.awt.Color(255, 255, 255));
        Title_label1.setText("JeaDyan Residence");

        signin_label.setBackground(new java.awt.Color(255, 51, 102));
        signin_label.setText("Already have an account?");

        SignUp_label.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        SignUp_label.setForeground(new java.awt.Color(255, 255, 255));
        SignUp_label.setText("User Sign up");

        signIn_label1.setBackground(new java.awt.Color(255, 51, 102));
        signIn_label1.setForeground(new java.awt.Color(0, 0, 204));
        signIn_label1.setText("Sign in");
        signIn_label1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                signIn_label1MouseClicked(evt);
            }
        });

        signUp_button.setText("Sign  up");
        signUp_button.addActionListener(this::signUp_buttonActionPerformed);

        SignUpName.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                SignUpNameFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                SignUpNameFocusLost(evt);
            }
        });
        SignUpName.addActionListener(this::SignUpNameActionPerformed);

        SignUpEmail.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                SignUpEmailFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                SignUpEmailFocusLost(evt);
            }
        });
        SignUpEmail.addActionListener(this::SignUpEmailActionPerformed);

        SignUpPassword.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                SignUpPasswordFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                SignUpPasswordFocusLost(evt);
            }
        });

        SignUpConfirmPassword.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                SignUpConfirmPasswordFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                SignUpConfirmPasswordFocusLost(evt);
            }
        });
        SignUpConfirmPassword.addActionListener(this::SignUpConfirmPasswordActionPerformed);

        javax.swing.GroupLayout signup_panelLayout = new javax.swing.GroupLayout(signup_panel);
        signup_panel.setLayout(signup_panelLayout);
        signup_panelLayout.setHorizontalGroup(
            signup_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, signup_panelLayout.createSequentialGroup()
                .addContainerGap(61, Short.MAX_VALUE)
                .addGroup(signup_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(signup_panelLayout.createSequentialGroup()
                        .addGroup(signup_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(signup_panelLayout.createSequentialGroup()
                                .addGap(41, 41, 41)
                                .addGroup(signup_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(SignUpEmail, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(signUp_button, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, signup_panelLayout.createSequentialGroup()
                                        .addComponent(signin_label, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(signIn_label1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(SignUpName)
                                    .addComponent(SignUpPassword)
                                    .addComponent(SignUpConfirmPassword, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(signup_panelLayout.createSequentialGroup()
                                .addGap(89, 89, 89)
                                .addComponent(SignUp_label)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Title_label1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(56, 56, 56))
        );
        signup_panelLayout.setVerticalGroup(
            signup_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(signup_panelLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(Title_label1)
                .addGap(19, 19, 19)
                .addComponent(SignUp_label)
                .addGap(27, 27, 27)
                .addComponent(SignUpName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(SignUpEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(SignUpPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(SignUpConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addComponent(signUp_button, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addGroup(signup_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(signin_label)
                    .addComponent(signIn_label1))
                .addGap(86, 86, 86))
        );

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/LogInBG.jpg"))); // NOI18N

        javax.swing.GroupLayout BackgroundLayout = new javax.swing.GroupLayout(Background);
        Background.setLayout(BackgroundLayout);
        BackgroundLayout.setHorizontalGroup(
            BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BackgroundLayout.createSequentialGroup()
                .addComponent(signup_panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        BackgroundLayout.setVerticalGroup(
            BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(signup_panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(BackgroundLayout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        getContentPane().add(Background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void switchPanels(boolean showSignup) {

        signup_panel.setVisible(showSignup);
        Login_Panel.setVisible(!showSignup);
    }

        // Helper method to keep your code clean

    private void login_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_login_buttonActionPerformed

        String email = LogInEmail.getText();
        String password = LogInPassword.getText();

        if (email.equals("admin") && password.equals("1234")) {
            
            this.dispose();
        }
        else if (email.equals("Email") || password.equals("Password") || email.isEmpty() || password.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please enter your credentials.");
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid Email or Password", "Login Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_login_buttonActionPerformed

    private void LogInPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogInPasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LogInPasswordActionPerformed

    private void LogInPasswordFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_LogInPasswordFocusGained

    }//GEN-LAST:event_LogInPasswordFocusGained

    private void LogInEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogInEmailActionPerformed

    }//GEN-LAST:event_LogInEmailActionPerformed

    private void LogInEmailFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_LogInEmailFocusLost

    }//GEN-LAST:event_LogInEmailFocusLost

    private void LogInEmailFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_LogInEmailFocusGained

    }//GEN-LAST:event_LogInEmailFocusGained

    private void signu_label2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signu_label2MouseClicked
        switchPanels(true);
    }//GEN-LAST:event_signu_label2MouseClicked

    private void LogInPasswordFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_LogInPasswordFocusLost

    }//GEN-LAST:event_LogInPasswordFocusLost

    private void SignUpConfirmPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SignUpConfirmPasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SignUpConfirmPasswordActionPerformed

    private void SignUpConfirmPasswordFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_SignUpConfirmPasswordFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_SignUpConfirmPasswordFocusLost

    private void SignUpConfirmPasswordFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_SignUpConfirmPasswordFocusGained
        // TODO add your hanling code here:        // TODO add your handling code here:
    }//GEN-LAST:event_SignUpConfirmPasswordFocusGained

    private void SignUpPasswordFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_SignUpPasswordFocusLost

    }//GEN-LAST:event_SignUpPasswordFocusLost

    private void SignUpPasswordFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_SignUpPasswordFocusGained
        // TODO add your handling code here:
    }//GEN-LAST:event_SignUpPasswordFocusGained

    private void SignUpEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SignUpEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SignUpEmailActionPerformed

    private void SignUpEmailFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_SignUpEmailFocusLost

    }//GEN-LAST:event_SignUpEmailFocusLost

    private void SignUpEmailFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_SignUpEmailFocusGained

    }//GEN-LAST:event_SignUpEmailFocusGained

    private void SignUpNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SignUpNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SignUpNameActionPerformed

    private void SignUpNameFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_SignUpNameFocusLost

    }//GEN-LAST:event_SignUpNameFocusLost

    private void SignUpNameFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_SignUpNameFocusGained

    }//GEN-LAST:event_SignUpNameFocusGained

    private void signUp_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signUp_buttonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_signUp_buttonActionPerformed

    private void signIn_label1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signIn_label1MouseClicked
        switchPanels(false);
    }//GEN-LAST:event_signIn_label1MouseClicked

     
    public static void main(String args[]) {
       java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new Login_Form().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Background;
    private javax.swing.JTextField LogInEmail;
    private javax.swing.JPasswordField LogInPassword;
    private javax.swing.JPanel Login_Panel;
    private javax.swing.JPasswordField SignUpConfirmPassword;
    private javax.swing.JTextField SignUpEmail;
    private javax.swing.JTextField SignUpName;
    private javax.swing.JPasswordField SignUpPassword;
    private javax.swing.JLabel SignUp_label;
    private javax.swing.JLabel Title_label;
    private javax.swing.JLabel Title_label1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton login_button;
    private javax.swing.JLabel login_label;
    private javax.swing.JLabel signIn_label1;
    private javax.swing.JButton signUp_button;
    private javax.swing.JLabel signin_label;
    private javax.swing.JLabel signu_label2;
    private javax.swing.JLabel signup_label1;
    private javax.swing.JPanel signup_panel;
    // End of variables declaration//GEN-END:variables
}
