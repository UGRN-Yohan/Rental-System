import java.time.YearMonth;
import java.time.Month;
import java.time.Year;

public class InitialInvoice extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(InitialInvoice.class.getName());

    private String RAFFirstName;
    private String RAFMiddleName;
    private String RAFLastName;
    private String RAFContactNumber;
    private String RAFEmailAddress;
    private String RAFCurrentAddress;
    private String EmploymentStatus;
    private String SalaryRange;
    private String SpecialSector;//dsdsdsdsdsdsds
    private String RentalType;
    private String PaymentPlan;
    private String PaymentMode;
    private String MoveInMonth;
    private String MoveInDay;
    private String MoveInYear;
    
    public InitialInvoice(String FirstName, String MiddleName, String LastName, String Contact, 
                      String Email, String Address, String Employment, String Salary, 
                      String Sector, String Unit, String Plan, String Mode, String Month, String Day, String Year) {
        this.RAFFirstName = FirstName;
        this.RAFMiddleName = MiddleName;
        this.RAFLastName = LastName;
        this.RAFContactNumber = Contact;
        this.RAFEmailAddress = Email;
        this.RAFCurrentAddress = Address;
        this.EmploymentStatus = Employment;
        this.SalaryRange = Salary;
        this.SpecialSector = Sector;
        this.RentalType = Unit;
        this.PaymentPlan = Plan;
        this.PaymentMode = Mode;
        this.MoveInMonth = Month;
        this.MoveInDay = Day;
        this.MoveInYear = Year;
        
        initComponents();
            InvoiceCustomerName.setText(RAFFirstName + " " + RAFLastName);
            InvoiceContactNumber.setText(RAFContactNumber);
            InvoiceEmailAddress.setText(RAFEmailAddress);
            InvoiceCurrentLocation.setText(RAFCurrentAddress);
            InvoiceEmploymentStatus.setText(EmploymentStatus);
            InvoiceSalaryRange.setText(SalaryRange);
            InvoiceSpecialSectorStatus.setText(SpecialSector);
            InvoiceUnitTypeTaken.setText(RentalType);
            InvoicePaymentPlanTaken.setText(PaymentPlan.replace(" Payment", ""));
            InvoiceDateOfSettlement.setText(MoveInMonth + " " + MoveInDay + ", " + MoveInYear);
            
            //Calculations for the Standard Billing
            
            double unitPrice = 0;
            if (RentalType.equalsIgnoreCase("Studio Unit")) {
                unitPrice = 15000.00; // Replace with your actual prices
            } else if (RentalType.equalsIgnoreCase("1-Bedroom Unit")) {
                unitPrice = 50359.00;
            } else if (RentalType.equalsIgnoreCase("2-Bedroom Unit")) {
                unitPrice = 65229.00;
            } else if (RentalType.equalsIgnoreCase("3-Bedroom Unit")) {
                unitPrice = 70119.00;
            }

            double modeDiscountPercent = 0.0;
            if (PaymentMode.contains("Cash Payment")) {
                modeDiscountPercent = 0.0;
            } else if (PaymentMode.contains("Online Banks Payment")) {
                modeDiscountPercent = 0.025; // 2.5%
            } else if (PaymentMode.contains("Debit/Credit Card Payment")) {
                modeDiscountPercent = 0.05;  // 5%
            }

            double sectorDiscountPercent = 0.0;
            if (SpecialSector.equalsIgnoreCase("Not a Special Sector Member")){
                sectorDiscountPercent = 0.00; 
            } else {
                sectorDiscountPercent = 0.12; //12%
            }
            
            String[] months = {"January", "February", "March", "April", "May", "June", 
                   "July", "August", "September", "October", "November", "December"};
            
            double valuePaymentPlan = 0.0;
            if (PaymentPlan.contains("Full Monthly Payment")){
                valuePaymentPlan = 1.0;
                BillingStartHere.setText("Billing Start Date");
                BillingStartDateHere.setText("Every 5th of the Month");
            } else if (PaymentPlan.contains("Full Annual Payment")){
                valuePaymentPlan = 12.0;
                BillingStartHere.setText("Billing Start Year");
                if (MoveInDay.equals("1") || MoveInDay.equals("2") || MoveInDay.equals("3") || MoveInDay.equals("4")) {
                    BillingStartDateHere.setText("Every 5th of " + MoveInMonth);
                } else {
                    String nextMonth = "January"; 
                    for (int i = 0; i < months.length; i++) {
                        if (months[i].equalsIgnoreCase(MoveInMonth)) {
                            nextMonth = months[(i + 1) % 12];
                            break;
                        }
                    }
                    BillingStartDateHere.setText("Every 5th of " + nextMonth);
                }
            } else {
                valuePaymentPlan = 1.0;
            }

            double totalDiscountPercent = modeDiscountPercent + sectorDiscountPercent;
            double discountAmount = unitPrice * totalDiscountPercent;
            double finalCost = unitPrice - discountAmount;
            double finalCostxPlan = finalCost * valuePaymentPlan;
            
            InvoiceCost.setText(String.format ("₱%,.2f", finalCostxPlan));
            InvoiceTotalDiscount.setText(String.format("%.1f%%", totalDiscountPercent * 100));
            
            //Calculations for the Partial or Prorated Billing
            
            int day = Integer.parseInt(MoveInDay);
            int year = Integer.parseInt(MoveInYear);
            java.time.Month monthEnum = java.time.Month.valueOf(MoveInMonth.toUpperCase());
            int daysInMonth = monthEnum.length(java.time.Year.isLeap(year));
            
            int partialPeriodDays;
            if (day < 5) {
                // If they move in before the 5th of the month
                partialPeriodDays = (5 - day); 
            } else if (day == 5) {
                // If they move in exactly on the 5th:
                // There is no partial period, they just start their full billing immediately.
                partialPeriodDays = 0;
            }    
            else {
                // If they move in after the 5th of the month
                partialPeriodDays = (daysInMonth - day) + 5;
            }
            
            double partialCostPerDay = finalCost / daysInMonth;
            double proratedCost = partialPeriodDays * partialCostPerDay;
            
            InvoicePartialPeriod.setText(partialPeriodDays + " Days");
            InvoicePartialCostPerDay.setText(String.format("₱%,.2f", partialCostPerDay));
            InvoiceProratedCost.setText(String.format("₱%,.2f", proratedCost));
            
            InitialCost.setText(String.format("₱%,.2f", proratedCost+finalCostxPlan));
            SubsequentBillCost.setText(String.format ("₱%,.2f", finalCostxPlan));
        }
    
    /**
     * Creates new form InitialInvoice
     */
    public InitialInvoice() {
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BG1 = new javax.swing.JPanel();
        ColoredBG2 = new javax.swing.JPanel();
        PanelInvoice = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel8 = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        jLabel74 = new javax.swing.JLabel();
        jLabel75 = new javax.swing.JLabel();
        jLabel76 = new javax.swing.JLabel();
        QREstimatedInvoice = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel77 = new javax.swing.JLabel();
        InvoiceCustomerName = new javax.swing.JLabel();
        InvoiceContactNumber = new javax.swing.JLabel();
        InvoiceEmailAddress = new javax.swing.JLabel();
        InvoiceCurrentLocation = new javax.swing.JLabel();
        InvoiceEmploymentStatus = new javax.swing.JLabel();
        InvoiceSalaryRange = new javax.swing.JLabel();
        InvoiceSpecialSectorStatus = new javax.swing.JLabel();
        CustomerName3 = new javax.swing.JLabel();
        InvoiceDateOfSettlement = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        CustomerName4 = new javax.swing.JLabel();
        CustomerName5 = new javax.swing.JLabel();
        CustomerName6 = new javax.swing.JLabel();
        InvoiceUnitTypeTaken = new javax.swing.JLabel();
        InvoicePaymentPlanTaken = new javax.swing.JLabel();
        InvoiceTotalDiscount = new javax.swing.JLabel();
        InvoiceCost = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        CustomerName7 = new javax.swing.JLabel();
        CustomerName8 = new javax.swing.JLabel();
        CustomerName9 = new javax.swing.JLabel();
        InvoicePartialPeriod = new javax.swing.JLabel();
        InvoicePartialCostPerDay = new javax.swing.JLabel();
        InvoiceProratedCost = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        EstimatedInvoiceonyour1 = new javax.swing.JLabel();
        SubsequentBillCost = new javax.swing.JLabel();
        EstimatedInvoiceonyour = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        InitialCost = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        BillingStartHere = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        BillingStartDateHere = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(560, 725));

        ColoredBG2.setBackground(new java.awt.Color(79, 146, 143));
        ColoredBG2.setMinimumSize(new java.awt.Dimension(100, 680));
        ColoredBG2.setPreferredSize(new java.awt.Dimension(530, 790));

        PanelInvoice.setBackground(new java.awt.Color(255, 255, 255));
        PanelInvoice.setForeground(new java.awt.Color(80, 83, 60));
        PanelInvoice.setPreferredSize(new java.awt.Dimension(527, 790));

        jSeparator1.setForeground(new java.awt.Color(102, 102, 102));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/JeaDyanLogoTransparent.jpg"))); // NOI18N

        jLabel73.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        jLabel73.setForeground(new java.awt.Color(80, 83, 60));
        jLabel73.setText("jeadyanresidences@gmail.com ");

        jLabel74.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        jLabel74.setForeground(new java.awt.Color(80, 83, 60));
        jLabel74.setText("(02) 8350-JEAD");

        jLabel75.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        jLabel75.setForeground(new java.awt.Color(80, 83, 60));
        jLabel75.setText("Southwest Gateway, Makati City, Philippines");

        jLabel76.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        jLabel76.setForeground(new java.awt.Color(80, 83, 60));
        jLabel76.setText("JeadDyan Residences");

        QREstimatedInvoice.setBackground(new java.awt.Color(255, 255, 255));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/QRCodeSample.jpg"))); // NOI18N

        javax.swing.GroupLayout QREstimatedInvoiceLayout = new javax.swing.GroupLayout(QREstimatedInvoice);
        QREstimatedInvoice.setLayout(QREstimatedInvoiceLayout);
        QREstimatedInvoiceLayout.setHorizontalGroup(
            QREstimatedInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(QREstimatedInvoiceLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addContainerGap(44, Short.MAX_VALUE))
        );
        QREstimatedInvoiceLayout.setVerticalGroup(
            QREstimatedInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, QREstimatedInvoiceLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jLabel77.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        jLabel77.setForeground(new java.awt.Color(80, 65, 41));
        jLabel77.setText("<html>Applicant<br>Information:");

        InvoiceCustomerName.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceCustomerName.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceCustomerName.setText("[Customer Name]");

        InvoiceContactNumber.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceContactNumber.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceContactNumber.setText("[Contact Number]");

        InvoiceEmailAddress.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceEmailAddress.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceEmailAddress.setText("[Email Address]");

        InvoiceCurrentLocation.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceCurrentLocation.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceCurrentLocation.setText("[Current Location]");

        InvoiceEmploymentStatus.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceEmploymentStatus.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceEmploymentStatus.setText("[Employment Status]");

        InvoiceSalaryRange.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceSalaryRange.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceSalaryRange.setText("[Salary Range]");

        InvoiceSpecialSectorStatus.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceSpecialSectorStatus.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceSpecialSectorStatus.setText("[Special Sector Status]");

        CustomerName3.setFont(new java.awt.Font("Serif", 1, 11)); // NOI18N
        CustomerName3.setForeground(new java.awt.Color(80, 65, 41));
        CustomerName3.setText("Unit  Type");

        InvoiceDateOfSettlement.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceDateOfSettlement.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceDateOfSettlement.setText("[Date of Settlement]");

        jSeparator2.setForeground(new java.awt.Color(102, 102, 102));

        CustomerName4.setFont(new java.awt.Font("Serif", 1, 11)); // NOI18N
        CustomerName4.setForeground(new java.awt.Color(80, 65, 41));
        CustomerName4.setText("Payment Plan");

        CustomerName5.setFont(new java.awt.Font("Serif", 1, 11)); // NOI18N
        CustomerName5.setForeground(new java.awt.Color(80, 65, 41));
        CustomerName5.setText("Total Discount");

        CustomerName6.setFont(new java.awt.Font("Serif", 1, 11)); // NOI18N
        CustomerName6.setForeground(new java.awt.Color(80, 65, 41));
        CustomerName6.setText("Cost with Discount");

        InvoiceUnitTypeTaken.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceUnitTypeTaken.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceUnitTypeTaken.setText("[Unit Type]");

        InvoicePaymentPlanTaken.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoicePaymentPlanTaken.setForeground(new java.awt.Color(80, 65, 41));
        InvoicePaymentPlanTaken.setText("[Payment Plan]");

        InvoiceTotalDiscount.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceTotalDiscount.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceTotalDiscount.setText("[Total Discount]");

        InvoiceCost.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceCost.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceCost.setText("[Cost]");

        jSeparator3.setForeground(new java.awt.Color(102, 102, 102));

        CustomerName7.setFont(new java.awt.Font("Serif", 1, 11)); // NOI18N
        CustomerName7.setForeground(new java.awt.Color(80, 65, 41));
        CustomerName7.setText("Pro-rated Cost");

        CustomerName8.setFont(new java.awt.Font("Serif", 1, 11)); // NOI18N
        CustomerName8.setForeground(new java.awt.Color(80, 65, 41));
        CustomerName8.setText("Partial Period");

        CustomerName9.setFont(new java.awt.Font("Serif", 1, 11)); // NOI18N
        CustomerName9.setForeground(new java.awt.Color(80, 65, 41));
        CustomerName9.setText("Partial Cost per Day");

        InvoicePartialPeriod.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoicePartialPeriod.setForeground(new java.awt.Color(80, 65, 41));
        InvoicePartialPeriod.setText("[Partial Period]");

        InvoicePartialCostPerDay.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoicePartialCostPerDay.setForeground(new java.awt.Color(80, 65, 41));
        InvoicePartialCostPerDay.setText("[Partial Cost]");

        InvoiceProratedCost.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InvoiceProratedCost.setForeground(new java.awt.Color(80, 65, 41));
        InvoiceProratedCost.setText("[Prorated Cost]");

        jPanel1.setBackground(new java.awt.Color(214, 236, 231));

        EstimatedInvoiceonyour1.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        EstimatedInvoiceonyour1.setForeground(new java.awt.Color(80, 65, 41));
        EstimatedInvoiceonyour1.setText("<html>Estimated Cost for<br> Subsequent Billing:");

        SubsequentBillCost.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        SubsequentBillCost.setForeground(new java.awt.Color(80, 65, 41));
        SubsequentBillCost.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        SubsequentBillCost.setText("[Amount]");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(EstimatedInvoiceonyour1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(SubsequentBillCost, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(EstimatedInvoiceonyour1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SubsequentBillCost))
                .addGap(14, 14, 14))
        );

        EstimatedInvoiceonyour.setFont(new java.awt.Font("Serif", 1, 11)); // NOI18N
        EstimatedInvoiceonyour.setForeground(new java.awt.Color(80, 65, 41));
        EstimatedInvoiceonyour.setText("Estimated Invoice on your Initial Bill:");

        jSeparator4.setForeground(new java.awt.Color(102, 102, 102));

        InitialCost.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        InitialCost.setForeground(new java.awt.Color(80, 65, 41));
        InitialCost.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        InitialCost.setText("[Initial Cost]");

        javax.swing.GroupLayout PanelInvoiceLayout = new javax.swing.GroupLayout(PanelInvoice);
        PanelInvoice.setLayout(PanelInvoiceLayout);
        PanelInvoiceLayout.setHorizontalGroup(
            PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelInvoiceLayout.createSequentialGroup()
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel73)
                            .addComponent(jLabel74)
                            .addComponent(jLabel75)
                            .addComponent(jLabel76))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(QREstimatedInvoice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(47, 47, 47))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelInvoiceLayout.createSequentialGroup()
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, PanelInvoiceLayout.createSequentialGroup()
                                .addComponent(jLabel77, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(InvoiceCurrentLocation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(InvoiceEmailAddress, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(InvoiceContactNumber, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(InvoiceCustomerName, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(InvoiceSalaryRange, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(InvoiceSpecialSectorStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(InvoiceEmploymentStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(InvoiceDateOfSettlement, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, PanelInvoiceLayout.createSequentialGroup()
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(21, 21, 21))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelInvoiceLayout.createSequentialGroup()
                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                .addGap(59, 59, 59)
                                .addComponent(CustomerName3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                .addGap(44, 44, 44)
                                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 426, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 426, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(InvoiceProratedCost, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(InitialCost, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(PanelInvoiceLayout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                .addComponent(InvoicePartialPeriod, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(EstimatedInvoiceonyour, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(InvoicePartialCostPerDay, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                        .addComponent(CustomerName8, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(CustomerName9, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                        .addComponent(InvoiceUnitTypeTaken, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                                .addComponent(InvoicePaymentPlanTaken, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(29, 29, 29)
                                                .addComponent(InvoiceTotalDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                                .addGap(3, 3, 3)
                                                .addComponent(CustomerName4, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(CustomerName5, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                        .addGap(28, 28, 28)
                                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(CustomerName7, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(InvoiceCost, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                        .addGap(30, 30, 30)
                                        .addComponent(CustomerName6)))))))
                .addGap(97, 97, 97))
        );
        PanelInvoiceLayout.setVerticalGroup(
            PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelInvoiceLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(PanelInvoiceLayout.createSequentialGroup()
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelInvoiceLayout.createSequentialGroup()
                                .addComponent(jLabel76)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel74)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel73)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel75))
                            .addComponent(QREstimatedInvoice, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel77, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(InvoiceCustomerName)
                                    .addComponent(InvoiceEmploymentStatus))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(InvoiceContactNumber)
                                    .addComponent(InvoiceSalaryRange))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(InvoiceEmailAddress)
                                    .addComponent(InvoiceSpecialSectorStatus))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(InvoiceCurrentLocation)
                                    .addComponent(InvoiceDateOfSettlement))))
                        .addGap(33, 33, 33)
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                .addComponent(CustomerName3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(InvoiceUnitTypeTaken)
                                    .addComponent(InvoiceCost)))
                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(CustomerName4)
                                    .addComponent(CustomerName5)
                                    .addComponent(CustomerName6))
                                .addGap(28, 28, 28)
                                .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(InvoicePaymentPlanTaken)
                                    .addComponent(InvoiceTotalDiscount))))
                        .addGap(33, 33, 33)
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(CustomerName7)
                            .addComponent(CustomerName8)
                            .addComponent(CustomerName9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(InvoicePartialPeriod)
                            .addComponent(InvoicePartialCostPerDay)
                            .addComponent(InvoiceProratedCost))
                        .addGap(32, 32, 32)
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(InitialCost, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(EstimatedInvoiceonyour))
                        .addGroup(PanelInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelInvoiceLayout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jLabel8)))))
                .addGap(94, 94, 94))
        );

        jLabel1.setFont(new java.awt.Font("Serif", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Estimated Invoice");

        jLabel2.setFont(new java.awt.Font("Serif", 0, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Application Number");

        BillingStartHere.setFont(new java.awt.Font("Serif", 0, 13)); // NOI18N
        BillingStartHere.setForeground(new java.awt.Color(255, 255, 255));
        BillingStartHere.setText("Billing Start  Date");

        jLabel4.setFont(new java.awt.Font("Serif", 0, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Initial Due Date");

        jLabel5.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("000001");

        BillingStartDateHere.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        BillingStartDateHere.setForeground(new java.awt.Color(255, 255, 255));
        BillingStartDateHere.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BillingStartDateHere.setText("April 5, 2026");

        jLabel7.setFont(new java.awt.Font("Serif", 0, 11)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("April 22, 2026");

        javax.swing.GroupLayout ColoredBG2Layout = new javax.swing.GroupLayout(ColoredBG2);
        ColoredBG2.setLayout(ColoredBG2Layout);
        ColoredBG2Layout.setHorizontalGroup(
            ColoredBG2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ColoredBG2Layout.createSequentialGroup()
                .addGroup(ColoredBG2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(ColoredBG2Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addGap(46, 46, 46)
                        .addComponent(BillingStartHere)
                        .addGap(53, 53, 53))
                    .addGroup(ColoredBG2Layout.createSequentialGroup()
                        .addGap(98, 98, 98)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BillingStartDateHere)
                        .addGap(65, 65, 65)))
                .addGroup(ColoredBG2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(ColoredBG2Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel7))
                    .addComponent(jLabel4))
                .addGap(87, 87, 87))
            .addGroup(ColoredBG2Layout.createSequentialGroup()
                .addGroup(ColoredBG2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ColoredBG2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(PanelInvoice, javax.swing.GroupLayout.PREFERRED_SIZE, 518, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(ColoredBG2Layout.createSequentialGroup()
                        .addGap(172, 172, 172)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        ColoredBG2Layout.setVerticalGroup(
            ColoredBG2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ColoredBG2Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jLabel1)
                .addGroup(ColoredBG2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ColoredBG2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BillingStartHere)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(ColoredBG2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BillingStartDateHere)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18))
                    .addGroup(ColoredBG2Layout.createSequentialGroup()
                        .addGroup(ColoredBG2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(ColoredBG2Layout.createSequentialGroup()
                                .addGap(7, 7, 7)
                                .addComponent(jLabel4))
                            .addGroup(ColoredBG2Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel5)))
                        .addGap(18, 18, 18)))
                .addComponent(PanelInvoice, javax.swing.GroupLayout.PREFERRED_SIZE, 547, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout BG1Layout = new javax.swing.GroupLayout(BG1);
        BG1.setLayout(BG1Layout);
        BG1Layout.setHorizontalGroup(
            BG1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BG1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ColoredBG2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        BG1Layout.setVerticalGroup(
            BG1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, BG1Layout.createSequentialGroup()
                .addContainerGap(13, Short.MAX_VALUE)
                .addComponent(ColoredBG2, javax.swing.GroupLayout.PREFERRED_SIZE, 659, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(BG1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(BG1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        java.awt.EventQueue.invokeLater(() -> new InitialInvoice().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel BG1;
    private javax.swing.JLabel BillingStartDateHere;
    private javax.swing.JLabel BillingStartHere;
    private javax.swing.JPanel ColoredBG2;
    private javax.swing.JLabel CustomerName3;
    private javax.swing.JLabel CustomerName4;
    private javax.swing.JLabel CustomerName5;
    private javax.swing.JLabel CustomerName6;
    private javax.swing.JLabel CustomerName7;
    private javax.swing.JLabel CustomerName8;
    private javax.swing.JLabel CustomerName9;
    private javax.swing.JLabel EstimatedInvoiceonyour;
    private javax.swing.JLabel EstimatedInvoiceonyour1;
    private javax.swing.JLabel InitialCost;
    private javax.swing.JLabel InvoiceContactNumber;
    private javax.swing.JLabel InvoiceCost;
    private javax.swing.JLabel InvoiceCurrentLocation;
    private javax.swing.JLabel InvoiceCustomerName;
    private javax.swing.JLabel InvoiceDateOfSettlement;
    private javax.swing.JLabel InvoiceEmailAddress;
    private javax.swing.JLabel InvoiceEmploymentStatus;
    private javax.swing.JLabel InvoicePartialCostPerDay;
    private javax.swing.JLabel InvoicePartialPeriod;
    private javax.swing.JLabel InvoicePaymentPlanTaken;
    private javax.swing.JLabel InvoiceProratedCost;
    private javax.swing.JLabel InvoiceSalaryRange;
    private javax.swing.JLabel InvoiceSpecialSectorStatus;
    private javax.swing.JLabel InvoiceTotalDiscount;
    private javax.swing.JLabel InvoiceUnitTypeTaken;
    private javax.swing.JPanel PanelInvoice;
    private javax.swing.JPanel QREstimatedInvoice;
    private javax.swing.JLabel SubsequentBillCost;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    // End of variables declaration//GEN-END:variables
}
