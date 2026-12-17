import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/*
 * RideRentGUI.java
 * ----------------
 * The complete Swing window of RideRent.
 *
 * Layout idea:
 *   - LEFT  : a green sidebar with navigation buttons
 *   - RIGHT : a "content panel" that uses CardLayout. Each page (Dashboard,
 *             Vehicles, Customers, ...) is one "card". Clicking a sidebar button
 *             shows that card.
 *
 * This class "extends JFrame" (Inheritance from Swing) and "implements ActionListener"
 * so that ONE method, actionPerformed(), handles every button click.
 *
 * The GUI never changes the data lists directly. It calls methods of RentalSystem.
 */
public class RideRentGUI extends JFrame implements ActionListener {

    // ===================== COLOURS (green and cream theme) =====================
    private final Color SIDEBAR_GREEN = new Color(22, 66, 44);
    private final Color PRIMARY_GREEN = new Color(46, 125, 80);
    private final Color LIGHT_GREEN = new Color(218, 236, 212);
    private final Color CREAM = new Color(250, 246, 234);
    private final Color CARD_WHITE = new Color(255, 253, 247);
    private final Color BORDER_COLOR = new Color(226, 218, 194);
    private final Color TEXT_DARK = new Color(35, 45, 38);
    private final Color TEXT_GREY = new Color(115, 115, 100);
    private final Color GOLD = new Color(201, 162, 58);
    private final Color ORANGE = new Color(214, 128, 38);
    private final Color RED = new Color(186, 64, 52);
    private final Color TEAL = new Color(38, 124, 128);

    // ===================== FONTS =====================
    private final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 26);
    private final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font HEADING_FONT = new Font("Segoe UI", Font.BOLD, 17);
    private final Font NORMAL_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font BOLD_FONT = new Font("Segoe UI", Font.BOLD, 14);
    private final Font BILL_FONT = new Font("Monospaced", Font.PLAIN, 14);

    // The object that holds all data and logic
    private RentalSystem system;

    // CardLayout lets us switch between pages
    private CardLayout cardLayout;
    private JPanel contentPanel;

    // ---------- Sidebar buttons ----------
    private JButton btnDashboard, btnVehicles, btnCustomers, btnBooking, btnHistory, btnReturn, btnAdmin;
    private JButton[] navButtons;

    // ---------- Dashboard ----------
    private JLabel lblTotalVehicles, lblAvailable, lblActive, lblCompleted;
    private DefaultTableModel recentModel;
    private JButton btnQuickBook, btnQuickCustomer, btnQuickReturn;

    // ---------- Vehicles page ----------
    private JPanel vehicleCardsPanel;
    private JComboBox<String> cmbVehicleFilter;
    private JLabel lblVehicleCount;

    // ---------- Customers page ----------
    private JTextField txtCustName, txtCustPhone, txtCustLicence;
    private JButton btnRegister, btnClearCustomer, btnViewCustomer;
    private DefaultTableModel customerModel;
    private JTable customerTable;

    // ---------- Booking page ----------
    private JComboBox<Customer> cmbBookCustomer;
    private JComboBox<Vehicle> cmbBookVehicle;
    private JComboBox<String> cmbLocation;
    private JTextField txtHours;
    private JButton btnCalculate, btnConfirmBooking;
    private JLabel lblSumCustomer, lblSumVehicle, lblSumType, lblSumLocation, lblSumRate, lblSumHours, lblEstimate;

    // ---------- Booking history page ----------
    private DefaultTableModel historyModel;
    private JTable historyTable;
    private JComboBox<String> cmbHistoryFilter;
    private JButton btnViewBill;
    private JLabel lblHistoryCount;

    // ---------- Return page ----------
    private JComboBox<Booking> cmbReturnBooking;
    private JTextField txtExtraKm, txtLateHours, txtDamage, txtFine;
    private JButton btnCalculateBill, btnConfirmReturn;
    private JTextArea txtBillArea;

    // ---------- Admin page ----------
    private CardLayout adminLayout;
    private JPanel adminContainer;
    private boolean adminLoggedIn = false;
    private JTextField txtAdminUser;
    private JPasswordField txtAdminPass;
    private JButton btnLogin, btnLogout;
    private JLabel lblRevenue, lblTotalCustomers, lblTotalBookings, lblMaintenance;
    private JTextField txtNewVehicleName;
    private JComboBox<String> cmbNewVehicleType;
    private JButton btnAddVehicle, btnRemoveVehicle, btnToggleStatus;
    private DefaultTableModel adminVehicleModel, adminBookingModel, adminCustomerModel;
    private JTable adminVehicleTable;
    private JComboBox<String> cmbAdminBookingFilter;

    // =====================================================================
    //                              CONSTRUCTOR
    // =====================================================================
    public RideRentGUI() {
        system = new RentalSystem();

        setTitle("RideRent - Vehicle Rental Management System");
        setSize(1280, 800);
        setMinimumSize(new Dimension(1150, 720));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);   // open in the centre of the screen
        setLayout(new BorderLayout());

        // Left side: sidebar
        add(createSidebar(), BorderLayout.WEST);

        // Right side: all pages inside a CardLayout
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.add(createDashboardPage(), "Dashboard");
        contentPanel.add(createVehiclesPage(), "Vehicles");
        contentPanel.add(createCustomersPage(), "Customers");
        contentPanel.add(createBookingPage(), "Booking");
        contentPanel.add(createHistoryPage(), "History");
        contentPanel.add(createReturnPage(), "Return");
        contentPanel.add(createAdminPage(), "Admin");
        add(contentPanel, BorderLayout.CENTER);

        showPage("Dashboard");
        setVisible(true);
    }

    // =====================================================================
    //                     SMALL HELPER METHODS FOR DESIGN
    // =====================================================================

    // A normal coloured button
    private JButton createButton(String text, Color background) {
        JButton button = new JButton(text);
        button.setFont(BOLD_FONT);
        button.setBackground(background);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 18, 10, 18));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(this);
        return button;
    }

    // A button for the sidebar
    private JButton createSidebarButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setForeground(CREAM);
        button.setBackground(SIDEBAR_GREEN);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 22, 12, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(this);
        return button;
    }

    // Each page has the same padding and cream background
    private JPanel createPagePanel() {
        JPanel page = new JPanel(new BorderLayout(0, 10));
        page.setBackground(CREAM);
        page.setBorder(new EmptyBorder(26, 30, 26, 30));
        return page;
    }

    // Big title + small subtitle shown at the top of every page
    private JPanel createHeader(String title, String subtitle) {
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(CREAM);
        header.setBorder(new EmptyBorder(0, 0, 12, 0));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(TITLE_FONT);
        lblTitle.setForeground(SIDEBAR_GREEN);

        JLabel lblSubtitle = new JLabel(subtitle);
        lblSubtitle.setFont(SUBTITLE_FONT);
        lblSubtitle.setForeground(TEXT_GREY);

        header.add(lblTitle);
        header.add(lblSubtitle);
        return header;
    }

    // A white "card" box with a border and an optional heading
    private JPanel createCardBox(String heading) {
        JPanel box = new JPanel(new BorderLayout(0, 12));
        box.setBackground(CARD_WHITE);
        box.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(18, 20, 18, 20)));

        if (heading != null) {
            JLabel lblHeading = new JLabel(heading);
            lblHeading.setFont(HEADING_FONT);
            lblHeading.setForeground(SIDEBAR_GREEN);
            box.add(lblHeading, BorderLayout.NORTH);
        }
        return box;
    }

    // A summary card used on dashboards (title + big number)
    private JPanel createStatCard(String title, JLabel valueLabel, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(CARD_WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                BorderFactory.createCompoundBorder(
                        new MatteBorder(0, 6, 0, 0, accent),
                        new EmptyBorder(16, 18, 16, 18))));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTitle.setForeground(TEXT_GREY);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        valueLabel.setForeground(accent);

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    // Grey label placed above a text field
    private JLabel createFormLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(BOLD_FONT);
        label.setForeground(TEXT_DARK);
        return label;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        styleInput(field);
        return field;
    }

    // Same look for text fields and drop-down lists
    private void styleInput(JComponent input) {
        input.setFont(NORMAL_FONT);
        input.setBackground(Color.WHITE);
        input.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(6, 8, 6, 8)));
        input.setPreferredSize(new Dimension(200, 36));
    }

    private void styleComboBox(JComboBox<?> combo) {
        combo.setFont(NORMAL_FONT);
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(200, 36));
    }

    // Gives every table the same professional style
    private void styleTable(JTable table) {
        table.setFont(NORMAL_FONT);
        table.setRowHeight(32);
        table.setGridColor(BORDER_COLOR);
        table.setShowVerticalLines(false);
        table.setSelectionBackground(LIGHT_GREEN);
        table.setSelectionForeground(TEXT_DARK);
        table.setBackground(Color.WHITE);
        table.setDefaultEditor(Object.class, null);   // cells cannot be edited

        // Centre the text inside every cell
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Object.class, center);

        JTableHeader header = table.getTableHeader();
        header.setFont(BOLD_FONT);
        header.setBackground(PRIMARY_GREEN);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(100, 36));
        header.setReorderingAllowed(false);
    }

    private JScrollPane createScrollPane(JTable table) {
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(BORDER_COLOR, 1));
        scroll.getViewport().setBackground(Color.WHITE);
        return scroll;
    }

    // One row in a summary box:  "Title ........ Value"
    private JPanel createInfoRow(String title, JLabel valueLabel) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(CARD_WHITE);
        row.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 1, 0, BORDER_COLOR),
                new EmptyBorder(8, 2, 8, 2)));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(NORMAL_FONT);
        lblTitle.setForeground(TEXT_GREY);

        valueLabel.setFont(BOLD_FONT);
        valueLabel.setForeground(TEXT_DARK);
        valueLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        valueLabel.setBorder(new EmptyBorder(0, 0, 0, 6));

        row.add(lblTitle, BorderLayout.WEST);
        row.add(valueLabel, BorderLayout.CENTER);
        return row;
    }

    // Shows a text (bill / slip) in a pop-up window
    private void showTextDialog(String title, String text) {
        JTextArea area = new JTextArea(text);
        area.setFont(BILL_FONT);
        area.setEditable(false);
        area.setBackground(CARD_WHITE);
        area.setBorder(new EmptyBorder(10, 10, 10, 10));
        JOptionPane.showMessageDialog(this, area, title, JOptionPane.PLAIN_MESSAGE);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "RideRent", JOptionPane.INFORMATION_MESSAGE);
    }

    // Formats money as "Rs. 1500.00"
    private String money(double amount) {
        return "Rs. " + String.format("%.2f", amount);
    }

    // Reads a whole number from a text field.
    // Empty field -> 0, invalid or negative number -> -1
    private int readNumber(JTextField field) {
        String text = field.getText().trim();
        if (text.equals("")) {
            return 0;
        }
        try {
            int value = Integer.parseInt(text);
            if (value < 0) {
                return -1;
            }
            return value;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Removes extra spaces and the "|" symbol (because "|" is used in our files)
    private String cleanText(String text) {
        return text.trim().replace("|", "");
    }

    // =====================================================================
    //                               SIDEBAR
    // =====================================================================
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(SIDEBAR_GREEN);
        sidebar.setPreferredSize(new Dimension(235, 0));

        // ----- Logo -----
        JPanel logoPanel = new JPanel(new GridLayout(2, 1));
        logoPanel.setBackground(SIDEBAR_GREEN);
        logoPanel.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 1, 0, new Color(60, 100, 75)),
                new EmptyBorder(28, 24, 22, 10)));

        JLabel lblLogo = new JLabel("RideRent");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblLogo.setForeground(CREAM);

        JLabel lblTagline = new JLabel("Vehicle Rental Management");
        lblTagline.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblTagline.setForeground(GOLD);

        logoPanel.add(lblLogo);
        logoPanel.add(lblTagline);

        // ----- Menu buttons -----
        btnDashboard = createSidebarButton("Dashboard");
        btnVehicles = createSidebarButton("Vehicles");
        btnCustomers = createSidebarButton("Customers");
        btnBooking = createSidebarButton("Book a Vehicle");
        btnHistory = createSidebarButton("Booking History");
        btnReturn = createSidebarButton("Return Vehicle");
        btnAdmin = createSidebarButton("Admin Panel");

        navButtons = new JButton[] { btnDashboard, btnVehicles, btnCustomers, btnBooking,
                btnHistory, btnReturn, btnAdmin };

        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 6));
        menu.setBackground(SIDEBAR_GREEN);
        menu.setBorder(new EmptyBorder(20, 12, 10, 12));

        JLabel lblMenu = new JLabel("  MAIN MENU");
        lblMenu.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblMenu.setForeground(new Color(150, 185, 160));
        menu.add(lblMenu);

        for (int i = 0; i < navButtons.length; i++) {
            menu.add(navButtons[i]);
        }

        JPanel menuWrapper = new JPanel(new BorderLayout());
        menuWrapper.setBackground(SIDEBAR_GREEN);
        menuWrapper.add(menu, BorderLayout.NORTH);

        // ----- Footer -----
        JLabel lblFooter = new JLabel("RideRent v1.0  |  OOP Project", SwingConstants.CENTER);
        lblFooter.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblFooter.setForeground(new Color(150, 185, 160));
        lblFooter.setBorder(new EmptyBorder(10, 0, 16, 0));

        sidebar.add(logoPanel, BorderLayout.NORTH);
        sidebar.add(menuWrapper, BorderLayout.CENTER);
        sidebar.add(lblFooter, BorderLayout.SOUTH);
        return sidebar;
    }

    // Highlights the sidebar button of the page that is open
    private void setActiveButton(JButton activeButton) {
        for (int i = 0; i < navButtons.length; i++) {
            navButtons[i].setBackground(SIDEBAR_GREEN);
            navButtons[i].setBorder(new EmptyBorder(12, 22, 12, 10));
        }
        activeButton.setBackground(PRIMARY_GREEN);
        activeButton.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 5, 0, 0, GOLD),
                new EmptyBorder(12, 17, 12, 10)));
    }

    // Refreshes a page with the latest data and then shows it
    private void showPage(String pageName) {
        if (pageName.equals("Dashboard")) {
            refreshDashboard();
            setActiveButton(btnDashboard);
        } else if (pageName.equals("Vehicles")) {
            refreshVehicleCards();
            setActiveButton(btnVehicles);
        } else if (pageName.equals("Customers")) {
            refreshCustomerTable();
            setActiveButton(btnCustomers);
        } else if (pageName.equals("Booking")) {
            refreshBookingPage();
            setActiveButton(btnBooking);
        } else if (pageName.equals("History")) {
            refreshHistoryTable();
            setActiveButton(btnHistory);
        } else if (pageName.equals("Return")) {
            refreshReturnPage();
            setActiveButton(btnReturn);
        } else if (pageName.equals("Admin")) {
            if (adminLoggedIn) {
                refreshAdminPanel();
                adminLayout.show(adminContainer, "Panel");
            } else {
                adminLayout.show(adminContainer, "Login");
            }
            setActiveButton(btnAdmin);
        }
        cardLayout.show(contentPanel, pageName);
    }

    // =====================================================================
    //                            1. DASHBOARD
    // =====================================================================
    private JPanel createDashboardPage() {
        JPanel page = createPagePanel();
        page.add(createHeader("Welcome to RideRent",
                "Your complete vehicle rental dashboard  |  " + system.getCurrentDate()), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setBackground(CREAM);

        // ----- 4 summary cards -----
        lblTotalVehicles = new JLabel("0");
        lblAvailable = new JLabel("0");
        lblActive = new JLabel("0");
        lblCompleted = new JLabel("0");

        JPanel stats = new JPanel(new GridLayout(1, 4, 18, 0));
        stats.setBackground(CREAM);
        stats.add(createStatCard("TOTAL VEHICLES", lblTotalVehicles, PRIMARY_GREEN));
        stats.add(createStatCard("AVAILABLE VEHICLES", lblAvailable, TEAL));
        stats.add(createStatCard("ACTIVE BOOKINGS", lblActive, ORANGE));
        stats.add(createStatCard("COMPLETED BOOKINGS", lblCompleted, GOLD));
        center.add(stats, BorderLayout.NORTH);

        // ----- Rate chart and recent bookings -----
        JPanel bottom = new JPanel(new GridLayout(1, 2, 20, 0));
        bottom.setBackground(CREAM);
        bottom.add(createRateChartBox());

        JPanel recentBox = createCardBox("Recent Bookings");
        recentModel = new DefaultTableModel(new String[] { "Booking ID", "Customer", "Vehicle", "Status" }, 0);
        JTable recentTable = new JTable(recentModel);
        styleTable(recentTable);
        recentBox.add(createScrollPane(recentTable), BorderLayout.CENTER);
        bottom.add(recentBox);

        center.add(bottom, BorderLayout.CENTER);

        // ----- Quick action buttons -----
        JPanel quickPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        quickPanel.setBackground(CREAM);
        btnQuickBook = createButton("+  New Booking", PRIMARY_GREEN);
        btnQuickCustomer = createButton("Register Customer", TEAL);
        btnQuickReturn = createButton("Return a Vehicle", ORANGE);
        quickPanel.add(btnQuickBook);
        quickPanel.add(new JLabel("   "));
        quickPanel.add(btnQuickCustomer);
        quickPanel.add(new JLabel("   "));
        quickPanel.add(btnQuickReturn);
        center.add(quickPanel, BorderLayout.SOUTH);

        page.add(center, BorderLayout.CENTER);
        return page;
    }

    // Rate chart table. It is filled using one object of each child class.
    private JPanel createRateChartBox() {
        JPanel rateBox = createCardBox("Rental Rate Chart (per hour)");

        DefaultTableModel rateModel = new DefaultTableModel(
                new String[] { "Vehicle Type", "City Rate", "Village Rate" }, 0);

        // POLYMORPHISM: an array of the parent type holding different child objects.
        // getType(), getCityRate() and getVillageRate() run the child's own version.
        Vehicle[] samples = { new Car("", "", 5), new Car("", "", 7), new Bike("", ""), new Scooty("", "") };
        for (int i = 0; i < samples.length; i++) {
            rateModel.addRow(new Object[] { samples[i].getType(),
                    "Rs. " + samples[i].getCityRate(), "Rs. " + samples[i].getVillageRate() });
        }

        JTable rateTable = new JTable(rateModel);
        styleTable(rateTable);
        rateBox.add(createScrollPane(rateTable), BorderLayout.CENTER);

        JLabel lblExtra = new JLabel("Extra km: Rs." + Payment.EXTRA_KM_RATE + "/km     Late return: Rs."
                + Payment.LATE_HOUR_RATE + "/hour");
        lblExtra.setFont(BOLD_FONT);
        lblExtra.setForeground(TEXT_GREY);
        rateBox.add(lblExtra, BorderLayout.SOUTH);
        return rateBox;
    }

    private void refreshDashboard() {
        lblTotalVehicles.setText("" + system.getTotalVehicles());
        lblAvailable.setText("" + system.getAvailableCount());
        lblActive.setText("" + system.getActiveCount());
        lblCompleted.setText("" + system.getCompletedCount());

        // Show the latest 6 bookings (newest first)
        recentModel.setRowCount(0);
        ArrayList<Booking> bookings = system.getBookings();
        int shown = 0;
        for (int i = bookings.size() - 1; i >= 0 && shown < 6; i--) {
            Booking b = bookings.get(i);
            recentModel.addRow(new Object[] { b.getBookingId(), b.getCustomerName(), b.getVehicleName(), b.getStatus() });
            shown++;
        }
    }

    // =====================================================================
    //                          2. VEHICLES PAGE
    // =====================================================================
    private JPanel createVehiclesPage() {
        JPanel page = createPagePanel();

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(CREAM);
        top.add(createHeader("Our Fleet", "Browse all vehicles with their rates and live availability"),
                BorderLayout.NORTH);

        // Filter bar
        JPanel filterBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        filterBar.setBackground(CREAM);
        filterBar.add(createFormLabel("Filter by type:   "));
        cmbVehicleFilter = new JComboBox<String>(
                new String[] { "All Vehicles", "5-Seater Car", "7-Seater Car", "Bike", "Scooty" });
        styleComboBox(cmbVehicleFilter);
        cmbVehicleFilter.addActionListener(this);
        filterBar.add(cmbVehicleFilter);
        lblVehicleCount = new JLabel();
        lblVehicleCount.setFont(NORMAL_FONT);
        lblVehicleCount.setForeground(TEXT_GREY);
        filterBar.add(new JLabel("      "));
        filterBar.add(lblVehicleCount);
        filterBar.setBorder(new EmptyBorder(0, 0, 14, 0));
        top.add(filterBar, BorderLayout.SOUTH);

        page.add(top, BorderLayout.NORTH);

        // Grid of vehicle cards, 3 per row
        vehicleCardsPanel = new JPanel(new GridLayout(0, 3, 18, 18));
        vehicleCardsPanel.setBackground(CREAM);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(CREAM);
        wrapper.add(vehicleCardsPanel, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        page.add(scroll, BorderLayout.CENTER);
        return page;
    }

    // Creates one vehicle "card"
    private JPanel createVehicleCard(Vehicle v) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_WHITE);
        card.setBorder(new LineBorder(BORDER_COLOR, 1, true));

        // ----- Coloured banner on top showing the type -----
        Color bannerColor = PRIMARY_GREEN;
        if (v.getType().equals("7-Seater Car")) {
            bannerColor = SIDEBAR_GREEN;
        } else if (v.getType().equals("Bike")) {
            bannerColor = TEAL;
        } else if (v.getType().equals("Scooty")) {
            bannerColor = new Color(120, 140, 60);
        }

        JPanel banner = new JPanel(new BorderLayout());
        banner.setBackground(bannerColor);
        banner.setBorder(new EmptyBorder(14, 16, 14, 16));
        JLabel lblType = new JLabel(v.getType().toUpperCase());
        lblType.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblType.setForeground(Color.WHITE);
        JLabel lblId = new JLabel(v.getVehicleId());
        lblId.setFont(BOLD_FONT);
        lblId.setForeground(CREAM);
        banner.add(lblType, BorderLayout.WEST);
        banner.add(lblId, BorderLayout.EAST);

        // ----- Details -----
        JPanel body = new JPanel(new GridLayout(0, 1, 0, 4));
        body.setBackground(CARD_WHITE);
        body.setBorder(new EmptyBorder(12, 16, 8, 16));

        JLabel lblName = new JLabel(v.getName());
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblName.setForeground(TEXT_DARK);

        JLabel lblDesc = new JLabel(v.getDescription());
        lblDesc.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblDesc.setForeground(TEXT_GREY);

        JLabel lblCity = new JLabel("City rate:  Rs. " + v.getCityRate() + " / hour");
        lblCity.setFont(NORMAL_FONT);
        JLabel lblVillage = new JLabel("Village rate:  Rs. " + v.getVillageRate() + " / hour");
        lblVillage.setFont(NORMAL_FONT);

        body.add(lblName);
        body.add(lblDesc);
        body.add(lblCity);
        body.add(lblVillage);

        // ----- Status badge -----
        Color statusColor = PRIMARY_GREEN;
        if (v.getStatus().equals("Booked")) {
            statusColor = ORANGE;
        } else if (v.getStatus().equals("Maintenance")) {
            statusColor = RED;
        }
        JLabel lblStatus = new JLabel(v.getStatus().toUpperCase(), SwingConstants.CENTER);
        lblStatus.setOpaque(true);
        lblStatus.setBackground(statusColor);
        lblStatus.setForeground(Color.WHITE);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblStatus.setBorder(new EmptyBorder(5, 12, 5, 12));

        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 10));
        statusPanel.setBackground(CARD_WHITE);
        statusPanel.add(lblStatus);

        card.add(banner, BorderLayout.NORTH);
        card.add(body, BorderLayout.CENTER);
        card.add(statusPanel, BorderLayout.SOUTH);
        return card;
    }

    private void refreshVehicleCards() {
        vehicleCardsPanel.removeAll();
        String filter = (String) cmbVehicleFilter.getSelectedItem();
        ArrayList<Vehicle> vehicles = system.getVehicles();
        int count = 0;

        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            if (filter.equals("All Vehicles") || v.getType().equals(filter)) {
                vehicleCardsPanel.add(createVehicleCard(v));
                count++;
            }
        }
        lblVehicleCount.setText("Showing " + count + " vehicle(s)   |   " + system.getAvailableCount() + " available now");

        // Tell Swing to redraw the panel
        vehicleCardsPanel.revalidate();
        vehicleCardsPanel.repaint();
    }

    // =====================================================================
    //                          3. CUSTOMERS PAGE
    // =====================================================================
    private JPanel createCustomersPage() {
        JPanel page = createPagePanel();
        page.add(createHeader("Customer Management", "Register new customers and view all customer details"),
                BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(20, 0));
        center.setBackground(CREAM);

        // ----- Registration form (left) -----
        JPanel formBox = createCardBox("Register New Customer");

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 6));
        form.setBackground(CARD_WHITE);
        txtCustName = createTextField();
        txtCustPhone = createTextField();
        txtCustLicence = createTextField();
        form.add(createFormLabel("Full Name"));
        form.add(txtCustName);
        form.add(createFormLabel("Phone Number (10 digits)"));
        form.add(txtCustPhone);
        form.add(createFormLabel("Driving Licence Number"));
        form.add(txtCustLicence);
        form.add(new JLabel(" "));

        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.setBackground(CARD_WHITE);
        btnRegister = createButton("Register", PRIMARY_GREEN);
        btnClearCustomer = createButton("Clear", TEXT_GREY);
        buttons.add(btnRegister);
        buttons.add(btnClearCustomer);
        form.add(buttons);

        formBox.add(form, BorderLayout.CENTER);
        JPanel formWrapper = new JPanel(new BorderLayout());
        formWrapper.setBackground(CREAM);
        formWrapper.setPreferredSize(new Dimension(350, 0));   // fixed width for the form
        formWrapper.add(formBox, BorderLayout.NORTH);
        center.add(formWrapper, BorderLayout.WEST);

        // ----- Customer table (right) -----
        JPanel tableBox = createCardBox("All Registered Customers");
        customerModel = new DefaultTableModel(
                new String[] { "Customer ID", "Name", "Phone", "Licence Number", "Bookings" }, 0);
        customerTable = new JTable(customerModel);
        styleTable(customerTable);
        customerTable.getColumnModel().getColumn(3).setPreferredWidth(170);   // wider licence column
        tableBox.add(createScrollPane(customerTable), BorderLayout.CENTER);

        JPanel tableButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        tableButtons.setBackground(CARD_WHITE);
        btnViewCustomer = createButton("View Customer Details", TEAL);
        tableButtons.add(btnViewCustomer);
        tableBox.add(tableButtons, BorderLayout.SOUTH);

        center.add(tableBox, BorderLayout.CENTER);
        page.add(center, BorderLayout.CENTER);
        return page;
    }

    private void refreshCustomerTable() {
        customerModel.setRowCount(0);
        ArrayList<Customer> customers = system.getCustomers();
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            customerModel.addRow(new Object[] { c.getCustomerId(), c.getName(), c.getPhone(),
                    c.getLicenceNumber(), system.countBookingsOfCustomer(c.getCustomerId()) });
        }
    }

    private void registerCustomer() {
        String name = cleanText(txtCustName.getText());
        String phone = cleanText(txtCustPhone.getText());
        String licence = cleanText(txtCustLicence.getText()).toUpperCase();

        // ----- Validation -----
        if (name.equals("") || phone.equals("") || licence.equals("")) {
            showError("Please fill in all the fields.");
            return;
        }
        if (phone.length() != 10) {
            showError("Phone number must have exactly 10 digits.");
            return;
        }
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                showError("Phone number must contain only digits.");
                return;
            }
        }
        if (licence.length() < 6) {
            showError("Please enter a valid driving licence number.");
            return;
        }
        if (system.isLicenceRegistered(licence)) {
            showError("A customer with this licence number is already registered.");
            return;
        }

        Customer customer = system.registerCustomer(name, phone, licence);
        showInfo("Customer registered successfully!\nCustomer ID: " + customer.getCustomerId());
        clearCustomerForm();
        refreshCustomerTable();
    }

    private void clearCustomerForm() {
        txtCustName.setText("");
        txtCustPhone.setText("");
        txtCustLicence.setText("");
    }

    private void viewCustomerDetails() {
        int row = customerTable.getSelectedRow();
        if (row == -1) {
            showError("Please select a customer from the table.");
            return;
        }
        String id = (String) customerModel.getValueAt(row, 0);
        Customer c = system.findCustomer(id);
        if (c == null) {
            return;
        }

        String details = "";
        details += "==========================================\n";
        details += "           CUSTOMER DETAILS\n";
        details += "==========================================\n";
        details += "Customer ID    : " + c.getCustomerId() + "\n";
        details += "Name           : " + c.getName() + "\n";
        details += "Phone          : " + c.getPhone() + "\n";
        details += "Licence No.    : " + c.getLicenceNumber() + "\n";
        details += "------------------------------------------\n";
        details += "Booking history:\n";

        ArrayList<Booking> bookings = system.getBookings();
        int count = 0;
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            if (b.getCustomerId().equals(c.getCustomerId())) {
                details += "  " + b.getBookingId() + "  " + b.getVehicleName() + "  (" + b.getStatus() + ")\n";
                count++;
            }
        }
        if (count == 0) {
            details += "  No bookings yet.\n";
        }
        details += "==========================================\n";
        showTextDialog("Customer Details", details);
    }

    // =====================================================================
    //                           4. BOOKING PAGE
    // =====================================================================
    private JPanel createBookingPage() {
        JPanel page = createPagePanel();
        page.add(createHeader("Book a Vehicle", "Choose a customer and vehicle, check the rent and confirm"),
                BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(20, 0));
        center.setBackground(CREAM);

        // ----- Booking form (left) -----
        JPanel formBox = createCardBox("Booking Details");

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 6));
        form.setBackground(CARD_WHITE);

        cmbBookCustomer = new JComboBox<Customer>();
        cmbBookVehicle = new JComboBox<Vehicle>();
        cmbLocation = new JComboBox<String>(new String[] { "City", "Village" });
        txtHours = createTextField();
        styleComboBox(cmbBookCustomer);
        styleComboBox(cmbBookVehicle);
        styleComboBox(cmbLocation);

        form.add(createFormLabel("Select Customer"));
        form.add(cmbBookCustomer);
        form.add(createFormLabel("Select Available Vehicle"));
        form.add(cmbBookVehicle);
        form.add(createFormLabel("Rental Location"));
        form.add(cmbLocation);
        form.add(createFormLabel("Rental Duration (hours)"));
        form.add(txtHours);
        form.add(new JLabel(" "));

        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.setBackground(CARD_WHITE);
        btnCalculate = createButton("Calculate Rent", TEAL);
        btnConfirmBooking = createButton("Confirm Booking", PRIMARY_GREEN);
        buttons.add(btnCalculate);
        buttons.add(btnConfirmBooking);
        form.add(buttons);

        formBox.add(form, BorderLayout.CENTER);
        JPanel formWrapper = new JPanel(new BorderLayout());
        formWrapper.setBackground(CREAM);
        formWrapper.setPreferredSize(new Dimension(380, 0));   // fixed width for the form
        formWrapper.add(formBox, BorderLayout.NORTH);
        center.add(formWrapper, BorderLayout.WEST);

        // ----- Rent summary (right) -----
        JPanel summaryBox = createCardBox("Rent Summary");
        JPanel rows = new JPanel(new GridLayout(0, 1));
        rows.setBackground(CARD_WHITE);

        lblSumCustomer = new JLabel("-");
        lblSumVehicle = new JLabel("-");
        lblSumType = new JLabel("-");
        lblSumLocation = new JLabel("-");
        lblSumRate = new JLabel("-");
        lblSumHours = new JLabel("-");
        rows.add(createInfoRow("Customer", lblSumCustomer));
        rows.add(createInfoRow("Vehicle", lblSumVehicle));
        rows.add(createInfoRow("Vehicle Type", lblSumType));
        rows.add(createInfoRow("Location", lblSumLocation));
        rows.add(createInfoRow("Rate per Hour", lblSumRate));
        rows.add(createInfoRow("Rental Hours", lblSumHours));

        // Big green box with the estimated total
        JPanel totalPanel = new JPanel(new BorderLayout());
        totalPanel.setBackground(LIGHT_GREEN);
        totalPanel.setBorder(new EmptyBorder(18, 20, 18, 20));
        JLabel lblTotalTitle = new JLabel("ESTIMATED RENT");
        lblTotalTitle.setFont(BOLD_FONT);
        lblTotalTitle.setForeground(SIDEBAR_GREEN);
        lblEstimate = new JLabel("Rs. 0.00");
        lblEstimate.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblEstimate.setForeground(SIDEBAR_GREEN);
        totalPanel.add(lblTotalTitle, BorderLayout.WEST);
        totalPanel.add(lblEstimate, BorderLayout.EAST);

        JLabel lblNote = new JLabel("Note: extra km (Rs.15/km), late return (Rs.100/hour), damage and fines are added at return.");
        lblNote.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblNote.setForeground(TEXT_GREY);

        JPanel summaryContent = new JPanel(new BorderLayout(0, 16));
        summaryContent.setBackground(CARD_WHITE);
        summaryContent.add(rows, BorderLayout.NORTH);
        summaryContent.add(totalPanel, BorderLayout.CENTER);
        summaryContent.add(lblNote, BorderLayout.SOUTH);

        summaryBox.add(summaryContent, BorderLayout.CENTER);
        JPanel summaryWrapper = new JPanel(new BorderLayout());
        summaryWrapper.setBackground(CREAM);
        summaryWrapper.add(summaryBox, BorderLayout.NORTH);
        center.add(summaryWrapper, BorderLayout.CENTER);

        page.add(center, BorderLayout.CENTER);
        return page;
    }

    // Reloads the drop-down lists with the latest customers and available vehicles
    private void refreshBookingPage() {
        cmbBookCustomer.removeAllItems();
        ArrayList<Customer> customers = system.getCustomers();
        for (int i = 0; i < customers.size(); i++) {
            cmbBookCustomer.addItem(customers.get(i));
        }

        cmbBookVehicle.removeAllItems();
        ArrayList<Vehicle> available = system.getAvailableVehicles();
        for (int i = 0; i < available.size(); i++) {
            cmbBookVehicle.addItem(available.get(i));
        }

        txtHours.setText("");
        clearSummary();
    }

    private void clearSummary() {
        lblSumCustomer.setText("-");
        lblSumVehicle.setText("-");
        lblSumType.setText("-");
        lblSumLocation.setText("-");
        lblSumRate.setText("-");
        lblSumHours.setText("-");
        lblEstimate.setText("Rs. 0.00");
    }

    // Checks the booking form. Returns the hours, or -1 if something is wrong.
    private int validateBookingForm() {
        if (cmbBookCustomer.getSelectedItem() == null) {
            showError("No customer found. Please register a customer first.");
            return -1;
        }
        if (cmbBookVehicle.getSelectedItem() == null) {
            showError("No vehicle is available for booking right now.");
            return -1;
        }
        int hours = readNumber(txtHours);
        if (hours <= 0) {
            showError("Please enter valid rental hours (a whole number, 1 or more).");
            return -1;
        }
        if (hours > 720) {
            showError("Maximum rental duration is 720 hours (30 days).");
            return -1;
        }
        return hours;
    }

    private void calculateRent() {
        int hours = validateBookingForm();
        if (hours == -1) {
            return;
        }
        Customer customer = (Customer) cmbBookCustomer.getSelectedItem();
        Vehicle vehicle = (Vehicle) cmbBookVehicle.getSelectedItem();
        String location = (String) cmbLocation.getSelectedItem();

        lblSumCustomer.setText(customer.getName());
        lblSumVehicle.setText(vehicle.getName() + " (" + vehicle.getVehicleId() + ")");
        lblSumType.setText(vehicle.getType());
        lblSumLocation.setText(location);
        lblSumRate.setText("Rs. " + vehicle.getRate(location) + " / hour");
        lblSumHours.setText(hours + " hour(s)");
        lblEstimate.setText(money(vehicle.calculateRent(location, hours)));
    }

    private void confirmBooking() {
        int hours = validateBookingForm();
        if (hours == -1) {
            return;
        }
        calculateRent();   // make sure the summary shows the latest values

        Customer customer = (Customer) cmbBookCustomer.getSelectedItem();
        Vehicle vehicle = (Vehicle) cmbBookVehicle.getSelectedItem();
        String location = (String) cmbLocation.getSelectedItem();
        double amount = vehicle.calculateRent(location, hours);

        int choice = JOptionPane.showConfirmDialog(this,
                "Book " + vehicle.getName() + " for " + customer.getName() + "?\n"
                        + hours + " hour(s) in " + location + "\nEstimated rent: " + money(amount),
                "Confirm Booking", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            Booking booking = system.createBooking(customer, vehicle, location, hours);
            showTextDialog("Booking Confirmed", booking.getBookingSlip());
            refreshBookingPage();
        }
    }

    // =====================================================================
    //                       5. BOOKING HISTORY PAGE
    // =====================================================================
    private JPanel createHistoryPage() {
        JPanel page = createPagePanel();

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(CREAM);
        top.add(createHeader("Booking History", "All bookings made in RideRent, with status and amounts"),
                BorderLayout.NORTH);

        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(CREAM);
        bar.setBorder(new EmptyBorder(0, 0, 12, 0));

        JPanel leftBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        leftBar.setBackground(CREAM);
        leftBar.add(createFormLabel("Show:   "));
        cmbHistoryFilter = new JComboBox<String>(new String[] { "All Bookings", "Active", "Completed" });
        styleComboBox(cmbHistoryFilter);
        cmbHistoryFilter.addActionListener(this);
        leftBar.add(cmbHistoryFilter);
        lblHistoryCount = new JLabel();
        lblHistoryCount.setFont(NORMAL_FONT);
        lblHistoryCount.setForeground(TEXT_GREY);
        leftBar.add(new JLabel("      "));
        leftBar.add(lblHistoryCount);

        btnViewBill = createButton("View Slip / Bill", TEAL);
        bar.add(leftBar, BorderLayout.WEST);
        bar.add(btnViewBill, BorderLayout.EAST);
        top.add(bar, BorderLayout.SOUTH);
        page.add(top, BorderLayout.NORTH);

        historyModel = new DefaultTableModel(new String[] { "Booking ID", "Customer", "Vehicle", "Location",
                "Hours", "Booking Date", "Estimated", "Final Bill", "Status" }, 0);
        historyTable = new JTable(historyModel);
        styleTable(historyTable);
        historyTable.getColumnModel().getColumn(5).setPreferredWidth(190);   // wider date column
        page.add(createScrollPane(historyTable), BorderLayout.CENTER);
        return page;
    }

    // Fills any booking table. filter = "All Bookings", "Active" or "Completed"
    private int fillBookingTable(DefaultTableModel model, String filter) {
        model.setRowCount(0);
        ArrayList<Booking> bookings = system.getBookings();
        int count = 0;

        for (int i = bookings.size() - 1; i >= 0; i--) {   // newest first
            Booking b = bookings.get(i);
            if (filter.equals("All Bookings") || b.getStatus().equals(filter)) {
                String finalBill = "-";
                if (!b.isActive()) {
                    finalBill = money(b.getFinalAmount());
                }
                model.addRow(new Object[] { b.getBookingId(), b.getCustomerName(), b.getVehicleName(),
                        b.getLocation(), b.getHours(), b.getBookingDate(), money(b.getEstimatedAmount()),
                        finalBill, b.getStatus() });
                count++;
            }
        }
        return count;
    }

    private void refreshHistoryTable() {
        String filter = (String) cmbHistoryFilter.getSelectedItem();
        int count = fillBookingTable(historyModel, filter);
        lblHistoryCount.setText(count + " booking(s) found");
    }

    // Shows the booking slip (active) or the final bill (completed)
    private void viewSelectedBill() {
        int row = historyTable.getSelectedRow();
        if (row == -1) {
            showError("Please select a booking from the table.");
            return;
        }
        String id = (String) historyModel.getValueAt(row, 0);
        Booking b = system.findBooking(id);
        if (b == null) {
            return;
        }

        if (b.isActive()) {
            showTextDialog("Booking Slip", b.getBookingSlip());
        } else {
            Payment payment = new Payment(b.getEstimatedAmount(), b.getExtraKm(), b.getLateHours(),
                    b.getDamageCharge(), b.getTrafficFine());
            showTextDialog("Final Bill", payment.generateBill(b));
        }
    }

    // =====================================================================
    //                          6. RETURN PAGE
    // =====================================================================
    private JPanel createReturnPage() {
        JPanel page = createPagePanel();
        page.add(createHeader("Return Vehicle", "Add extra charges, generate the itemised bill and complete the return"),
                BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(20, 0));
        center.setBackground(CREAM);

        // ----- Return form (left) -----
        JPanel formBox = createCardBox("Return Details");

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 5));
        form.setBackground(CARD_WHITE);
        cmbReturnBooking = new JComboBox<Booking>();
        styleComboBox(cmbReturnBooking);
        txtExtraKm = createTextField();
        txtLateHours = createTextField();
        txtDamage = createTextField();
        txtFine = createTextField();

        form.add(createFormLabel("Select Active Booking"));
        form.add(cmbReturnBooking);
        form.add(createFormLabel("Extra Kilometres (Rs.15 per km)"));
        form.add(txtExtraKm);
        form.add(createFormLabel("Late Return Hours (Rs.100 per hour)"));
        form.add(txtLateHours);
        form.add(createFormLabel("Damage Charges (Rs.)"));
        form.add(txtDamage);
        form.add(createFormLabel("Traffic Fines (Rs.)"));
        form.add(txtFine);
        form.add(new JLabel(" "));

        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.setBackground(CARD_WHITE);
        btnCalculateBill = createButton("Calculate Bill", TEAL);
        btnConfirmReturn = createButton("Confirm Return", PRIMARY_GREEN);
        buttons.add(btnCalculateBill);
        buttons.add(btnConfirmReturn);
        form.add(buttons);

        formBox.add(form, BorderLayout.CENTER);
        JPanel formWrapper = new JPanel(new BorderLayout());
        formWrapper.setBackground(CREAM);
        formWrapper.setPreferredSize(new Dimension(390, 0));   // fixed width for the form
        formWrapper.add(formBox, BorderLayout.NORTH);
        center.add(formWrapper, BorderLayout.WEST);

        // ----- Bill area (right) -----
        JPanel billBox = createCardBox("Itemised Bill");
        txtBillArea = new JTextArea();
        txtBillArea.setFont(BILL_FONT);
        txtBillArea.setEditable(false);
        txtBillArea.setBackground(Color.WHITE);
        txtBillArea.setForeground(TEXT_DARK);
        txtBillArea.setBorder(new EmptyBorder(14, 16, 14, 16));
        JScrollPane billScroll = new JScrollPane(txtBillArea);
        billScroll.setBorder(new LineBorder(BORDER_COLOR, 1));
        billBox.add(billScroll, BorderLayout.CENTER);
        center.add(billBox, BorderLayout.CENTER);

        page.add(center, BorderLayout.CENTER);
        return page;
    }

    private void refreshReturnPage() {
        cmbReturnBooking.removeAllItems();
        ArrayList<Booking> active = system.getActiveBookings();
        for (int i = 0; i < active.size(); i++) {
            cmbReturnBooking.addItem(active.get(i));
        }
        txtExtraKm.setText("");
        txtLateHours.setText("");
        txtDamage.setText("");
        txtFine.setText("");

        if (active.size() == 0) {
            txtBillArea.setText("\n  There are no active bookings to return.");
        } else {
            txtBillArea.setText("\n  Select a booking, enter any extra charges\n  and click 'Calculate Bill'.\n\n"
                    + "  (Leave a field empty if there is no charge.)");
        }
    }

    // Reads the return form and creates a Payment object. Returns null if input is wrong.
    private Payment createPaymentFromForm() {
        Booking booking = (Booking) cmbReturnBooking.getSelectedItem();
        if (booking == null) {
            showError("There is no active booking selected.");
            return null;
        }
        int extraKm = readNumber(txtExtraKm);
        int lateHours = readNumber(txtLateHours);
        int damage = readNumber(txtDamage);
        int fine = readNumber(txtFine);

        if (extraKm == -1 || lateHours == -1 || damage == -1 || fine == -1) {
            showError("Please enter only whole numbers (0 or more) in the charge fields.");
            return null;
        }
        return new Payment(booking.getEstimatedAmount(), extraKm, lateHours, damage, fine);
    }

    private void calculateBill() {
        Payment payment = createPaymentFromForm();
        if (payment == null) {
            return;
        }
        Booking booking = (Booking) cmbReturnBooking.getSelectedItem();
        txtBillArea.setText(payment.generateBill(booking));
    }

    private void confirmReturn() {
        Payment payment = createPaymentFromForm();
        if (payment == null) {
            return;
        }
        Booking booking = (Booking) cmbReturnBooking.getSelectedItem();
        String bill = payment.generateBill(booking);
        txtBillArea.setText(bill);

        int choice = JOptionPane.showConfirmDialog(this,
                "Complete the return of " + booking.getVehicleName() + "?\nFinal amount: "
                        + money(payment.getFinalAmount()),
                "Confirm Return", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            system.returnVehicle(booking, payment);
            refreshReturnPage();
            txtBillArea.setText(bill + "\n   PAID - Vehicle returned successfully.\n   Thank you for riding with RideRent!");
            showInfo(booking.getVehicleName() + " has been returned and is available again.");
        }
    }

    // =====================================================================
    //                            7. ADMIN PAGE
    // =====================================================================
    private JPanel createAdminPage() {
        adminLayout = new CardLayout();
        adminContainer = new JPanel(adminLayout);
        adminContainer.add(createAdminLoginPanel(), "Login");
        adminContainer.add(createAdminDashboardPanel(), "Panel");
        return adminContainer;
    }

    private JPanel createAdminLoginPanel() {
        // GridBagLayout with one component keeps the login box in the centre
        JPanel page = new JPanel(new GridBagLayout());
        page.setBackground(CREAM);

        JPanel box = new JPanel(new GridLayout(0, 1, 0, 8));
        box.setBackground(CARD_WHITE);
        box.setPreferredSize(new Dimension(400, 400));
        box.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(6, 1, 1, 1, PRIMARY_GREEN),
                new EmptyBorder(24, 34, 28, 34)));

        JLabel lblTitle = new JLabel("Admin Login", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(SIDEBAR_GREEN);
        JLabel lblSub = new JLabel("Sign in to manage the RideRent fleet", SwingConstants.CENTER);
        lblSub.setFont(SUBTITLE_FONT);
        lblSub.setForeground(TEXT_GREY);

        txtAdminUser = createTextField();
        txtAdminPass = new JPasswordField();
        styleInput(txtAdminPass);
        txtAdminPass.addActionListener(this);   // pressing Enter also logs in

        btnLogin = createButton("Login", PRIMARY_GREEN);

        box.add(lblTitle);
        box.add(lblSub);
        box.add(createFormLabel("Username"));
        box.add(txtAdminUser);
        box.add(createFormLabel("Password"));
        box.add(txtAdminPass);
        box.add(btnLogin);

        page.add(box);
        return page;
    }

    private JPanel createAdminDashboardPanel() {
        JPanel page = createPagePanel();

        // ----- Header with logout button -----
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(CREAM);
        top.add(createHeader("Admin Dashboard", "Manage vehicles, bookings and customers"), BorderLayout.CENTER);
        btnLogout = createButton("Logout", RED);
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 8));
        logoutPanel.setBackground(CREAM);
        logoutPanel.add(btnLogout);
        top.add(logoutPanel, BorderLayout.EAST);
        page.add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 18));
        center.setBackground(CREAM);

        // ----- Admin summary cards -----
        lblRevenue = new JLabel("Rs. 0");
        lblTotalCustomers = new JLabel("0");
        lblTotalBookings = new JLabel("0");
        lblMaintenance = new JLabel("0");
        JPanel stats = new JPanel(new GridLayout(1, 4, 18, 0));
        stats.setBackground(CREAM);
        stats.add(createStatCard("TOTAL REVENUE", lblRevenue, PRIMARY_GREEN));
        stats.add(createStatCard("CUSTOMERS", lblTotalCustomers, TEAL));
        stats.add(createStatCard("TOTAL BOOKINGS", lblTotalBookings, GOLD));
        stats.add(createStatCard("UNDER MAINTENANCE", lblMaintenance, RED));
        center.add(stats, BorderLayout.NORTH);

        // ----- Tabs -----
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(BOLD_FONT);
        tabs.addTab("  Manage Vehicles  ", createAdminVehiclesTab());
        tabs.addTab("  All Bookings  ", createAdminBookingsTab());
        tabs.addTab("  Customers  ", createAdminCustomersTab());
        center.add(tabs, BorderLayout.CENTER);

        page.add(center, BorderLayout.CENTER);
        return page;
    }

    private JPanel createAdminVehiclesTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(CARD_WHITE);
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));

        // Add-vehicle form in one row
        JPanel addRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        addRow.setBackground(CARD_WHITE);
        txtNewVehicleName = createTextField();
        txtNewVehicleName.setPreferredSize(new Dimension(220, 36));
        cmbNewVehicleType = new JComboBox<String>(new String[] { "5-Seater Car", "7-Seater Car", "Bike", "Scooty" });
        styleComboBox(cmbNewVehicleType);
        cmbNewVehicleType.setPreferredSize(new Dimension(160, 36));
        btnAddVehicle = createButton("+ Add Vehicle", PRIMARY_GREEN);

        addRow.add(createFormLabel("Vehicle Name:  "));
        addRow.add(txtNewVehicleName);
        addRow.add(createFormLabel("     Type:  "));
        addRow.add(cmbNewVehicleType);
        addRow.add(new JLabel("     "));
        addRow.add(btnAddVehicle);
        panel.add(addRow, BorderLayout.NORTH);

        adminVehicleModel = new DefaultTableModel(
                new String[] { "Vehicle ID", "Name", "Type", "City Rate", "Village Rate", "Status" }, 0);
        adminVehicleTable = new JTable(adminVehicleModel);
        styleTable(adminVehicleTable);
        panel.add(createScrollPane(adminVehicleTable), BorderLayout.CENTER);

        JPanel actionRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actionRow.setBackground(CARD_WHITE);
        btnToggleStatus = createButton("Toggle Maintenance", ORANGE);
        btnRemoveVehicle = createButton("Remove Selected Vehicle", RED);
        actionRow.add(btnToggleStatus);
        actionRow.add(btnRemoveVehicle);
        panel.add(actionRow, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createAdminBookingsTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(CARD_WHITE);
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));

        JPanel filterRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        filterRow.setBackground(CARD_WHITE);
        filterRow.add(createFormLabel("Show:   "));
        cmbAdminBookingFilter = new JComboBox<String>(new String[] { "All Bookings", "Active", "Completed" });
        styleComboBox(cmbAdminBookingFilter);
        cmbAdminBookingFilter.addActionListener(this);
        filterRow.add(cmbAdminBookingFilter);
        panel.add(filterRow, BorderLayout.NORTH);

        adminBookingModel = new DefaultTableModel(new String[] { "Booking ID", "Customer", "Vehicle", "Location",
                "Hours", "Booking Date", "Estimated", "Final Bill", "Status" }, 0);
        JTable table = new JTable(adminBookingModel);
        styleTable(table);
        table.getColumnModel().getColumn(5).setPreferredWidth(190);   // wider date column
        panel.add(createScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createAdminCustomersTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_WHITE);
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));

        adminCustomerModel = new DefaultTableModel(
                new String[] { "Customer ID", "Name", "Phone", "Licence Number", "Bookings" }, 0);
        JTable table = new JTable(adminCustomerModel);
        styleTable(table);
        panel.add(createScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void refreshAdminPanel() {
        lblRevenue.setText("Rs. " + String.format("%.0f", system.getTotalRevenue()));
        lblTotalCustomers.setText("" + system.getCustomers().size());
        lblTotalBookings.setText("" + system.getBookings().size());
        lblMaintenance.setText("" + system.getMaintenanceCount());

        // Vehicles table
        adminVehicleModel.setRowCount(0);
        ArrayList<Vehicle> vehicles = system.getVehicles();
        for (int i = 0; i < vehicles.size(); i++) {
            Vehicle v = vehicles.get(i);
            adminVehicleModel.addRow(new Object[] { v.getVehicleId(), v.getName(), v.getType(),
                    "Rs. " + v.getCityRate(), "Rs. " + v.getVillageRate(), v.getStatus() });
        }

        // Bookings table
        fillBookingTable(adminBookingModel, (String) cmbAdminBookingFilter.getSelectedItem());

        // Customers table
        adminCustomerModel.setRowCount(0);
        ArrayList<Customer> customers = system.getCustomers();
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            adminCustomerModel.addRow(new Object[] { c.getCustomerId(), c.getName(), c.getPhone(),
                    c.getLicenceNumber(), system.countBookingsOfCustomer(c.getCustomerId()) });
        }
    }

    private void adminLogin() {
        String username = txtAdminUser.getText().trim();
        String password = new String(txtAdminPass.getPassword());

        if (system.getAdmin().login(username, password)) {
            adminLoggedIn = true;
            txtAdminUser.setText("");
            txtAdminPass.setText("");
            showPage("Admin");
        } else {
            showError("Invalid username or password.");
            txtAdminPass.setText("");
        }
    }

    private void adminLogout() {
        adminLoggedIn = false;
        showInfo("You have been logged out.");
        showPage("Admin");
    }

    private void addVehicle() {
        String name = cleanText(txtNewVehicleName.getText());
        String type = (String) cmbNewVehicleType.getSelectedItem();
        if (name.equals("")) {
            showError("Please enter the vehicle name.");
            return;
        }
        Vehicle vehicle = system.addVehicle(name, type);
        showInfo("Vehicle added successfully!\nVehicle ID: " + vehicle.getVehicleId()
                + "\nType: " + vehicle.getType());
        txtNewVehicleName.setText("");
        refreshAdminPanel();
    }

    // Returns the vehicle selected in the admin table, or null
    private Vehicle getSelectedAdminVehicle() {
        int row = adminVehicleTable.getSelectedRow();
        if (row == -1) {
            showError("Please select a vehicle from the table.");
            return null;
        }
        String id = (String) adminVehicleModel.getValueAt(row, 0);
        return system.findVehicle(id);
    }

    private void removeVehicle() {
        Vehicle vehicle = getSelectedAdminVehicle();
        if (vehicle == null) {
            return;
        }
        if (vehicle.getStatus().equals("Booked")) {
            showError("This vehicle is currently booked. It can be removed after it is returned.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Remove " + vehicle.getName() + " (" + vehicle.getVehicleId() + ") from the fleet?",
                "Remove Vehicle", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            system.removeVehicle(vehicle.getVehicleId());
            refreshAdminPanel();
            showInfo("Vehicle removed successfully.");
        }
    }

    private void toggleVehicleStatus() {
        Vehicle vehicle = getSelectedAdminVehicle();
        if (vehicle == null) {
            return;
        }
        if (vehicle.getStatus().equals("Booked")) {
            showError("A booked vehicle cannot be changed. Return it first.");
            return;
        }
        system.toggleMaintenance(vehicle);
        refreshAdminPanel();
        showInfo(vehicle.getName() + " is now: " + vehicle.getStatus());
    }

    // =====================================================================
    //              BUTTON CLICKS: one method handles every click
    // =====================================================================
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        // ----- Sidebar and quick buttons -----
        if (source == btnDashboard) {
            showPage("Dashboard");
        } else if (source == btnVehicles) {
            showPage("Vehicles");
        } else if (source == btnCustomers || source == btnQuickCustomer) {
            showPage("Customers");
        } else if (source == btnBooking || source == btnQuickBook) {
            showPage("Booking");
        } else if (source == btnHistory) {
            showPage("History");
        } else if (source == btnReturn || source == btnQuickReturn) {
            showPage("Return");
        } else if (source == btnAdmin) {
            showPage("Admin");
        }

        // ----- Vehicles page -----
        else if (source == cmbVehicleFilter) {
            refreshVehicleCards();
        }

        // ----- Customers page -----
        else if (source == btnRegister) {
            registerCustomer();
        } else if (source == btnClearCustomer) {
            clearCustomerForm();
        } else if (source == btnViewCustomer) {
            viewCustomerDetails();
        }

        // ----- Booking page -----
        else if (source == btnCalculate) {
            calculateRent();
        } else if (source == btnConfirmBooking) {
            confirmBooking();
        }

        // ----- History page -----
        else if (source == cmbHistoryFilter) {
            refreshHistoryTable();
        } else if (source == btnViewBill) {
            viewSelectedBill();
        }

        // ----- Return page -----
        else if (source == btnCalculateBill) {
            calculateBill();
        } else if (source == btnConfirmReturn) {
            confirmReturn();
        }

        // ----- Admin page -----
        else if (source == btnLogin || source == txtAdminPass) {
            adminLogin();
        } else if (source == btnLogout) {
            adminLogout();
        } else if (source == btnAddVehicle) {
            addVehicle();
        } else if (source == btnRemoveVehicle) {
            removeVehicle();
        } else if (source == btnToggleStatus) {
            toggleVehicleStatus();
        } else if (source == cmbAdminBookingFilter) {
            if (adminLoggedIn) {
                refreshAdminPanel();
            }
        }
    }
}
