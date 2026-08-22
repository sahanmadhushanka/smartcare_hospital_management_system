package com.hospitalmanagement.smartcare.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DoctorManagementFrame extends JFrame {

    // Main Content Panel
    private JPanel mainContentArea;

    // Doctor Management Form Fields
    private JTextField txtDoctorId;
    private JTextField txtDoctorName;
    private JComboBox<String> cmbSpecialization;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JTextField txtRoomNo;
    private JComboBox<String> cmbAvailableDays;
    private JTextField txtTimeSlot;

    // Buttons
    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnSearch;

    // Table & Model
    private JTable doctorTable;
    private DefaultTableModel tableModel;
    private JTextField txtSearch;

    public DoctorManagementFrame() {
        setTitle("SmartCare Hospital Management System");

        // Full-Screen Window Setup
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1100, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 1. Top Header Bar
        JPanel topHeaderPanel = createTopHeaderBar();
        add(topHeaderPanel, BorderLayout.NORTH);

        // 2. Left Sidebar Navigation (Matching Image 2 Design)
        JPanel sidebarPanel = createSidebarNavigation();
        add(sidebarPanel, BorderLayout.WEST);

        // 3. Center Content Area (Doctor Management View)
        mainContentArea = new JPanel(new BorderLayout());
        mainContentArea.setBackground(new Color(245, 246, 250));

        JPanel doctorManagementPanel = createDoctorManagementView();
        mainContentArea.add(doctorManagementPanel, BorderLayout.CENTER);

        add(mainContentArea, BorderLayout.CENTER);

        // Load Sample Data
        loadSampleData();
    }

    // ==========================================
    // TOP HEADER BAR CREATION
    // ==========================================
    private JPanel createTopHeaderBar() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(6, 12, 26)); // Dark Navy Header
        header.setPreferredSize(new Dimension(getWidth(), 46));
        header.setBorder(BorderFactory.createEmptyBorder(5, 18, 5, 18));

        // Left App Title
        JLabel lblLogo = new JLabel("SmartCare HMS");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblLogo.setForeground(Color.WHITE);

        // Right Info Bar
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setOpaque(false);

        // Date & Time Display
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd  hh:mm:ss a");
        JLabel lblTime = new JLabel("📅 " + sdf.format(new Date()));
        lblTime.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblTime.setForeground(new Color(241, 196, 15)); // Gold Accent

        Timer timer = new Timer(1000, e -> lblTime.setText("📅 " + sdf.format(new Date())));
        timer.start();

        // Red Notification Button
        JButton btnNotification = new JButton("Notification 2");
        btnNotification.setBackground(new Color(231, 76, 60));
        btnNotification.setForeground(Color.WHITE);
        btnNotification.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnNotification.setFocusPainted(false);
        btnNotification.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));

        // User Label
        JLabel lblUser = new JLabel("Logged in as: Admin");
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblUser.setForeground(Color.WHITE);

        rightPanel.add(lblTime);
        rightPanel.add(btnNotification);
        rightPanel.add(lblUser);

        header.add(lblLogo, BorderLayout.WEST);
        header.add(rightPanel, BorderLayout.EAST);

        return header;
    }

    // ==========================================
    // LEFT SIDEBAR NAVIGATION (EXACT IMAGE 2 DESIGN)
    // ==========================================
    private JPanel createSidebarNavigation() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(15, 20, 32)); // Dark Navy Sidebar Background
        sidebar.setPreferredSize(new Dimension(220, getHeight()));
        sidebar.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        String[] navButtons = {
                "Dashboard", "Doctor Management", "Patient Management", "Appointments",
                "Billing & Payments", "Bed & Ward Management", "Pharmacy Inventory",
                "Lab & Test Reports", "Doctor Schedule", "System Audit Log", "User Settings"
        };

        for (String navText : navButtons) {
            JButton btn = createNavButton(navText);
            sidebar.add(btn);
        }

        // Push Logout Button to Bottom
        sidebar.add(Box.createVerticalGlue());

        // Red Logout Button (Matching Image 2)
        JButton btnLogout = new JButton("Logout");
        btnLogout.setMaximumSize(new Dimension(220, 45));
        btnLogout.setPreferredSize(new Dimension(220, 45));
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogout.setBackground(new Color(185, 20, 20)); // Dark Red
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLogout.setFocusPainted(false);
        btnLogout.setHorizontalAlignment(SwingConstants.CENTER);
        btnLogout.setBorder(BorderFactory.createLineBorder(new Color(120, 15, 15), 1));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));

        sidebar.add(btnLogout);

        return sidebar;
    }

    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(220, 42));
        btn.setPreferredSize(new Dimension(220, 42));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);

        // Center text alignment matching Image 2
        btn.setHorizontalAlignment(SwingConstants.CENTER);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Dark Box design with light border matching Image 2
        btn.setBackground(new Color(28, 34, 52));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createLineBorder(new Color(50, 60, 85), 1));

        return btn;
    }

    // ==========================================
    // DOCTOR MANAGEMENT VIEW (MAIN CONTENT)
    // ==========================================
    private JPanel createDoctorManagementView() {
        JPanel viewPanel = new JPanel(new BorderLayout());

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(380);
        splitPane.setDividerSize(4);

        // --- LEFT PANEL: Form Inputs ---
        JPanel leftFormPanel = createFormPanel();

        // --- RIGHT PANEL: Table & Search ---
        JPanel rightTablePanel = createTablePanel();

        splitPane.setLeftComponent(leftFormPanel);
        splitPane.setRightComponent(rightTablePanel);

        viewPanel.add(splitPane, BorderLayout.CENTER);

        return viewPanel;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(41, 128, 185), 1), " Doctor Details Form "),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtDoctorId = new JTextField("DOC-101");
        txtDoctorId.setEditable(false);
        txtDoctorId.setBackground(new Color(236, 240, 241));

        txtDoctorName = new JTextField();

        String[] specializations = {
                "Cardiologist", "Pediatrician", "General Physician",
                "Neurologist", "Dermatologist", "Orthopedic Surgeon", "ENT Specialist"
        };
        cmbSpecialization = new JComboBox<>(specializations);

        txtPhone = new JTextField();
        txtEmail = new JTextField();
        txtRoomNo = new JTextField();

        String[] daysOptions = {"Mon / Wed", "Tue / Thu", "Fri / Sat", "Daily", "Weekend Only"};
        cmbAvailableDays = new JComboBox<>(daysOptions);

        txtTimeSlot = new JTextField("09:00 AM - 01:00 PM");

        int row = 0;
        addFormRow(panel, gbc, "Doctor ID:", txtDoctorId, row++);
        addFormRow(panel, gbc, "Doctor Name:", txtDoctorName, row++);
        addFormRow(panel, gbc, "Specialization:", cmbSpecialization, row++);
        addFormRow(panel, gbc, "Contact No:", txtPhone, row++);
        addFormRow(panel, gbc, "Email Address:", txtEmail, row++);
        addFormRow(panel, gbc, "Room No:", txtRoomNo, row++);
        addFormRow(panel, gbc, "Available Days:", cmbAvailableDays, row++);
        addFormRow(panel, gbc, "Time Slot:", txtTimeSlot, row++);

        // Action Buttons
        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        btnPanel.setOpaque(false);

        btnAdd = new JButton("Add Doctor");
        btnAdd.setBackground(new Color(39, 174, 96));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 12));

        btnUpdate = new JButton("Update");
        btnUpdate.setBackground(new Color(41, 128, 185));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Segoe UI", Font.BOLD, 12));

        btnDelete = new JButton("Delete");
        btnDelete.setBackground(new Color(192, 57, 43));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 12));

        btnClear = new JButton("Clear / Reset");
        btnClear.setBackground(new Color(127, 140, 141));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(new Font("Segoe UI", Font.BOLD, 12));

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        gbc.gridx = 0; gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.SOUTH;
        panel.add(btnPanel, gbc);

        // Event Listeners
        btnAdd.addActionListener(e -> addDoctorAction());
        btnUpdate.addActionListener(e -> updateDoctorAction());
        btnDelete.addActionListener(e -> deleteDoctorAction());
        btnClear.addActionListener(e -> clearFormFields());

        return panel;
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, String labelText, JComponent component, int row) {
        gbc.gridx = 0; gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.weightx = 0.3;
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        component.setPreferredSize(new Dimension(170, 28));
        panel.add(component, gbc);
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Top Search Bar
        JPanel searchBarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchBarPanel.setOpaque(false);

        JLabel lblSearch = new JLabel("Search Doctor:");
        lblSearch.setFont(new Font("Segoe UI", Font.BOLD, 12));

        txtSearch = new JTextField();
        txtSearch.setPreferredSize(new Dimension(220, 30));

        btnSearch = new JButton("Search");
        btnSearch.setPreferredSize(new Dimension(85, 30));
        btnSearch.setBackground(new Color(52, 73, 94));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSearch.addActionListener(e -> searchDoctorAction());

        JButton btnRefresh = new JButton("Refresh List");
        btnRefresh.setPreferredSize(new Dimension(110, 30));
        btnRefresh.setBackground(new Color(41, 128, 185));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            loadSampleData();
        });

        searchBarPanel.add(lblSearch);
        searchBarPanel.add(txtSearch);
        searchBarPanel.add(btnSearch);
        searchBarPanel.add(btnRefresh);

        // JTable Setup
        String[] columns = {"ID", "Name", "Specialization", "Contact", "Room", "Schedule"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        doctorTable = new JTable(tableModel);
        doctorTable.setRowHeight(30);
        doctorTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        doctorTable.getTableHeader().setBackground(new Color(220, 221, 225));
        doctorTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        doctorTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = doctorTable.getSelectedRow();
                if (selectedRow != -1) {
                    txtDoctorId.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    txtDoctorName.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    cmbSpecialization.setSelectedItem(tableModel.getValueAt(selectedRow, 2).toString());
                    txtPhone.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    txtRoomNo.setText(tableModel.getValueAt(selectedRow, 4).toString());
                }
            }
        });

        JScrollPane tableScrollPane = new JScrollPane(doctorTable);

        panel.add(searchBarPanel, BorderLayout.NORTH);
        panel.add(tableScrollPane, BorderLayout.CENTER);

        return panel;
    }

    // ==========================================
    // CRUD & LOGIC METHODS
    // ==========================================

    private void loadSampleData() {
        tableModel.setRowCount(0);
        tableModel.addRow(new Object[]{"DOC-101", "Dr. Nimal Perera", "Cardiologist", "0771234567", "Room 01", "Mon/Wed (09:00-01:00)"});
        tableModel.addRow(new Object[]{"DOC-102", "Dr. Sunethra Silva", "Pediatrician", "0719876543", "Room 02", "Tue/Thu (04:00-08:00)"});
        tableModel.addRow(new Object[]{"DOC-103", "Dr. Kasun Fernando", "General Physician", "0755554433", "Room 05", "Daily (08:00-12:00)"});
        tableModel.addRow(new Object[]{"DOC-104", "Dr. Chathuri Wickrama", "Dermatologist", "0762223344", "Room 03", "Fri/Sat (02:00-06:00)"});
    }

    private void addDoctorAction() {
        String name = txtDoctorName.getText().trim();
        String phone = txtPhone.getText().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Doctor Name and Contact Number!", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String id = "DOC-" + (100 + tableModel.getRowCount() + 1);
        String spec = cmbSpecialization.getSelectedItem().toString();
        String room = txtRoomNo.getText().trim();
        String schedule = cmbAvailableDays.getSelectedItem().toString() + " (" + txtTimeSlot.getText().trim() + ")";

        tableModel.addRow(new Object[]{id, name, spec, phone, room, schedule});
        JOptionPane.showMessageDialog(this, "New Doctor Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        clearFormFields();
    }

    private void updateDoctorAction() {
        int selectedRow = doctorTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a Doctor from the table to Update!", "Selection Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        tableModel.setValueAt(txtDoctorName.getText().trim(), selectedRow, 1);
        tableModel.setValueAt(cmbSpecialization.getSelectedItem().toString(), selectedRow, 2);
        tableModel.setValueAt(txtPhone.getText().trim(), selectedRow, 3);
        tableModel.setValueAt(txtRoomNo.getText().trim(), selectedRow, 4);
        tableModel.setValueAt(cmbAvailableDays.getSelectedItem().toString() + " (" + txtTimeSlot.getText().trim() + ")", selectedRow, 5);

        JOptionPane.showMessageDialog(this, "Doctor Details Updated Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        clearFormFields();
    }

    private void deleteDoctorAction() {
        int selectedRow = doctorTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a Doctor from the table to Delete!", "Selection Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this doctor record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(selectedRow);
            JOptionPane.showMessageDialog(this, "Doctor Record Deleted Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFormFields();
        }
    }

    private void searchDoctorAction() {
        String query = txtSearch.getText().trim().toLowerCase();
        if (query.isEmpty()) {
            loadSampleData();
            return;
        }

        DefaultTableModel searchModel = new DefaultTableModel(new String[]{"ID", "Name", "Specialization", "Contact", "Room", "Schedule"}, 0);
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String name = tableModel.getValueAt(i, 1).toString().toLowerCase();
            String spec = tableModel.getValueAt(i, 2).toString().toLowerCase();
            if (name.contains(query) || spec.contains(query)) {
                searchModel.addRow(new Object[]{
                        tableModel.getValueAt(i, 0),
                        tableModel.getValueAt(i, 1),
                        tableModel.getValueAt(i, 2),
                        tableModel.getValueAt(i, 3),
                        tableModel.getValueAt(i, 4),
                        tableModel.getValueAt(i, 5)
                });
            }
        }
        doctorTable.setModel(searchModel);
    }

    private void clearFormFields() {
        txtDoctorId.setText("DOC-" + (100 + tableModel.getRowCount() + 1));
        txtDoctorName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtRoomNo.setText("");
        cmbSpecialization.setSelectedIndex(0);
        cmbAvailableDays.setSelectedIndex(0);
        doctorTable.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DoctorManagementFrame().setVisible(true);
        });
    }
}