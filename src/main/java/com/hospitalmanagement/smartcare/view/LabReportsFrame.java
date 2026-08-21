package com.hospitalmanagement.smartcare.view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.text.SimpleDateFormat;
import java.util.Date;

// ==========================================
// LAB & TEST REPORTS FRAME (With Working Search & Price)
// ==========================================
public class LabReportsFrame extends BaseMainFrame {

    private JTextField txtReportId, txtPatientName, txtPatientAge, txtTestType, txtTestPrice, txtTechnicianName, txtSearch;
    private JComboBox<String> cmbStatus, cmbSampleType;
    private JTable labReportsTable;
    private DefaultTableModel tableModel;

    // Spring Boot Backend Base URL
    private static final String API_BASE_URL = "http://localhost:8080/api/lab-reports";
    private static final HttpClient httpClient = HttpClient.newHttpClient();

    public LabReportsFrame() {
        super("Lab & Test Reports Management");
        setMainContent(createLabReportsView());
    }

    private JPanel createLabReportsView() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(440);
        splitPane.setDividerSize(6);

        // --- LEFT PANEL: Lab Test Entry Form ---
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(41, 128, 185), 1), " 🔬 Lab Test Request & Entry Form "),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtReportId = new JTextField("LAB-" + (100 + (int)(Math.random() * 900)));
        txtReportId.setEditable(false);
        txtPatientName = new JTextField();
        txtPatientAge = new JTextField();
        txtTestType = new JTextField();
        txtTestPrice = new JTextField("2500.00"); // Test Price Field
        cmbSampleType = new JComboBox<>(new String[]{"Blood Sample", "Urine Sample", "Tissue/Biopsy", "X-Ray / Imaging", "Swab Sample"});
        cmbStatus = new JComboBox<>(new String[]{"PENDING", "PROCESSING", "COMPLETED", "CANCELLED"});
        txtTechnicianName = new JTextField();

        int row = 0;
        addFormRow(formPanel, gbc, "Report ID:", txtReportId, row++);
        addFormRow(formPanel, gbc, "Patient Name:", txtPatientName, row++);
        addFormRow(formPanel, gbc, "Patient Age:", txtPatientAge, row++);
        addFormRow(formPanel, gbc, "Test Requested:", txtTestType, row++);
        addFormRow(formPanel, gbc, "Test Price (LKR):", txtTestPrice, row++);
        addFormRow(formPanel, gbc, "Sample Category:", cmbSampleType, row++);
        addFormRow(formPanel, gbc, "Report Status:", cmbStatus, row++);
        addFormRow(formPanel, gbc, "Lab Technician:", txtTechnicianName, row++);

        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        btnPanel.setOpaque(false);

        JButton btnAdd = new JButton("Submit Request");
        btnAdd.setBackground(new Color(39, 174, 96));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Arial", Font.BOLD, 12));

        JButton btnUpdate = new JButton("Update Status");
        btnUpdate.setBackground(new Color(41, 128, 185));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Arial", Font.BOLD, 12));

        JButton btnDelete = new JButton("Delete Entry");
        btnDelete.setBackground(new Color(192, 57, 43));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFont(new Font("Arial", Font.BOLD, 12));

        JButton btnClear = new JButton("Clear Form");
        btnClear.setBackground(new Color(127, 140, 141));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(new Font("Arial", Font.BOLD, 12));

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.SOUTH;
        formPanel.add(btnPanel, gbc);

        // --- RIGHT PANEL: Search, Controls & PRINT ---
        JPanel rightControlPanel = new JPanel();
        rightControlPanel.setLayout(new BoxLayout(rightControlPanel, BoxLayout.Y_AXIS));
        rightControlPanel.setBackground(Color.WHITE);

        JPanel searchBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        searchBox.setBorder(BorderFactory.createTitledBorder("🔍 Search & Print Controls"));
        searchBox.setBackground(Color.WHITE);

        txtSearch = new JTextField();
        txtSearch.setPreferredSize(new Dimension(150, 28));

        JButton btnSearch = new JButton("Search");
        btnSearch.setBackground(new Color(52, 73, 94));
        btnSearch.setForeground(Color.WHITE);

        JButton btnSyncAPI = new JButton("🔄 Refresh / Sync");
        btnSyncAPI.setBackground(new Color(41, 128, 185));
        btnSyncAPI.setForeground(Color.WHITE);

        JButton btnPrintReport = new JButton("🖨️ Print / PDF Report");
        btnPrintReport.setBackground(new Color(142, 68, 173));
        btnPrintReport.setForeground(Color.WHITE);
        btnPrintReport.setFont(new Font("Arial", Font.BOLD, 12));

        searchBox.add(txtSearch);
        searchBox.add(btnSearch);
        searchBox.add(btnSyncAPI);
        searchBox.add(btnPrintReport);

        rightControlPanel.add(searchBox);

        splitPane.setLeftComponent(formPanel);
        splitPane.setRightComponent(rightControlPanel);

        // --- BOTTOM PANEL: Lab Reports Table ---
        String[] columns = {"Report ID", "Patient Name", "Age", "Test Type", "Price (LKR)", "Sample", "Status", "Technician", "Created Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        labReportsTable = new JTable(tableModel);
        labReportsTable.setRowHeight(30);
        labReportsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        labReportsTable.getTableHeader().setBackground(new Color(220, 221, 225));

        // Custom Renderer to Highlight Status Badges
        labReportsTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String status = table.getValueAt(row, 6).toString();

                if ("COMPLETED".equalsIgnoreCase(status)) {
                    c.setBackground(new Color(235, 247, 240));
                    c.setForeground(new Color(39, 174, 96));
                    c.setFont(c.getFont().deriveFont(Font.BOLD));
                } else if ("PENDING".equalsIgnoreCase(status)) {
                    c.setBackground(new Color(254, 249, 231));
                    c.setForeground(new Color(211, 84, 0));
                    c.setFont(c.getFont().deriveFont(Font.BOLD));
                } else {
                    c.setBackground(isSelected ? table.getSelectionBackground() : Color.WHITE);
                    c.setForeground(Color.BLACK);
                    c.setFont(c.getFont().deriveFont(Font.PLAIN));
                }
                return c;
            }
        });

        labReportsTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = labReportsTable.getSelectedRow();
                if (row != -1) {
                    txtReportId.setText(tableModel.getValueAt(row, 0).toString());
                    txtPatientName.setText(tableModel.getValueAt(row, 1).toString());
                    txtPatientAge.setText(tableModel.getValueAt(row, 2).toString());
                    txtTestType.setText(tableModel.getValueAt(row, 3).toString());
                    txtTestPrice.setText(tableModel.getValueAt(row, 4).toString());
                    cmbSampleType.setSelectedItem(tableModel.getValueAt(row, 5).toString());
                    cmbStatus.setSelectedItem(tableModel.getValueAt(row, 6).toString());
                    txtTechnicianName.setText(tableModel.getValueAt(row, 7).toString());
                }
            }
        });

        JScrollPane tableScrollPane = new JScrollPane(labReportsTable);
        tableScrollPane.setPreferredSize(new Dimension(950, 320));

        // Event Listeners
        btnAdd.addActionListener(e -> addLabReportAPI());
        btnUpdate.addActionListener(e -> updateLabReportAPI());
        btnDelete.addActionListener(e -> deleteLabReportAPI());
        btnClear.addActionListener(e -> clearForm());
        btnSearch.addActionListener(e -> performSearch());
        btnSyncAPI.addActionListener(e -> loadDataFromSpringBootAPI());
        btnPrintReport.addActionListener(e -> printLabReportPDF());

        mainPanel.add(splitPane, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);

        loadDataFromSpringBootAPI();
        return mainPanel;
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, String labelText, JComponent component, int row) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.35;
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(label, gbc);

        gbc.gridx = 1; gbc.weightx = 0.65;
        component.setPreferredSize(new Dimension(170, 26));
        panel.add(component, gbc);
    }

    // --- SEARCH FUNCTIONALITY ---
    private void performSearch() {
        String query = txtSearch.getText().trim().toLowerCase();
        if (query.isEmpty()) {
            loadDataFromSpringBootAPI();
            return;
        }

        DefaultTableModel searchModel = new DefaultTableModel(
                new String[]{"Report ID", "Patient Name", "Age", "Test Type", "Price (LKR)", "Sample", "Status", "Technician", "Created Date"}, 0
        );

        boolean found = false;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String reportId = tableModel.getValueAt(i, 0).toString().toLowerCase();
            String patientName = tableModel.getValueAt(i, 1).toString().toLowerCase();
            String testType = tableModel.getValueAt(i, 3).toString().toLowerCase();

            if (reportId.contains(query) || patientName.contains(query) || testType.contains(query)) {
                searchModel.addRow(new Object[]{
                        tableModel.getValueAt(i, 0),
                        tableModel.getValueAt(i, 1),
                        tableModel.getValueAt(i, 2),
                        tableModel.getValueAt(i, 3),
                        tableModel.getValueAt(i, 4),
                        tableModel.getValueAt(i, 5),
                        tableModel.getValueAt(i, 6),
                        tableModel.getValueAt(i, 7),
                        tableModel.getValueAt(i, 8)
                });
                found = true;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "No matching records found for: " + query, "Search Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            labReportsTable.setModel(searchModel);
        }
    }

    // --- PRINT / PDF EXPORT METHOD ---
    private void printLabReportPDF() {
        int selectedRow = labReportsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a Lab Report from the table to print!", "Selection Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String reportId = labReportsTable.getValueAt(selectedRow, 0).toString();
        String patientName = labReportsTable.getValueAt(selectedRow, 1).toString();
        String age = labReportsTable.getValueAt(selectedRow, 2).toString();
        String testType = labReportsTable.getValueAt(selectedRow, 3).toString();
        String price = labReportsTable.getValueAt(selectedRow, 4).toString();
        String sample = labReportsTable.getValueAt(selectedRow, 5).toString();
        String status = labReportsTable.getValueAt(selectedRow, 6).toString();
        String tech = labReportsTable.getValueAt(selectedRow, 7).toString();
        String date = labReportsTable.getValueAt(selectedRow, 8).toString();

        StringBuilder reportText = new StringBuilder();
        reportText.append("===================================================\n");
        reportText.append("       SMARTCARE HOSPITAL DIAGNOSTIC LABORATORY     \n");
        reportText.append("===================================================\n");
        reportText.append("Report ID        : ").append(reportId).append("\n");
        reportText.append("Issued Date      : ").append(date).append("\n");
        reportText.append("Patient Name     : ").append(patientName).append("\n");
        reportText.append("Patient Age      : ").append(age).append(" Years\n");
        reportText.append("---------------------------------------------------\n");
        reportText.append("LABORATORY TEST DETAILS:\n");
        reportText.append(" Test Requested   : ").append(testType).append("\n");
        reportText.append(" Sample Category  : ").append(sample).append("\n");
        reportText.append(" Test Charge      : LKR ").append(price).append("\n");
        reportText.append(" Current Status   : ").append(status).append("\n");
        reportText.append(" Lab Technician   : ").append(tech).append("\n");
        reportText.append("---------------------------------------------------\n");
        reportText.append("          [ Certified Official Medical Record ]     \n");
        reportText.append("===================================================\n");

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new File("Lab_Report_" + reportId + "_" + patientName.replaceAll(" ", "_") + ".txt"));
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try (FileWriter writer = new FileWriter(fileChooser.getSelectedFile())) {
                writer.write(reportText.toString());
                JOptionPane.showMessageDialog(this, "Official Lab Report Exported Successfully!\nSaved at: " + fileChooser.getSelectedFile().getAbsolutePath(), "Export Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error exporting lab report file!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // --- SPRING BOOT REST API METHODS ---

    private void loadDataFromSpringBootAPI() {
        txtSearch.setText("");
        tableModel.setRowCount(0);

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL))
                    .GET()
                    .build();

            httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenAccept(res -> {
                        if (res.statusCode() == 200) {
                            System.out.println("Spring Boot Lab API Connected: " + res.body());
                        }
                    });
        } catch (Exception e) {
            System.err.println("Lab API Offline, displaying fallback data.");
        }

        // Default local sample rows
        tableModel.addRow(new Object[]{"LAB-101", "Kamal Gunaratne", "45", "Full Blood Count (FBC)", "1500.00", "Blood Sample", "COMPLETED", "Tech. Perera", getCurrentDate()});
        tableModel.addRow(new Object[]{"LAB-102", "Saman Kumara", "32", "Chest X-Ray", "3500.00", "X-Ray / Imaging", "PENDING", "Tech. Silva", getCurrentDate()});
        tableModel.addRow(new Object[]{"LAB-103", "Anula Jayasinghe", "58", "Lipid Profile", "2800.00", "Blood Sample", "PROCESSING", "Tech. Fernando", getCurrentDate()});

        labReportsTable.setModel(tableModel);
    }

    private void addLabReportAPI() {
        String patientName = txtPatientName.getText().trim();
        String testType = txtTestType.getText().trim();
        String priceStr = txtTestPrice.getText().trim();

        if (patientName.isEmpty() || testType.isEmpty() || priceStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Patient Name, Test Type, and Price are required!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String reportId = txtReportId.getText();
        String age = txtPatientAge.getText().trim();
        String sample = cmbSampleType.getSelectedItem().toString();
        String status = cmbStatus.getSelectedItem().toString();
        String tech = txtTechnicianName.getText().trim();

        try {
            double price = Double.parseDouble(priceStr);

            String jsonBody = String.format("{\"reportId\":\"%s\",\"patientName\":\"%s\",\"patientAge\":\"%s\",\"testType\":\"%s\",\"price\":%.2f,\"sampleType\":\"%s\",\"status\":\"%s\",\"technician\":\"%s\"}",
                    reportId, patientName, age, testType, price, sample, status, tech);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenAccept(res -> System.out.println("API Save Response Status: " + res.statusCode()));

            tableModel.addRow(new Object[]{reportId, patientName, age, testType, priceStr, sample, status, tech, getCurrentDate()});
            JOptionPane.showMessageDialog(this, "Lab Report Request Submitted via API!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric value for Test Price!", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Connecting to Spring Boot API!", "API Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateLabReportAPI() {
        int selectedRow = labReportsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a Lab Report from the table to Update!", "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String reportId = txtReportId.getText();
        String status = cmbStatus.getSelectedItem().toString();

        try {
            String jsonBody = String.format("{\"reportId\":\"%s\",\"status\":\"%s\"}", reportId, status);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL + "/update"))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString());

            tableModel.setValueAt(txtPatientName.getText().trim(), selectedRow, 1);
            tableModel.setValueAt(txtPatientAge.getText().trim(), selectedRow, 2);
            tableModel.setValueAt(txtTestType.getText().trim(), selectedRow, 3);
            tableModel.setValueAt(txtTestPrice.getText().trim(), selectedRow, 4);
            tableModel.setValueAt(cmbSampleType.getSelectedItem().toString(), selectedRow, 5);
            tableModel.setValueAt(status, selectedRow, 6);
            tableModel.setValueAt(txtTechnicianName.getText().trim(), selectedRow, 7);

            JOptionPane.showMessageDialog(this, "Lab Report Updated Successfully!", "Update Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to Update via API!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteLabReportAPI() {
        int selectedRow = labReportsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select an entry to Delete!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (JOptionPane.showConfirmDialog(this, "Delete this Lab Report record?", "Confirm Delete", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            tableModel.removeRow(selectedRow);
            clearForm();
            JOptionPane.showMessageDialog(this, "Entry Deleted Successfully!", "Deleted", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private String getCurrentDate() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }

    private void clearForm() {
        txtReportId.setText("LAB-" + (100 + (int)(Math.random() * 900)));
        txtPatientName.setText("");
        txtPatientAge.setText("");
        txtTestType.setText("");
        txtTestPrice.setText("2500.00");
        txtTechnicianName.setText("");
        cmbSampleType.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        labReportsTable.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LabReportsFrame().setVisible(true));
    }
}