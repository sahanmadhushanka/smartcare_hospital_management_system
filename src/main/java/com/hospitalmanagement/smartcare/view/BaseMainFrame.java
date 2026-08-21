package com.hospitalmanagement.smartcare.view;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

// ==========================================
// BASE MAIN FRAME CLASS (Master Layout)
// ==========================================
public class BaseMainFrame extends JFrame {

    protected JPanel contentArea;
    protected JPanel headerPanel;
    protected JPanel sidebarPanel;
    private JLabel lblClock;

    public BaseMainFrame(String title) {
        setTitle("SmartCare HMS - " + title);
        setSize(1280, 800);
        setMinimumSize(new Dimension(1000, 680));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top Header Panel
        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 10, 26));
        headerPanel.setPreferredSize(new Dimension(1280, 45));

        JLabel titleLabel = new JLabel("  SmartCare HMS", JLabel.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);

        JPanel headerRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        headerRightPanel.setOpaque(false);

        lblClock = new JLabel();
        lblClock.setFont(new Font("Arial", Font.BOLD, 12));
        lblClock.setForeground(new Color(241, 196, 15));
        startLiveClock();

        JButton btnBell = new JButton("Notification 2");
        btnBell.setFont(new Font("Arial", Font.BOLD, 12));
        btnBell.setBackground(new Color(255, 22, 0));
        btnBell.setForeground(Color.WHITE);
        btnBell.setFocusPainted(false);
        btnBell.addActionListener(e -> JOptionPane.showMessageDialog(this,
                " Emergency Cases:\n1. Patient #1042 ICU Admission\n2. Low Amoxicillin Stock in Pharmacy",
                "Notifications Panel", JOptionPane.WARNING_MESSAGE));

        JLabel userLabel = new JLabel("Logged in as: Admin ");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        userLabel.setForeground(Color.WHITE);

        headerRightPanel.add(lblClock);
        headerRightPanel.add(btnBell);
        headerRightPanel.add(userLabel);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(headerRightPanel, BorderLayout.EAST);

        // Sidebar Navigation Panel
        sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new GridLayout(12, 1, 3, 3));
        sidebarPanel.setBackground(new Color(0, 10, 26));
        sidebarPanel.setPreferredSize(new Dimension(220, 600));

        JButton btnDashboard = createSidebarButton("Dashboard");
        JButton btnDoctor = createSidebarButton("Doctor Management");
        JButton btnPatient = createSidebarButton("Patient Management");
        JButton btnAppointment = createSidebarButton("Appointments");
        JButton btnBilling = createSidebarButton("Billing & Payments");
        JButton btnBedWard = createSidebarButton("Bed & Ward Management");
        JButton btnPharmacy = createSidebarButton("Pharmacy Inventory");
        JButton btnLabReports = createSidebarButton("Lab & Test Reports");
        JButton btnSchedule = createSidebarButton("Doctor Schedule");
        JButton btnAuditLog = createSidebarButton("System Audit Log");
        JButton btnSettings = createSidebarButton("User Settings");
        JButton btnLogout = createSidebarButton("Logout");
        btnLogout.setBackground(new Color(168, 0, 0));

        Color activeColor = new Color(0, 138, 125);
        if (title.contains("Pharmacy")) {
            btnPharmacy.setBackground(activeColor);
        } else if (title.contains("Billing")) {
            btnBilling.setBackground(activeColor);
        } else if (title.contains("Dashboard")) {
            btnDashboard.setBackground(activeColor);
        }else if (title.contains("Lab & Test Reports")) {
            btnLabReports.setBackground(activeColor);
        }

        sidebarPanel.add(btnDashboard);
        sidebarPanel.add(btnDoctor);
        sidebarPanel.add(btnPatient);
        sidebarPanel.add(btnAppointment);
        sidebarPanel.add(btnBilling);
        sidebarPanel.add(btnBedWard);
        sidebarPanel.add(btnPharmacy);
        sidebarPanel.add(btnLabReports);
        sidebarPanel.add(btnSchedule);
        sidebarPanel.add(btnAuditLog);
        sidebarPanel.add(btnSettings);
        sidebarPanel.add(btnLogout);

        btnDashboard.addActionListener(e -> {
            this.dispose();
            new DashboardFrame().setVisible(true);
        });

        btnBilling.addActionListener(e -> {
            this.dispose();
            new BillingPaymentsFrame().setVisible(true);
        });

        btnPharmacy.addActionListener(e -> {
            this.dispose();
            new PharmacyInventoryFrame().setVisible(true);
        });
        btnLabReports.addActionListener(e -> {
            this.dispose();
            new LabReportsFrame().setVisible(true);
        });

        contentArea = new JPanel(new CardLayout());
        contentArea.setBackground(new Color(245, 246, 250));

        add(headerPanel, BorderLayout.NORTH);
        add(sidebarPanel, BorderLayout.WEST);
        add(contentArea, BorderLayout.CENTER);
    }

    private void startLiveClock() {
        Timer timer = new Timer(1000, e -> {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd  hh:mm:ss a");
            lblClock.setText("🕒 " + sdf.format(new Date()));
        });
        timer.start();
    }

    protected JButton createSidebarButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(new Color(36, 37, 58));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }

    protected void setMainContent(JPanel panel) {
        contentArea.removeAll();
        contentArea.add(panel);
        contentArea.revalidate();
        contentArea.repaint();
    }
}