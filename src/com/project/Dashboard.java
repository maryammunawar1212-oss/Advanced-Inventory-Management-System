/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.project;
import java.awt.*;
import java.sql.*;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.TableCellRenderer;
import javax.swing.ImageIcon;
/**
 *
 * @author al karam
 */
public class Dashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Dashboard.class.getName());

    /**
     * Creates new form Dashboard
     */                     
    public Dashboard() {
        initComponents();
        btnDashboard.setIcon(new ImageIcon("C:/Users/Dell/Downloads/Project/Project/src/icons/dashboard.png"));
btnDashboard.setText("   Dashboard");
btnDashboard.setIconTextGap(10);
btnProducts.setIcon(new ImageIcon("C:/Users/Dell/Downloads/Project/Project/src/icons/inventory_2.png"));
btnProducts.setText("   Products");
btnProducts.setIconTextGap(10);

btnCurrentStock.setIcon(new ImageIcon("C:/Users/Dell/Downloads/Project/Project/src/icons/warehouse.png"));
btnCurrentStock.setText("   Current Stock");
btnCurrentStock.setIconTextGap(10);

btnUsers.setIcon(new ImageIcon("C:/Users/Dell/Downloads/Project/Project/src/icons/manage_accounts.png"));
btnUsers.setText("   Users");
btnUsers.setIconTextGap(10);

btnCustomers.setIcon(new ImageIcon("C:/Users/Dell/Downloads/Project/Project/src/icons/groups_3.png"));
btnCustomers.setText("   Customers");
btnCustomers.setIconTextGap(10);

btnSuppliers.setIcon(new ImageIcon("C:/Users/Dell/Downloads/Project/Project/src/icons/local_shipping.png"));
btnSuppliers.setText("   Suppliers");
btnSuppliers.setIconTextGap(10);

btnSales.setIcon(new ImageIcon("C:/Users/Dell/Downloads/Project/Project/src/icons/receipt_long.png"));btnSales.setText("   Sales");
btnSales.setIconTextGap(10);

btnPurchase.setIcon(new ImageIcon("C:/Users/Dell/Downloads/Project/Project/src/icons/shopping_cart.png"));
btnPurchase.setText("   Purchase");
btnPurchase.setIconTextGap(10);

btnSignOut.setIcon(new ImageIcon("C:/Users/Dell/Downloads/Project/Project/src/icons/logout.png"));
btnSignOut.setText("   Sign Out");
btnSignOut.setIconTextGap(10);

            jPanel1.setLayout(new BorderLayout());
 
    // ── Sidebar: use BorderLayout so Sign Out pins to bottom ──────
    jPanel2.setLayout(new BorderLayout());
 
    // Top portion of sidebar: logo + nav buttons
    JPanel sideTop = new JPanel();
    sideTop.setLayout(new BoxLayout(sideTop, BoxLayout.Y_AXIS));
    sideTop.setBackground(new Color(0, 102, 102));
 
    // Logo area
    JPanel logoPanel = new JPanel();
    logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
    logoPanel.setBackground(new Color(0, 102, 102));
    logoPanel.setBorder(BorderFactory.createEmptyBorder(28, 32, 28, 16));
    jLabel1.setAlignmentX(Component.LEFT_ALIGNMENT);
    jLabel2.setAlignmentX(Component.LEFT_ALIGNMENT);
    logoPanel.add(jLabel1);
    logoPanel.add(Box.createVerticalStrut(4));
    logoPanel.add(jLabel2);
    logoPanel.add(Box.createVerticalStrut(20));
 
    // Thin divider
    JSeparator sep = new JSeparator();
    sep.setForeground(new Color(255, 255, 255, 40));
    sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
    sep.setAlignmentX(Component.LEFT_ALIGNMENT);
    logoPanel.add(sep);
 
    sideTop.add(logoPanel);
 
    // Nav buttons
    JButton[] navBtns = {btnDashboard, btnProducts, btnCurrentStock,
                          btnUsers, btnCustomers, btnSuppliers, btnSales, btnPurchase};
    for (JButton btn : navBtns) {
        styleNavButton(btn);
        sideTop.add(btn);
        sideTop.add(Box.createVerticalStrut(2));
    }
 
    jPanel2.add(sideTop, BorderLayout.NORTH);
 
    // Sign Out pinned to bottom of sidebar
    JPanel signOutSide = new JPanel(new BorderLayout());
    signOutSide.setBackground(new Color(0, 80, 80));
    signOutSide.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(255, 255, 255, 40)));
    styleNavButton(btnSignOut);
    btnSignOut.setBackground(new Color(0, 80, 80));
    signOutSide.add(btnSignOut, BorderLayout.CENTER);
    jPanel2.add(signOutSide, BorderLayout.SOUTH);
 
    jPanel1.add(jPanel2, BorderLayout.WEST);
 
    // ── Right side (no sign-out bar at top now) ───────────────────
    JPanel rightSide = new JPanel(new BorderLayout());
    rightSide.setBackground(new Color(244, 246, 245));
    rightSide.add(buildDashboardContent(), BorderLayout.CENTER);
 
    jPanel1.add(rightSide, BorderLayout.CENTER);
}

// Helper to style sidebar nav buttons consistently
private void styleNavButton(JButton btn) {
    btn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
    btn.setForeground(new Color(255, 255, 255));
    btn.setBackground(new Color(0, 102, 102));
    btn.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
    btn.setContentAreaFilled(false);
    btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    btn.setHorizontalAlignment(SwingConstants.LEFT);
    btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
    btn.setAlignmentX(Component.LEFT_ALIGNMENT);

    // Hover highlight
    btn.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseEntered(java.awt.event.MouseEvent e) {
            btn.setOpaque(true);
            btn.setBackground(new Color(0, 130, 130));
            btn.repaint();
        }
        public void mouseExited(java.awt.event.MouseEvent e) {
            btn.setOpaque(false);
            btn.setBackground(new Color(0, 102, 102));
            btn.repaint();
        }
    });
    }
    
     private int queryInt(String sql) {
        try (Connection con = DBConnection.connectDB();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            logger.warning("queryInt failed: " + e.getMessage());
        }
        return 0;
    }
 
     private double queryDouble(String sql) {
        try (Connection con = DBConnection.connectDB();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (Exception e) {
            logger.warning("queryDouble failed: " + e.getMessage());
        }
        return 0.0;
    }
     
      private Object[][] queryTable(String sql, int cols) {
        java.util.List<Object[]> rows = new java.util.ArrayList<>();
        try (Connection con = DBConnection.connectDB();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Object[] row = new Object[cols];
                for (int i = 0; i < cols; i++) row[i] = rs.getString(i + 1);
                rows.add(row);
            }
        } catch (Exception e) {
            logger.warning("queryTable failed: " + e.getMessage());
        }
        return rows.toArray(new Object[0][]);
    }
      private JPanel buildDashboardContent() {
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(new Color(244, 246, 245));
 
        // ── Top bar with REAL today's date ───────────────────────────
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(229, 231, 235)),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        ));
        JLabel pageTitle = new JLabel("\uD83D\uDCCA  Dashboard overview");
        pageTitle.setFont(new Font("Segoe UI Emoji", Font.BOLD, 15));
 
        // Real system date
        String today = LocalDate.now()
            .format(DateTimeFormatter.ofPattern("MMMM dd, yyyy", Locale.ENGLISH));
        JLabel dateLabel = new JLabel("\uD83D\uDCC5  " + today);
        dateLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 12));
        dateLabel.setForeground(new Color(107, 114, 128));
 
        topBar.add(pageTitle, BorderLayout.WEST);
        topBar.add(dateLabel, BorderLayout.EAST);
        content.add(topBar, BorderLayout.NORTH);
 
        // ── Scrollable body ──────────────────────────────────────────
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(new Color(244, 246, 245));
        body.setBorder(BorderFactory.createEmptyBorder(18, 20, 20, 20));
 
        // ── LIVE metric values from DB ───────────────────────────────
        int    totalProducts = queryInt("SELECT COUNT(*) FROM Products");
        int    totalStock    = queryInt("SELECT SUM(Quantity) FROM Products");
        int    lowStockItems = queryInt("SELECT COUNT(*) FROM Products WHERE Quantity < 10");
        double totalRevenue  = queryDouble("SELECT SUM(Selling_Price * Quantity) FROM Sales");
        int    totalSaleRows = queryInt("SELECT COUNT(*) FROM Sales");
        int    totalPurchases= queryInt("SELECT COUNT(*) FROM Purchases");
 
        NumberFormat nf = NumberFormat.getNumberInstance(Locale.ENGLISH);
        String revenueFormatted = "PKR " + (totalRevenue >= 1_000_000
            ? String.format("%.1fM", totalRevenue / 1_000_000)
            : nf.format((long) totalRevenue));
 
        // ── Metric cards (4 cards, all live) ─────────────────────────
        JPanel metrics = new JPanel(new GridLayout(1, 4, 12, 0));
        metrics.setBackground(new Color(244, 246, 245));
        metrics.setMaximumSize(new Dimension(Integer.MAX_VALUE, 115));
        metrics.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        metrics.add(makeMetricCard("\uD83D\uDCE6", "Total products",
           nf.format(totalProducts), "\u25B2 All products in DB", true));
        metrics.add(makeMetricCard("\uD83D\uDDC4", "Units in stock",
            nf.format(totalStock), "\u25B2 Total quantity on hand", true));
        metrics.add(makeMetricCard("\u26A0", "Low stock items",
            String.valueOf(lowStockItems), "\u26A0 Quantity below 10", false));
        metrics.add(makeMetricCard("\uD83D\uDCB0", "Sales revenue",
            revenueFormatted, "\u25B2 " + nf.format(totalSaleRows) + " total orders", true));
 
        body.add(metrics);
        body.add(Box.createVerticalStrut(18));
 
        // ── Bar chart: top products by qty sold (LIVE) ───────────────
        Object[][] topSalesRaw = queryTable(
            "SELECT TOP 6 Product_Code, SUM(Quantity) AS TotalQty " +
            "FROM Sales GROUP BY Product_Code ORDER BY TotalQty DESC", 2);
 
        String[] barLabels = new String[topSalesRaw.length];
        int[]    barValues = new int[topSalesRaw.length];
        int maxVal = 1;
        for (int i = 0; i < topSalesRaw.length; i++) {
            barLabels[i] = topSalesRaw[i][0] != null ? topSalesRaw[i][0].toString() : "N/A";
            try {
                barValues[i] = topSalesRaw[i][1] != null
                    ? (int) Double.parseDouble(topSalesRaw[i][1].toString()) : 0;
            } catch (NumberFormatException ex) { barValues[i] = 0; }
            if (barValues[i] > maxVal) maxVal = barValues[i];
        }
        final int finalMax = maxVal;
        final String[] fLabels = barLabels;
        final int[]    fValues = barValues;
 
        JPanel barCard = makeCard("\uD83D\uDCCA  Top products by quantity sold");
        barCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 320));
        barCard.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        JPanel barChart = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (fValues.length == 0) {
                    g.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                    g.setColor(new Color(107, 114, 128));
                    g.drawString("No sales data found.", 20, getHeight() / 2);
                    return;
                }
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth(), h = getHeight();
                int n = fValues.length;
                int barW = Math.max(22, (w - 60) / (n * 2));
                int gap  = barW + 6;
                int maxH = h - 60;
 
                Color[] barColors = {
                    new Color(0x1D9E75), new Color(0x5DCAA5),
                    new Color(0x9FE1CB), new Color(0x1D9E75),
                    new Color(0x5DCAA5), new Color(0x9FE1CB)
                };
                for (int i = 0; i < n; i++) {
                    int x    = 30 + i * (barW + gap);
                    int barH = finalMax == 0 ? 0
                        : (int)((fValues[i] / (double) finalMax) * maxH);
                    int y    = h - 28 - barH;
 
                    g2.setColor(barColors[i % barColors.length]);
                    g2.fillRoundRect(x, y, barW, barH, 5, 5);
 
                    // value on top
                    g2.setColor(new Color(26, 26, 26));
                    g2.setFont(new Font("Segoe UI", Font.BOLD, 10));
                    FontMetrics fm = g2.getFontMetrics();
                    String vs = String.valueOf(fValues[i]);
                    g2.drawString(vs, x + barW / 2 - fm.stringWidth(vs) / 2, y - 3);
 
                    // label below
                    g2.setColor(new Color(107, 114, 128));
                    g2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
                    fm = g2.getFontMetrics();
                    String lbl = fLabels[i].length() > 7
                        ? fLabels[i].substring(0, 7) : fLabels[i];
                    g2.drawString(lbl, x + barW / 2 - fm.stringWidth(lbl) / 2, h - 10);
                }
            }
        };
        barChart.setBackground(Color.WHITE);
        barChart.setPreferredSize(new Dimension(0, 220));
        barCard.add(barChart, BorderLayout.CENTER);
        body.add(barCard);
        body.add(Box.createVerticalStrut(18));
 
        // ── Extra stats row ──────────────────────────────────────────
        JPanel statsRow = new JPanel(new GridLayout(1, 2, 12, 0));
        statsRow.setBackground(new Color(244, 246, 245));
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 55));
        statsRow.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        JPanel s1 = makeStatBadge("\uD83D\uDED2 Total purchases recorded: "
            + nf.format(totalPurchases), new Color(0xE6F1FB), new Color(0x0C447C));
        JPanel s2 = makeStatBadge("\uD83D\uDCE6 Products with stock > 0: "
            + nf.format(queryInt("SELECT COUNT(*) FROM Products WHERE Quantity > 0")),
            new Color(0xE1F5EE), new Color(0x085041));
        statsRow.add(s1);
        statsRow.add(s2);
        body.add(statsRow);
        body.add(Box.createVerticalStrut(18));
 
        // ── Tables row ───────────────────────────────────────────────
        JPanel tablesRow = new JPanel(new GridLayout(1, 2, 12, 0));
        tablesRow.setBackground(new Color(244, 246, 245));
        tablesRow.setAlignmentX(Component.LEFT_ALIGNMENT);
 
        // Recent sales (live, newest first)
        JPanel salesCard = makeCard("\uD83E\uDDFE  Recent sales");
        String[] salesCols = {"Sale ID", "Customer", "Product", "Price (PKR)", "Qty"};
        Object[][] salesData = queryTable(
            "SELECT TOP 6 Sale_ID, Customer_Code, Product_Code, " +
            "Selling_Price, Quantity FROM Sales ORDER BY Sale_ID DESC", 5);
        salesCard.add(makeTable(salesCols, salesData, true), BorderLayout.CENTER);
        tablesRow.add(salesCard);
 
        // Low stock alert (live)
        JPanel stockCard = makeCard("\u26A0  Low stock alerts (Qty < 10)");
        String[] stockCols = {"Code", "Product", "Qty", "Cost", "Sell Price"};
        Object[][] stockData = queryTable(
            "SELECT Product_Code, Product_Name, Quantity, " +
            "Cost_Price, Selling_Price FROM Products " +
            "WHERE Quantity < 10 ORDER BY Quantity ASC", 5);
        stockCard.add(makeTable(stockCols, stockData, false), BorderLayout.CENTER);
        tablesRow.add(stockCard);
 
        body.add(tablesRow);
 
        JScrollPane scroll = new JScrollPane(body);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(12);
        content.add(scroll, BorderLayout.CENTER);
        return content;
    }
 
    private JPanel makeMetricCard(String icon, String label,
                                   String value, String change, boolean up) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(new Color(229, 231, 235), 10),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));
        JLabel iconLbl = new JLabel(icon);
        iconLbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lbl.setForeground(new Color(107, 114, 128));
        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 20));
        val.setForeground(new Color(26, 26, 26));
        JLabel chg = new JLabel(change);
        chg.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 11));
        chg.setForeground(up ? new Color(0x0F6E56) : new Color(0x854F0B));
        card.add(iconLbl);
        card.add(Box.createVerticalStrut(4));
        card.add(lbl);
        card.add(Box.createVerticalStrut(5));
        card.add(val);
        card.add(Box.createVerticalStrut(4));
        card.add(chg);
        return card;
    }
 
    private JPanel makeStatBadge(String text, Color bg, Color fg) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        p.setBackground(bg);
        p.setBorder(new RoundedBorder(fg, 8));
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI Emoji", Font.BOLD, 12));
        lbl.setForeground(fg);
        p.add(lbl);
        return p;
    }
 
    private JPanel makeCard(String title) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(new Color(229, 231, 235), 10),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI Emoji", Font.BOLD, 13));
        t.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        card.add(t, BorderLayout.NORTH);
        return card;
    }
 
    private JScrollPane makeTable(String[] cols, Object[][] data, boolean isSales) {
        JTable table = new JTable(data, cols) {
            public boolean isCellEditable(int r, int c) { return false; }
            public Component prepareRenderer(TableCellRenderer r, int row, int col) {
                Component c = super.prepareRenderer(r, row, col);
                c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(249, 250, 251));
                c.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                if (!isSales && col == 2 && getValueAt(row, col) != null) {
                    try {
                        int qty = Integer.parseInt(getValueAt(row, col).toString().trim());
                        c.setForeground(qty <= 3
                            ? new Color(0xA32D2D) : new Color(0x854F0B));
                        c.setFont(new Font("Segoe UI", Font.BOLD, 12));
                    } catch (NumberFormatException ex) {
                        c.setForeground(new Color(26, 26, 26));
                    }
                } else {
                    c.setForeground(new Color(26, 26, 26));
                }
                return c;
            }
        };
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 11));
        table.getTableHeader().setBackground(new Color(243, 244, 246));
        table.getTableHeader().setForeground(new Color(107, 114, 128));
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFocusable(false);
        table.setBorder(null);
        table.setSelectionBackground(new Color(0xE1F5EE));
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(229, 231, 235)));
        return sp;
    }
 
    // ─────────────────────────────────────────────────────────────────
    //  ROUNDED BORDER HELPER
    // ─────────────────────────────────────────────────────────────────
 
    static class RoundedBorder implements Border {
        private Color color; private int r;
        RoundedBorder(Color color, int r) { this.color = color; this.r = r; }
        public Insets getBorderInsets(Component c) { return new Insets(r/2, r/2, r/2, r/2); }
        public boolean isBorderOpaque() { return false; }
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(0.8f));
            g2.drawRoundRect(x, y, w-1, h-1, r, r);
        }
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
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JButton();
        btnProducts = new javax.swing.JButton();
        btnCurrentStock = new javax.swing.JButton();
        btnUsers = new javax.swing.JButton();
        btnCustomers = new javax.swing.JButton();
        btnSuppliers = new javax.swing.JButton();
        btnSales = new javax.swing.JButton();
        btnPurchase = new javax.swing.JButton();
        btnSignOut = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("DashBoard");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(0, 102, 102));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Inventory");

        jLabel2.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Management System");

        btnDashboard.setBackground(new java.awt.Color(0, 102, 102));
        btnDashboard.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnDashboard.setForeground(new java.awt.Color(255, 255, 255));
        btnDashboard.setText("                 Dashboard");
        btnDashboard.setToolTipText("");
        btnDashboard.setBorder(null);
        btnDashboard.setContentAreaFilled(false);
        btnDashboard.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDashboard.addActionListener(this::btnDashboardActionPerformed);

        btnProducts.setBackground(new java.awt.Color(0, 102, 102));
        btnProducts.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnProducts.setForeground(new java.awt.Color(255, 255, 255));
        btnProducts.setText("                 Products");
        btnProducts.setBorder(null);
        btnProducts.setContentAreaFilled(false);
        btnProducts.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnProducts.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnProducts.addActionListener(this::btnProductsActionPerformed);

        btnCurrentStock.setBackground(new java.awt.Color(0, 102, 102));
        btnCurrentStock.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCurrentStock.setForeground(new java.awt.Color(255, 255, 255));
        btnCurrentStock.setText("                 Current Stock");
        btnCurrentStock.setBorder(null);
        btnCurrentStock.setContentAreaFilled(false);
        btnCurrentStock.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCurrentStock.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCurrentStock.addActionListener(this::btnCurrentStockActionPerformed);

        btnUsers.setBackground(new java.awt.Color(0, 102, 102));
        btnUsers.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnUsers.setForeground(new java.awt.Color(255, 255, 255));
        btnUsers.setText("                 Users");
        btnUsers.setBorder(null);
        btnUsers.setContentAreaFilled(false);
        btnUsers.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnUsers.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnUsers.addActionListener(this::btnUsersActionPerformed);

        btnCustomers.setBackground(new java.awt.Color(0, 102, 102));
        btnCustomers.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCustomers.setForeground(new java.awt.Color(255, 255, 255));
        btnCustomers.setText("                 Customers");
        btnCustomers.setBorder(null);
        btnCustomers.setContentAreaFilled(false);
        btnCustomers.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCustomers.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCustomers.addActionListener(this::btnCustomersActionPerformed);

        btnSuppliers.setBackground(new java.awt.Color(0, 102, 102));
        btnSuppliers.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnSuppliers.setForeground(new java.awt.Color(255, 255, 255));
        btnSuppliers.setText("                 Suppliers");
        btnSuppliers.setBorder(null);
        btnSuppliers.setContentAreaFilled(false);
        btnSuppliers.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSuppliers.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnSuppliers.addActionListener(this::btnSuppliersActionPerformed);

        btnSales.setBackground(new java.awt.Color(0, 102, 102));
        btnSales.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnSales.setForeground(new java.awt.Color(255, 255, 255));
        btnSales.setText("                 Sales");
        btnSales.setBorder(null);
        btnSales.setContentAreaFilled(false);
        btnSales.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSales.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnSales.addActionListener(this::btnSalesActionPerformed);

        btnPurchase.setBackground(new java.awt.Color(0, 102, 102));
        btnPurchase.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnPurchase.setForeground(new java.awt.Color(255, 255, 255));
        btnPurchase.setText("                 Purchase");
        btnPurchase.setBorder(null);
        btnPurchase.setContentAreaFilled(false);
        btnPurchase.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPurchase.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPurchase.addActionListener(this::btnPurchaseActionPerformed);

        btnSignOut.setBackground(new java.awt.Color(0, 102, 102));
        btnSignOut.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        btnSignOut.setForeground(new java.awt.Color(255, 255, 255));
        btnSignOut.setText("                 Sign Out");
        btnSignOut.setBorder(null);
        btnSignOut.setContentAreaFilled(false);
        btnSignOut.setFocusPainted(false);
        btnSignOut.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnSignOut.addActionListener(this::btnSignOutActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnDashboard, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnProducts, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnCurrentStock, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnUsers, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnCustomers, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnSuppliers, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnPurchase, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
            .addComponent(btnSignOut, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnSales, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(35, 35, 35)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnProducts, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCurrentStock, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnUsers, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCustomers, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSuppliers, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSales, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPurchase, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSignOut, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(73, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(1543, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUsersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsersActionPerformed
        // TODO add your handling code here:
        Users users = new Users();
        users.setVisible(true);
    }//GEN-LAST:event_btnUsersActionPerformed

    private void btnCurrentStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCurrentStockActionPerformed
        // TODO add your handling code here:
        CurrentStock cs = new CurrentStock();
        cs.setVisible(true);
    }//GEN-LAST:event_btnCurrentStockActionPerformed

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnCustomersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCustomersActionPerformed
        // TODO add your handling code here:
        Customers cust = new Customers();
        cust.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnCustomersActionPerformed

    private void btnSuppliersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuppliersActionPerformed
        // TODO add your handling code here:
        Suppliers supp = new Suppliers();
        supp.setVisible(true);
                this.dispose();
    }//GEN-LAST:event_btnSuppliersActionPerformed

    private void btnSalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalesActionPerformed
        // TODO add your handling code here:
        Sales sales = new Sales();
        sales.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnSalesActionPerformed

    private void btnPurchaseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPurchaseActionPerformed
        // TODO add your handling code here:
        Purchase pur = new Purchase();
        pur.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnPurchaseActionPerformed

    private void btnSignOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignOutActionPerformed
        // TODO add your handling code here:
        Inventory inv = new Inventory();
        inv.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnSignOutActionPerformed

    private void btnProductsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProductsActionPerformed
        // TODO add your handling code here:
        Products p = new Products();

    p.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_btnProductsActionPerformed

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
        try {
        com.formdev.flatlaf.FlatLightLaf.setup();
    } catch (Exception ex) {
        logger.log(java.util.logging.Level.SEVERE, "Failed to initialize LaF", ex);
    }
        java.awt.EventQueue.invokeLater(() -> new Dashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCurrentStock;
    private javax.swing.JButton btnCustomers;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnProducts;
    private javax.swing.JButton btnPurchase;
    private javax.swing.JButton btnSales;
    private javax.swing.JButton btnSignOut;
    private javax.swing.JButton btnSuppliers;
    private javax.swing.JButton btnUsers;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
